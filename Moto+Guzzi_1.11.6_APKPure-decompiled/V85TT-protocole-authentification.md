# Protocole d'authentification / communication — Moto Guzzi V85TT (app Moto Guzzi 1.11.6)

> Document reconstruit par analyse statique de l'APK décompilé (`it.piaggio.motoguzzi` 1.11.6).
> Tous les chemins sont relatifs à `it.piaggio.motoguzzi/sources/` (et `resources/` pour les assets).

## 0. Quel protocole pour la V85TT ?

L'app gère trois dashboards (`IVehicleModel$DashboardModel`) : **PMP2**, **PMP3**, **PMP4**.

| Modèle | ID | Dashboard | Transport |
|---|---|---|---|
| **V85TT (2020-2023)** | `mg_v85` | **PMP2** (D-Quid) | **Bluetooth Classic, RFCOMM canal 1** |
| V85 My 2024 | `mg_v85_2023` | PMP3 (Hella `pmp3lib`) | BLE GATT (service `00001815-…`, notify `00002a5a-…`, write `00002a56-…`) |
| V100 / Stelvio | — | PMP4 | SPP RFCOMM (UUID `00001101-0000-1000-8000-00805F9B34FB`), protocole textuel (`REAL ON`, `SEED`/`KEY`…) |

Le choix est fait dans `VehicleModel.getDashboardModel()` (`com/piaggio/bike/data/vehicle/VehicleModel.java:595`) et `DataManager.setupDashboardConnector()` (`com/piaggio/bike/data/DataManager.java:1519`). La V85TT est un **PMP2** : toute la suite concerne ce protocole.

```
App Moto Guzzi
 └─ DQPMP2Manager / PMP2          (com/dquid/dquidpmp2/)
     └─ DQObject → DQuidV2DriverModule → DQV2ProtocolManager   [trames 0x44 0x51 «DQ»]
         └─ PMP2HardwareModule → CoboHardwareModule
             └─ CoboBtClassicService                            [trames Cobo 0xC0/0xC1/0xD0/0xE0]
                 └─ RFCOMM canal 1 (createRfcommSocket(1) par réflexion)
```

## 1. Découverte / appairage initial

- Le module BT du tableau de bord s'appelle **`BT-ROUTER`** (nom exact, `CoboDiscoverer.java:14`).
- L'app **ne scanne pas** : elle liste `BluetoothAdapter.getBondedDevices()` et ne retient que les appareils déjà appairés nommés `BT-ROUTER` (`CoboDiscoverer.java:87-105`).
- Côté moto, le mode appairage s'active en **maintenant le bouton multimédia du guidon en tournant la clé sur ON** (dash éteint), puis le bond Android se fait depuis les réglages Bluetooth du téléphone (strings `add_vehicle_tutorial_step1..4`).
- Le « serial » du véhicule est synthétique : **`"3000" + MAC sans « : »`** (`PMP2Discoverer.java:55`).
- La config des signaux vient du fichier DBC embarqué `resources/res/raw/motoguzzi_v85.dbc` (14 trames CAN), transformé en configuration DQObject locale mise en cache (`ConfigurationManager.saveConfiguration`).
- **Aucune commande d'association n'est envoyée pendant le wizard** : l'appartenance du téléphone à la table du dash hérite du bond Android.

## 2. Handshake d'authentification transport « Cobo » (le cœur de la question)

Fichier : `com/dquid/cobolibrary/CoboBtClassicService.java` (machine `AuthState` 0→1→2, `connected()` l.210, boucle `ConnectedThread.run()` l.368-449, `generateKey` l.248-251, `CoboUtils.MASK` l.13).

**Le téléphone ne s'authentifie pas le premier : c'est la moto qui envoie un challenge (seed) de 16 octets dès l'ouverture du socket RFCOMM canal 1.**

### 2.1 Requête de la moto (16 octets)

Condition : `AuthState == 0 && b[0] == 0xFF && read() == 16` (les 16 octets doivent arriver en un seul `read()`).

```
offset :  0     1..5        6  7  8  9        10..15
valeur : FF    (ignorés)    S0 S1 S2 S3        (ignorés)
                              └── SEED ──┘
```

### 2.2 Dérivation de clé (`generateKey`, MASK = `{0x46, 0x45, 0x44, 0x45}` = "FEDE")

```
K0 = (S1 ^ 0x46)            & 0xFF
K1 = ((S0 ^ S1) & 0x45)     & 0xFF
K2 = ~((S3 ^ S2) & 0x44)    & 0xFF
K3 = (S2 ^ 0x45)            & 0xFF
```

### 2.3 Checksum (arithmétique `byte` signée Java, à reproduire à l'identique)

```java
int ck = req[6] + 255 + req[7] + req[8] + K3;   // tous signés, biais +255 sur req[6] uniquement
byte checksum = (byte)(ck & 0xFF);
```

### 2.4 Réponse du téléphone (16 octets, sans attente d'ACK)

