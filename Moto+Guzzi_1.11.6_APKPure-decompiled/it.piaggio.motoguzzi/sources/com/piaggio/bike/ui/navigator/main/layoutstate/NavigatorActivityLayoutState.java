package com.piaggio.bike.ui.navigator.main.layoutstate;

import com.here.sdk.routing.Route;
import com.piaggio.bike.ui.navigator.main.searchview.SearchRecyclerViewAdapter;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import it.dtales.aprilia.navigator.NavigationData;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import it.dtales.aprilia.navigator.routing.SmartRangeManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: compiled from: NavigatorActivityLayoutState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0011\u0012\u0013\u0014\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\f\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\r\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0006R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006\u0082\u0001\u0005\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState;", "", "<init>", "()V", "isSmartRangeEnabled", "", "()Z", "isDrivingModeSheetToggled", "drivingMode", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "getDrivingMode", "()Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "copyState", "isInputSearch", "isNavigationIdle", "isNavigationRunning", "isNavigationPaused", FormatXml.ATOM_TITLE_DEFAULT, "InputSearch", "NavigationIdle", "NavigationRunning", "NavigationPaused", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$Default;", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$InputSearch;", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$NavigationIdle;", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$NavigationPaused;", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$NavigationRunning;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NavigatorActivityLayoutState {
    public /* synthetic */ NavigatorActivityLayoutState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract NavigatorActivityLayoutState copyState(boolean isSmartRangeEnabled, boolean isDrivingModeSheetToggled, SmartRangeManager.DrivingMode drivingMode);

    public abstract SmartRangeManager.DrivingMode getDrivingMode();

    public abstract boolean isDrivingModeSheetToggled();

    public abstract boolean isSmartRangeEnabled();

    private NavigatorActivityLayoutState() {
    }

    /* JADX INFO: compiled from: NavigatorActivityLayoutState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$Default;", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState;", "isSmartRangeEnabled", "", "isDrivingModeSheetToggled", "drivingMode", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "<init>", "(ZZLit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;)V", "()Z", "getDrivingMode", "()Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "copyState", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Default extends NavigatorActivityLayoutState {
        private final SmartRangeManager.DrivingMode drivingMode;
        private final boolean isDrivingModeSheetToggled;
        private final boolean isSmartRangeEnabled;

        public Default() {
            this(false, false, null, 7, null);
        }

        public static /* synthetic */ Default copy$default(Default r0, boolean z, boolean z2, SmartRangeManager.DrivingMode drivingMode, int i, Object obj) {
            if ((i & 1) != 0) {
                z = r0.isSmartRangeEnabled;
            }
            if ((i & 2) != 0) {
                z2 = r0.isDrivingModeSheetToggled;
            }
            if ((i & 4) != 0) {
                drivingMode = r0.drivingMode;
            }
            return r0.copy(z, z2, drivingMode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsSmartRangeEnabled() {
            return this.isSmartRangeEnabled;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsDrivingModeSheetToggled() {
            return this.isDrivingModeSheetToggled;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final SmartRangeManager.DrivingMode getDrivingMode() {
            return this.drivingMode;
        }

        public final Default copy(boolean isSmartRangeEnabled, boolean isDrivingModeSheetToggled, SmartRangeManager.DrivingMode drivingMode) {
            Intrinsics.checkNotNullParameter(drivingMode, "drivingMode");
            return new Default(isSmartRangeEnabled, isDrivingModeSheetToggled, drivingMode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Default)) {
                return false;
            }
            Default r5 = (Default) other;
            return this.isSmartRangeEnabled == r5.isSmartRangeEnabled && this.isDrivingModeSheetToggled == r5.isDrivingModeSheetToggled && this.drivingMode == r5.drivingMode;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.isSmartRangeEnabled) * 31) + Boolean.hashCode(this.isDrivingModeSheetToggled)) * 31) + this.drivingMode.hashCode();
        }

        public String toString() {
            return "Default(isSmartRangeEnabled=" + this.isSmartRangeEnabled + ", isDrivingModeSheetToggled=" + this.isDrivingModeSheetToggled + ", drivingMode=" + this.drivingMode + Constants.CLOSER;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Default(boolean z, boolean z2, SmartRangeManager.DrivingMode drivingMode) {
            super(null);
            Intrinsics.checkNotNullParameter(drivingMode, "drivingMode");
            this.isSmartRangeEnabled = z;
            this.isDrivingModeSheetToggled = z2;
            this.drivingMode = drivingMode;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public boolean isSmartRangeEnabled() {
            return this.isSmartRangeEnabled;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public boolean isDrivingModeSheetToggled() {
            return this.isDrivingModeSheetToggled;
        }

        public /* synthetic */ Default(boolean z, boolean z2, SmartRangeManager.DrivingMode drivingMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? SmartRangeManager.DrivingMode.NORMAL : drivingMode);
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public SmartRangeManager.DrivingMode getDrivingMode() {
            return this.drivingMode;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public NavigatorActivityLayoutState copyState(boolean isSmartRangeEnabled, boolean isDrivingModeSheetToggled, SmartRangeManager.DrivingMode drivingMode) {
            if (drivingMode == null) {
                drivingMode = SmartRangeManager.DrivingMode.NORMAL;
            }
            return copy(isSmartRangeEnabled, isDrivingModeSheetToggled, drivingMode);
        }
    }

    /* JADX INFO: compiled from: NavigatorActivityLayoutState.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001d\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\nHÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R%\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000fR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$InputSearch;", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState;", "searchResults", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$IRow;", "Lkotlin/collections/ArrayList;", "isSmartRangeEnabled", "", "isDrivingModeSheetToggled", "drivingMode", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "<init>", "(Ljava/util/ArrayList;ZZLit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;)V", "getSearchResults", "()Ljava/util/ArrayList;", "()Z", "getDrivingMode", "()Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "copyState", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InputSearch extends NavigatorActivityLayoutState {
        private final SmartRangeManager.DrivingMode drivingMode;
        private final boolean isDrivingModeSheetToggled;
        private final boolean isSmartRangeEnabled;
        private final ArrayList<SearchRecyclerViewAdapter.IRow> searchResults;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InputSearch copy$default(InputSearch inputSearch, ArrayList arrayList, boolean z, boolean z2, SmartRangeManager.DrivingMode drivingMode, int i, Object obj) {
            if ((i & 1) != 0) {
                arrayList = inputSearch.searchResults;
            }
            if ((i & 2) != 0) {
                z = inputSearch.isSmartRangeEnabled;
            }
            if ((i & 4) != 0) {
                z2 = inputSearch.isDrivingModeSheetToggled;
            }
            if ((i & 8) != 0) {
                drivingMode = inputSearch.drivingMode;
            }
            return inputSearch.copy(arrayList, z, z2, drivingMode);
        }

        public final ArrayList<SearchRecyclerViewAdapter.IRow> component1() {
            return this.searchResults;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsSmartRangeEnabled() {
            return this.isSmartRangeEnabled;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsDrivingModeSheetToggled() {
            return this.isDrivingModeSheetToggled;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final SmartRangeManager.DrivingMode getDrivingMode() {
            return this.drivingMode;
        }

        public final InputSearch copy(ArrayList<SearchRecyclerViewAdapter.IRow> searchResults, boolean isSmartRangeEnabled, boolean isDrivingModeSheetToggled, SmartRangeManager.DrivingMode drivingMode) {
            Intrinsics.checkNotNullParameter(drivingMode, "drivingMode");
            return new InputSearch(searchResults, isSmartRangeEnabled, isDrivingModeSheetToggled, drivingMode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InputSearch)) {
                return false;
            }
            InputSearch inputSearch = (InputSearch) other;
            return Intrinsics.areEqual(this.searchResults, inputSearch.searchResults) && this.isSmartRangeEnabled == inputSearch.isSmartRangeEnabled && this.isDrivingModeSheetToggled == inputSearch.isDrivingModeSheetToggled && this.drivingMode == inputSearch.drivingMode;
        }

        public int hashCode() {
            ArrayList<SearchRecyclerViewAdapter.IRow> arrayList = this.searchResults;
            return ((((((arrayList == null ? 0 : arrayList.hashCode()) * 31) + Boolean.hashCode(this.isSmartRangeEnabled)) * 31) + Boolean.hashCode(this.isDrivingModeSheetToggled)) * 31) + this.drivingMode.hashCode();
        }

        public String toString() {
            return "InputSearch(searchResults=" + this.searchResults + ", isSmartRangeEnabled=" + this.isSmartRangeEnabled + ", isDrivingModeSheetToggled=" + this.isDrivingModeSheetToggled + ", drivingMode=" + this.drivingMode + Constants.CLOSER;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InputSearch(ArrayList<SearchRecyclerViewAdapter.IRow> arrayList, boolean z, boolean z2, SmartRangeManager.DrivingMode drivingMode) {
            super(null);
            Intrinsics.checkNotNullParameter(drivingMode, "drivingMode");
            this.searchResults = arrayList;
            this.isSmartRangeEnabled = z;
            this.isDrivingModeSheetToggled = z2;
            this.drivingMode = drivingMode;
        }

        public final ArrayList<SearchRecyclerViewAdapter.IRow> getSearchResults() {
            return this.searchResults;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public boolean isSmartRangeEnabled() {
            return this.isSmartRangeEnabled;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public boolean isDrivingModeSheetToggled() {
            return this.isDrivingModeSheetToggled;
        }

        public /* synthetic */ InputSearch(ArrayList arrayList, boolean z, boolean z2, SmartRangeManager.DrivingMode drivingMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(arrayList, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? SmartRangeManager.DrivingMode.NORMAL : drivingMode);
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public SmartRangeManager.DrivingMode getDrivingMode() {
            return this.drivingMode;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public NavigatorActivityLayoutState copyState(boolean isSmartRangeEnabled, boolean isDrivingModeSheetToggled, SmartRangeManager.DrivingMode drivingMode) {
            ArrayList<SearchRecyclerViewAdapter.IRow> arrayList = this.searchResults;
            if (drivingMode == null) {
                drivingMode = SmartRangeManager.DrivingMode.NORMAL;
            }
            return copy(arrayList, isSmartRangeEnabled, isDrivingModeSheetToggled, drivingMode);
        }
    }

    /* JADX INFO: compiled from: NavigatorActivityLayoutState.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u000eHÆ\u0003Ja\u0010$\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0016R\u0014\u0010\f\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0016R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006,"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$NavigationIdle;", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState;", "waypoints", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "route", "Lcom/here/sdk/routing/Route;", "hasTollCost", "", "canModifyWaypoints", "showSaveButton", "isSmartRangeEnabled", "isDrivingModeSheetToggled", "drivingMode", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "<init>", "(Ljava/util/List;Lcom/here/sdk/routing/Route;ZZZZZLit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;)V", "getWaypoints", "()Ljava/util/List;", "getRoute", "()Lcom/here/sdk/routing/Route;", "getHasTollCost", "()Z", "getCanModifyWaypoints", "getShowSaveButton", "getDrivingMode", "()Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "copyState", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigationIdle extends NavigatorActivityLayoutState {
        private final boolean canModifyWaypoints;
        private final SmartRangeManager.DrivingMode drivingMode;
        private final boolean hasTollCost;
        private final boolean isDrivingModeSheetToggled;
        private final boolean isSmartRangeEnabled;
        private final Route route;
        private final boolean showSaveButton;
        private final List<SearchResult> waypoints;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NavigationIdle copy$default(NavigationIdle navigationIdle, List list, Route route, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, SmartRangeManager.DrivingMode drivingMode, int i, Object obj) {
            if ((i & 1) != 0) {
                list = navigationIdle.waypoints;
            }
            if ((i & 2) != 0) {
                route = navigationIdle.route;
            }
            if ((i & 4) != 0) {
                z = navigationIdle.hasTollCost;
            }
            if ((i & 8) != 0) {
                z2 = navigationIdle.canModifyWaypoints;
            }
            if ((i & 16) != 0) {
                z3 = navigationIdle.showSaveButton;
            }
            if ((i & 32) != 0) {
                z4 = navigationIdle.isSmartRangeEnabled;
            }
            if ((i & 64) != 0) {
                z5 = navigationIdle.isDrivingModeSheetToggled;
            }
            if ((i & 128) != 0) {
                drivingMode = navigationIdle.drivingMode;
            }
            boolean z6 = z5;
            SmartRangeManager.DrivingMode drivingMode2 = drivingMode;
            boolean z7 = z3;
            boolean z8 = z4;
            return navigationIdle.copy(list, route, z, z2, z7, z8, z6, drivingMode2);
        }

        public final List<SearchResult> component1() {
            return this.waypoints;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Route getRoute() {
            return this.route;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getHasTollCost() {
            return this.hasTollCost;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getCanModifyWaypoints() {
            return this.canModifyWaypoints;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getShowSaveButton() {
            return this.showSaveButton;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsSmartRangeEnabled() {
            return this.isSmartRangeEnabled;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsDrivingModeSheetToggled() {
            return this.isDrivingModeSheetToggled;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final SmartRangeManager.DrivingMode getDrivingMode() {
            return this.drivingMode;
        }

        public final NavigationIdle copy(List<SearchResult> waypoints, Route route, boolean hasTollCost, boolean canModifyWaypoints, boolean showSaveButton, boolean isSmartRangeEnabled, boolean isDrivingModeSheetToggled, SmartRangeManager.DrivingMode drivingMode) {
            Intrinsics.checkNotNullParameter(waypoints, "waypoints");
            Intrinsics.checkNotNullParameter(drivingMode, "drivingMode");
            return new NavigationIdle(waypoints, route, hasTollCost, canModifyWaypoints, showSaveButton, isSmartRangeEnabled, isDrivingModeSheetToggled, drivingMode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigationIdle)) {
                return false;
            }
            NavigationIdle navigationIdle = (NavigationIdle) other;
            return Intrinsics.areEqual(this.waypoints, navigationIdle.waypoints) && Intrinsics.areEqual(this.route, navigationIdle.route) && this.hasTollCost == navigationIdle.hasTollCost && this.canModifyWaypoints == navigationIdle.canModifyWaypoints && this.showSaveButton == navigationIdle.showSaveButton && this.isSmartRangeEnabled == navigationIdle.isSmartRangeEnabled && this.isDrivingModeSheetToggled == navigationIdle.isDrivingModeSheetToggled && this.drivingMode == navigationIdle.drivingMode;
        }

        public int hashCode() {
            int iHashCode = this.waypoints.hashCode() * 31;
            Route route = this.route;
            return ((((((((((((iHashCode + (route == null ? 0 : route.hashCode())) * 31) + Boolean.hashCode(this.hasTollCost)) * 31) + Boolean.hashCode(this.canModifyWaypoints)) * 31) + Boolean.hashCode(this.showSaveButton)) * 31) + Boolean.hashCode(this.isSmartRangeEnabled)) * 31) + Boolean.hashCode(this.isDrivingModeSheetToggled)) * 31) + this.drivingMode.hashCode();
        }

        public String toString() {
            return "NavigationIdle(waypoints=" + this.waypoints + ", route=" + this.route + ", hasTollCost=" + this.hasTollCost + ", canModifyWaypoints=" + this.canModifyWaypoints + ", showSaveButton=" + this.showSaveButton + ", isSmartRangeEnabled=" + this.isSmartRangeEnabled + ", isDrivingModeSheetToggled=" + this.isDrivingModeSheetToggled + ", drivingMode=" + this.drivingMode + Constants.CLOSER;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigationIdle(List<SearchResult> waypoints, Route route, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, SmartRangeManager.DrivingMode drivingMode) {
            super(null);
            Intrinsics.checkNotNullParameter(waypoints, "waypoints");
            Intrinsics.checkNotNullParameter(drivingMode, "drivingMode");
            this.waypoints = waypoints;
            this.route = route;
            this.hasTollCost = z;
            this.canModifyWaypoints = z2;
            this.showSaveButton = z3;
            this.isSmartRangeEnabled = z4;
            this.isDrivingModeSheetToggled = z5;
            this.drivingMode = drivingMode;
        }

        public final List<SearchResult> getWaypoints() {
            return this.waypoints;
        }

        public final Route getRoute() {
            return this.route;
        }

        public final boolean getHasTollCost() {
            return this.hasTollCost;
        }

        public final boolean getCanModifyWaypoints() {
            return this.canModifyWaypoints;
        }

        public final boolean getShowSaveButton() {
            return this.showSaveButton;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public boolean isSmartRangeEnabled() {
            return this.isSmartRangeEnabled;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public boolean isDrivingModeSheetToggled() {
            return this.isDrivingModeSheetToggled;
        }

        public /* synthetic */ NavigationIdle(List list, Route route, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, SmartRangeManager.DrivingMode drivingMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, route, z, z2, z3, (i & 32) != 0 ? false : z4, (i & 64) != 0 ? false : z5, (i & 128) != 0 ? SmartRangeManager.DrivingMode.NORMAL : drivingMode);
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public SmartRangeManager.DrivingMode getDrivingMode() {
            return this.drivingMode;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public NavigatorActivityLayoutState copyState(boolean isSmartRangeEnabled, boolean isDrivingModeSheetToggled, SmartRangeManager.DrivingMode drivingMode) {
            List<SearchResult> list = this.waypoints;
            Route route = this.route;
            boolean z = this.hasTollCost;
            boolean z2 = this.canModifyWaypoints;
            boolean z3 = this.showSaveButton;
            if (drivingMode == null) {
                drivingMode = SmartRangeManager.DrivingMode.NORMAL;
            }
            return copy(list, route, z, z2, z3, isSmartRangeEnabled, isDrivingModeSheetToggled, drivingMode);
        }
    }

    /* JADX INFO: compiled from: NavigatorActivityLayoutState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u0017\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\fHÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0014R\u0014\u0010\t\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0014\u0010\n\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006&"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$NavigationRunning;", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState;", "navigationData", "Lit/dtales/aprilia/navigator/NavigationData;", "destinationAddress", "", "showSkipButton", "", "isGpx", "isSmartRangeEnabled", "isDrivingModeSheetToggled", "drivingMode", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "<init>", "(Lit/dtales/aprilia/navigator/NavigationData;Ljava/lang/String;ZZZZLit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;)V", "getNavigationData", "()Lit/dtales/aprilia/navigator/NavigationData;", "getDestinationAddress", "()Ljava/lang/String;", "getShowSkipButton", "()Z", "getDrivingMode", "()Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "copyState", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigationRunning extends NavigatorActivityLayoutState {
        private final String destinationAddress;
        private final SmartRangeManager.DrivingMode drivingMode;
        private final boolean isDrivingModeSheetToggled;
        private final boolean isGpx;
        private final boolean isSmartRangeEnabled;
        private final NavigationData navigationData;
        private final boolean showSkipButton;

        public static /* synthetic */ NavigationRunning copy$default(NavigationRunning navigationRunning, NavigationData navigationData, String str, boolean z, boolean z2, boolean z3, boolean z4, SmartRangeManager.DrivingMode drivingMode, int i, Object obj) {
            if ((i & 1) != 0) {
                navigationData = navigationRunning.navigationData;
            }
            if ((i & 2) != 0) {
                str = navigationRunning.destinationAddress;
            }
            if ((i & 4) != 0) {
                z = navigationRunning.showSkipButton;
            }
            if ((i & 8) != 0) {
                z2 = navigationRunning.isGpx;
            }
            if ((i & 16) != 0) {
                z3 = navigationRunning.isSmartRangeEnabled;
            }
            if ((i & 32) != 0) {
                z4 = navigationRunning.isDrivingModeSheetToggled;
            }
            if ((i & 64) != 0) {
                drivingMode = navigationRunning.drivingMode;
            }
            boolean z5 = z4;
            SmartRangeManager.DrivingMode drivingMode2 = drivingMode;
            boolean z6 = z3;
            boolean z7 = z;
            return navigationRunning.copy(navigationData, str, z7, z2, z6, z5, drivingMode2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NavigationData getNavigationData() {
            return this.navigationData;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDestinationAddress() {
            return this.destinationAddress;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getShowSkipButton() {
            return this.showSkipButton;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsGpx() {
            return this.isGpx;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsSmartRangeEnabled() {
            return this.isSmartRangeEnabled;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsDrivingModeSheetToggled() {
            return this.isDrivingModeSheetToggled;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final SmartRangeManager.DrivingMode getDrivingMode() {
            return this.drivingMode;
        }

        public final NavigationRunning copy(NavigationData navigationData, String destinationAddress, boolean showSkipButton, boolean isGpx, boolean isSmartRangeEnabled, boolean isDrivingModeSheetToggled, SmartRangeManager.DrivingMode drivingMode) {
            Intrinsics.checkNotNullParameter(drivingMode, "drivingMode");
            return new NavigationRunning(navigationData, destinationAddress, showSkipButton, isGpx, isSmartRangeEnabled, isDrivingModeSheetToggled, drivingMode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigationRunning)) {
                return false;
            }
            NavigationRunning navigationRunning = (NavigationRunning) other;
            return Intrinsics.areEqual(this.navigationData, navigationRunning.navigationData) && Intrinsics.areEqual(this.destinationAddress, navigationRunning.destinationAddress) && this.showSkipButton == navigationRunning.showSkipButton && this.isGpx == navigationRunning.isGpx && this.isSmartRangeEnabled == navigationRunning.isSmartRangeEnabled && this.isDrivingModeSheetToggled == navigationRunning.isDrivingModeSheetToggled && this.drivingMode == navigationRunning.drivingMode;
        }

        public int hashCode() {
            NavigationData navigationData = this.navigationData;
            int iHashCode = (navigationData == null ? 0 : navigationData.hashCode()) * 31;
            String str = this.destinationAddress;
            return ((((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.showSkipButton)) * 31) + Boolean.hashCode(this.isGpx)) * 31) + Boolean.hashCode(this.isSmartRangeEnabled)) * 31) + Boolean.hashCode(this.isDrivingModeSheetToggled)) * 31) + this.drivingMode.hashCode();
        }

        public String toString() {
            return "NavigationRunning(navigationData=" + this.navigationData + ", destinationAddress=" + this.destinationAddress + ", showSkipButton=" + this.showSkipButton + ", isGpx=" + this.isGpx + ", isSmartRangeEnabled=" + this.isSmartRangeEnabled + ", isDrivingModeSheetToggled=" + this.isDrivingModeSheetToggled + ", drivingMode=" + this.drivingMode + Constants.CLOSER;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigationRunning(NavigationData navigationData, String str, boolean z, boolean z2, boolean z3, boolean z4, SmartRangeManager.DrivingMode drivingMode) {
            super(null);
            Intrinsics.checkNotNullParameter(drivingMode, "drivingMode");
            this.navigationData = navigationData;
            this.destinationAddress = str;
            this.showSkipButton = z;
            this.isGpx = z2;
            this.isSmartRangeEnabled = z3;
            this.isDrivingModeSheetToggled = z4;
            this.drivingMode = drivingMode;
        }

        public final NavigationData getNavigationData() {
            return this.navigationData;
        }

        public final String getDestinationAddress() {
            return this.destinationAddress;
        }

        public final boolean getShowSkipButton() {
            return this.showSkipButton;
        }

        public final boolean isGpx() {
            return this.isGpx;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public boolean isSmartRangeEnabled() {
            return this.isSmartRangeEnabled;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public boolean isDrivingModeSheetToggled() {
            return this.isDrivingModeSheetToggled;
        }

        public /* synthetic */ NavigationRunning(NavigationData navigationData, String str, boolean z, boolean z2, boolean z3, boolean z4, SmartRangeManager.DrivingMode drivingMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(navigationData, str, z, z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4, (i & 64) != 0 ? SmartRangeManager.DrivingMode.NORMAL : drivingMode);
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public SmartRangeManager.DrivingMode getDrivingMode() {
            return this.drivingMode;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public NavigatorActivityLayoutState copyState(boolean isSmartRangeEnabled, boolean isDrivingModeSheetToggled, SmartRangeManager.DrivingMode drivingMode) {
            NavigationData navigationData = this.navigationData;
            String str = this.destinationAddress;
            boolean z = this.showSkipButton;
            boolean z2 = this.isGpx;
            if (drivingMode == null) {
                drivingMode = SmartRangeManager.DrivingMode.NORMAL;
            }
            return copy(navigationData, str, z, z2, isSmartRangeEnabled, isDrivingModeSheetToggled, drivingMode);
        }
    }

    /* JADX INFO: compiled from: NavigatorActivityLayoutState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u0018\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JS\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0014\u0010\t\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0014\u0010\n\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$NavigationPaused;", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState;", "route", "Lcom/here/sdk/routing/Route;", "destinationAddress", "", "hasTollCost", "", "showUserLocationButton", "isSmartRangeEnabled", "isDrivingModeSheetToggled", "drivingMode", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "<init>", "(Lcom/here/sdk/routing/Route;Ljava/lang/String;ZZZZLit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;)V", "getRoute", "()Lcom/here/sdk/routing/Route;", "getDestinationAddress", "()Ljava/lang/String;", "getHasTollCost", "()Z", "getShowUserLocationButton", "getDrivingMode", "()Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "copyState", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigationPaused extends NavigatorActivityLayoutState {
        private final String destinationAddress;
        private final SmartRangeManager.DrivingMode drivingMode;
        private final boolean hasTollCost;
        private final boolean isDrivingModeSheetToggled;
        private final boolean isSmartRangeEnabled;
        private final Route route;
        private final boolean showUserLocationButton;

        public static /* synthetic */ NavigationPaused copy$default(NavigationPaused navigationPaused, Route route, String str, boolean z, boolean z2, boolean z3, boolean z4, SmartRangeManager.DrivingMode drivingMode, int i, Object obj) {
            if ((i & 1) != 0) {
                route = navigationPaused.route;
            }
            if ((i & 2) != 0) {
                str = navigationPaused.destinationAddress;
            }
            if ((i & 4) != 0) {
                z = navigationPaused.hasTollCost;
            }
            if ((i & 8) != 0) {
                z2 = navigationPaused.showUserLocationButton;
            }
            if ((i & 16) != 0) {
                z3 = navigationPaused.isSmartRangeEnabled;
            }
            if ((i & 32) != 0) {
                z4 = navigationPaused.isDrivingModeSheetToggled;
            }
            if ((i & 64) != 0) {
                drivingMode = navigationPaused.drivingMode;
            }
            boolean z5 = z4;
            SmartRangeManager.DrivingMode drivingMode2 = drivingMode;
            boolean z6 = z3;
            boolean z7 = z;
            return navigationPaused.copy(route, str, z7, z2, z6, z5, drivingMode2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Route getRoute() {
            return this.route;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDestinationAddress() {
            return this.destinationAddress;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getHasTollCost() {
            return this.hasTollCost;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShowUserLocationButton() {
            return this.showUserLocationButton;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsSmartRangeEnabled() {
            return this.isSmartRangeEnabled;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsDrivingModeSheetToggled() {
            return this.isDrivingModeSheetToggled;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final SmartRangeManager.DrivingMode getDrivingMode() {
            return this.drivingMode;
        }

        public final NavigationPaused copy(Route route, String destinationAddress, boolean hasTollCost, boolean showUserLocationButton, boolean isSmartRangeEnabled, boolean isDrivingModeSheetToggled, SmartRangeManager.DrivingMode drivingMode) {
            Intrinsics.checkNotNullParameter(drivingMode, "drivingMode");
            return new NavigationPaused(route, destinationAddress, hasTollCost, showUserLocationButton, isSmartRangeEnabled, isDrivingModeSheetToggled, drivingMode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigationPaused)) {
                return false;
            }
            NavigationPaused navigationPaused = (NavigationPaused) other;
            return Intrinsics.areEqual(this.route, navigationPaused.route) && Intrinsics.areEqual(this.destinationAddress, navigationPaused.destinationAddress) && this.hasTollCost == navigationPaused.hasTollCost && this.showUserLocationButton == navigationPaused.showUserLocationButton && this.isSmartRangeEnabled == navigationPaused.isSmartRangeEnabled && this.isDrivingModeSheetToggled == navigationPaused.isDrivingModeSheetToggled && this.drivingMode == navigationPaused.drivingMode;
        }

        public int hashCode() {
            Route route = this.route;
            int iHashCode = (route == null ? 0 : route.hashCode()) * 31;
            String str = this.destinationAddress;
            return ((((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.hasTollCost)) * 31) + Boolean.hashCode(this.showUserLocationButton)) * 31) + Boolean.hashCode(this.isSmartRangeEnabled)) * 31) + Boolean.hashCode(this.isDrivingModeSheetToggled)) * 31) + this.drivingMode.hashCode();
        }

        public String toString() {
            return "NavigationPaused(route=" + this.route + ", destinationAddress=" + this.destinationAddress + ", hasTollCost=" + this.hasTollCost + ", showUserLocationButton=" + this.showUserLocationButton + ", isSmartRangeEnabled=" + this.isSmartRangeEnabled + ", isDrivingModeSheetToggled=" + this.isDrivingModeSheetToggled + ", drivingMode=" + this.drivingMode + Constants.CLOSER;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigationPaused(Route route, String str, boolean z, boolean z2, boolean z3, boolean z4, SmartRangeManager.DrivingMode drivingMode) {
            super(null);
            Intrinsics.checkNotNullParameter(drivingMode, "drivingMode");
            this.route = route;
            this.destinationAddress = str;
            this.hasTollCost = z;
            this.showUserLocationButton = z2;
            this.isSmartRangeEnabled = z3;
            this.isDrivingModeSheetToggled = z4;
            this.drivingMode = drivingMode;
        }

        public final Route getRoute() {
            return this.route;
        }

        public final String getDestinationAddress() {
            return this.destinationAddress;
        }

        public final boolean getHasTollCost() {
            return this.hasTollCost;
        }

        public final boolean getShowUserLocationButton() {
            return this.showUserLocationButton;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public boolean isSmartRangeEnabled() {
            return this.isSmartRangeEnabled;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public boolean isDrivingModeSheetToggled() {
            return this.isDrivingModeSheetToggled;
        }

        public /* synthetic */ NavigationPaused(Route route, String str, boolean z, boolean z2, boolean z3, boolean z4, SmartRangeManager.DrivingMode drivingMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(route, str, z, z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4, (i & 64) != 0 ? SmartRangeManager.DrivingMode.NORMAL : drivingMode);
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public SmartRangeManager.DrivingMode getDrivingMode() {
            return this.drivingMode;
        }

        @Override // com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorActivityLayoutState
        public NavigatorActivityLayoutState copyState(boolean isSmartRangeEnabled, boolean isDrivingModeSheetToggled, SmartRangeManager.DrivingMode drivingMode) {
            Route route = this.route;
            String str = this.destinationAddress;
            boolean z = this.hasTollCost;
            boolean z2 = this.showUserLocationButton;
            if (drivingMode == null) {
                drivingMode = SmartRangeManager.DrivingMode.NORMAL;
            }
            return copy(route, str, z, z2, isSmartRangeEnabled, isDrivingModeSheetToggled, drivingMode);
        }
    }

    public final boolean isInputSearch() {
        return this instanceof InputSearch;
    }

    public final boolean isNavigationIdle() {
        return this instanceof NavigationIdle;
    }

    public final boolean isNavigationRunning() {
        return this instanceof NavigationRunning;
    }

    public final boolean isNavigationPaused() {
        return this instanceof NavigationPaused;
    }
}
