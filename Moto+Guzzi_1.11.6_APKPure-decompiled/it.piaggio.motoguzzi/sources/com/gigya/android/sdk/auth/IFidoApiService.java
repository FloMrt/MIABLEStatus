package com.gigya.android.sdk.auth;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import com.gigya.android.sdk.auth.models.WebAuthnAssertionResponse;
import com.gigya.android.sdk.auth.models.WebAuthnAttestationResponse;
import com.gigya.android.sdk.auth.models.WebAuthnGetOptionsResponseModel;
import com.gigya.android.sdk.auth.models.WebAuthnInitRegisterResponseModel;
import com.gigya.android.sdk.auth.models.WebAuthnKeyModel;
import com.gigya.android.sdk.network.GigyaError;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface IFidoApiService {
    GigyaError onFidoError(byte[] bArr);

    WebAuthnAttestationResponse onRegisterResponse(byte[] bArr, byte[] bArr2);

    WebAuthnAssertionResponse onSignResponse(byte[] bArr, byte[] bArr2);

    void register(ActivityResultLauncher<IntentSenderRequest> activityResultLauncher, WebAuthnInitRegisterResponseModel webAuthnInitRegisterResponseModel, IFidoApiFlowError iFidoApiFlowError);

    void sign(ActivityResultLauncher<IntentSenderRequest> activityResultLauncher, WebAuthnGetOptionsResponseModel webAuthnGetOptionsResponseModel, List<WebAuthnKeyModel> list, IFidoApiFlowError iFidoApiFlowError);
}