```
FF  00 00 00 00 00  K0 K1 K2 K3  00 00 00 00 00  ck
```

### 2.5 Confirmation de la moto

16 octets ; `b[0] == 0x00` → succès (`AuthState = 2`, broadcast `ACTION_CLASSIC_AUTHORIZED`). Toute autre valeur → `AuthState = 0`, la moto **rejoue** le handshake avec un nouveau seed.

> Exemple : seed `01 02 03 04` → `K3 = 0x03 ^ 0x45 = 0x46` ; `ck = (1 + 255 + 2 + 3 + 70) & 0xFF = 0x4B`.
> Ce handshake est une simple preuve de connaissance de l'algo (anti-firmware tiers), **sans secret véritable** : tout est constant dans l'APK. Pas de chiffrement de session ensuite.

## 3. Tramage « Cobo » après auth (payload ≤ 127 octets par trame)

| Octet d'en-tête | Sens | Signification | ACK renvoyé |
|---|---|---|---|
| `0xC0` | moto→tél | paquet unique | `F0 <len> 00` |
| `0xC1` | moto→tél | début multi-paquet | `F0 <len> 00` |
| `0xD0-0xDF` | moto→tél | suite (n° = `b & 0x0F`) | `F0 <len> 00` |
| `0xE0-0xEF` | moto→tél | fin (n° = `b & 0x0F`) | `F0 <len> 00` |
| `0xF0` | moto→tél | ACK de la moto → libère l'envoi de la trame suivante (stop-and-wait) | — |
| autre | moto→tél | « custom data », pas d'ACK | — |

Émission tél→moto (`CoboParser.createPacketForData`) : payload ≤ 127 → `[0xC0][payload]` ; sinon chunks de 127 : `[0xC1][127]`, `[0xD0|(i-1)][127]`…, `[0xE0|(N-2)][reste]`. L'octet `<len>` de l'ACK contient le nombre d'octets lus dans le `read()` courant.

## 4. Session applicative D-Quid « DQV2 » (trames `44 51 …`)

Machine à états `DQV2ProtocolManager` (timeouts d'état 4 s). **Pas de challenge cryptographique sur ce transport** — les messages AUTH_REQ/AUTH_REP/AUTH_EXTRA sont des coquilles vides ; la séquence réelle :

| # | Sens | Message | MID | Payload |
|---|---|---|---|---|
| 1 | tél→moto | **CIAO** | `0x70` | TLV : `00 01 01` (version 1), `03 02 00 00` (ackDelay), `01 01 01` (winSize), `04 02 00 FF` (MSS) |
| 2 | moto→tél | CIAO | `0x70` | version, MSS, winSize, MIDs supportés (version doit = 1) |
| 3 | tél→moto | AUTH_CAPA_REQ | `0x01` | vide |
| 4 | moto→tél | AUTH_CAPA_REP | `0x02` | — |
| 5 | tél→moto | AUTH_OK | `0x06` | vide |
| 6 | tél→moto | SUPPORTED_CH_REQ | `0x10` | vide |
| 7 | moto→tél | SUPPORTED_CH_REP | `0x11` | répété : `[channelType][channelId][optLen][opts]` (0=CAN, 1=analogique, 255=générique) |

Puis état « Ready ». Fin de session par CLOSE (`0x71`).

### Format de trame DQV2

```
44 51 | CTRL | [SEQN] | MID | LEN[2B BE si étendu] | PAYLOAD | CK
CK = somme additive 8 bits de tous les octets précédents
CTRL : bit7=REQ_ACK, bit6=MORE_FRAG, bits0-3=session id (l'app émet toujours CTRL=0x00)
```

Trame minimale : `44 51 00 <mid> 00 <ck>` (6 octets).

### Abonnement données (ce qui alimente le tableau de bord de l'app)

- Souscription à la propriété système `configIn` (canal générique id 1) dès la connexion — c'est le canal des commandes BTRouter.
- Puis `subscribeToAllProperties(250 ms)` → **FAST_STRUCTURED_SUBSCRIBE_REQ (MID 0x28)** :
  `00 <rate u16 BE>` puis par signal CAN : `[type=00][channelId][messageId u32 BE | endian<<29][startBit][len]`.
- Les données de la moto arrivent en **FAST_STRUCTURED_UPDATE (SOP `0x80`)** : trames sans header ni checksum, longueur fixée par l'abonnement (`1 + Σ ceil(len/8)` par signal).
- Écritures (ex. langue, customCanData) : **WRITE_REQ (MID 0x27)** `[channelId][id][len][data]` ; lectures/abonnements simples : READ_REQ `0x22`, SUBSCRIBE_REQ `0x23`, réponses VALUE_UPDATED `0x30` (`[channelId][flags][id][len][data]`, flags bit7 = id étendu, bit6 = len étendu).

## 5. Commandes « BTRouter » (gestion BT embarquée du dash)

Ces trames de 9 octets voyagent dans la propriété `configOut` (dans un WRITE_REQ DQV2 lui-même encapsulé Cobo) ; réponses/événements reviennent via `configIn`.

```
Trame : 00 | nbParams | cmdMSB | cmdLSB | p1..p5 | bourrage 0x55
ex. SET_BT_MODE(CONFIGURATION) : 00 01 FE 00 01 55 55 55 55
```

| Commande | ID | Paramètres |
|---|---|---|
| SET_BT_MODE | `0xFE00` | 0=opérationnel, 1=configuration |
| INQUIRY / ABORT_INQUIRY | `0xFE01`/`0xFE02` | — |
| ASSOCIATE_WITH_DEVICE | `0xFE03` | entry, rôle (0=smartphone, 1=handsfree), driver (0/1), priorité |
| READ/MODIFY/DELETE/DELETE_ALL_ASSOCIATED | `0xFE04`–`0xFE07` | ligne de table |
| SELECT_DRIVER | `0xFE08` | 0=conducteur, 1=passager |
| GET_DEVICES_LIST | `0xFE0A` | 0=associés, 1=connectés |
| SET_BT_NAME | `0xFE0C` | nom UTF-8 + `0x00` |
| READ_SW_VERSION | `0xFF06` | envoyé à chaque connexion |

Événements moto→app : `0x7E00` INQUIRY_ENTRY (entry, MAC inversée, RSSI, nom), `0x7E01` INQUIRY_END, `0x7E02/0x7E03` DEVICE_CONNECTED/DISCONNECTED, `0x7E04` DEVICE_ASSOCIATION_END (b[3]=0 → succès).

## 6. Séquence complète d'une connexion quotidienne (vue du fil RFCOMM)

```
 1. RFCOMM canal 1 ouvert
 2. [Cobo]  moto → FF xx xx xx xx xx [S0 S1 S2 S3] xx xx xx xx xx xx
 3. [Cobo]  tél  → FF 00 00 00 00 00 [K0 K1 K2 K3] 00 00 00 00 00 ck
 4. [Cobo]  moto → 00 …(16 octets)                       ← session transport OK
 5. [DQV2]  tél  → C0| 44 51 00 70 … CIAO ; moto → CIAO
 6. [DQV2]  tél  → 44 51 00 01 00 ck (AUTH_CAPA_REQ) ; moto → AUTH_CAPA_REP
 7. [DQV2]  tél  → 44 51 00 06 00 ck (AUTH_OK)
 8. [DQV2]  tél  → 44 51 00 10 00 ck (SUPPORTED_CH_REQ) ; moto → SUPPORTED_CH_REP
 9. [DQV2]  tél  → SUBSCRIBE_REQ (configIn) + WRITE_REQ READ_SW_VERSION (BTRouter 0xFF06)
10. [DQV2]  tél  → FAST_STRUCTURED_SUBSCRIBE_REQ (MID 0x28, rate 250 ms, tous les signaux du DBC motoguzzi_v85)
11. [DQV2]  moto → 80 <valeurs concaténées> en continu (tachymètre, régime, carburant…)
```

Timers app : watchdog données 3 s, retry 5 s, timeout BTRouter 30 s, reconnexion automatique intégrale (`PMP2DashboardConnector.java`).

## 7. Remarques de sécurité

- L'« authentification » Cobo est un challenge/response symétrique avec algorithme et masques codés en dur (`{0x46,0x45,0x44,0x45}`) : elle n'apporte aucune confidentialité ni authentification réelle du téléphone.
- Aucun chiffrement au-dessus de RFCOMM sur la V85TT (le `Crypter` de session est `NullCrypter`). La protection se limite au bond Bluetooth (pairing/BT Classic).
- Une stack AES existe dans l'APK (`AuthenticationV1`, clé `MAX_CULOMINNIGAYPOUSPOUSMANDINGO`, IV `mysecretpassword`, mot de passe `AU_!_CU_NI_CURRISPUNNI_PPI_TTIA?`) mais elle n'est utilisée que par les modules SPP/GATT génériques D-Quid, **désactivés** pour la V85TT.

## Sources principales

- `com/dquid/cobolibrary/CoboBtClassicService.java` (handshake, framing, ACK)
- `com/dquid/cobolibrary/CoboUtils.java` (MASK, tailles, UUIDs BLE alternatifs)
- `com/dquid/sdk/core/` (DQV2ProtocolManager, DQV2Defines, CiaoMessage, FastStructuredReqMessage, ValueUpdatedMessage, AuthenticationV1)
- `com/dquid/dquidpmp2/` (PMP2.java, BTRouter.java, BTRouterCommand.java, PMP2Discoverer.java, ConfigurationManager.java)
- `com/piaggio/bike/data/vehicle/PMP2DashboardConnector.java`, `VehicleModel.java`, `DataManager.java`
- `resources/res/raw/motoguzzi_v85.dbc`, `resources/res/raw/vehicle_models.json`
