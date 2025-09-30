package com.smartcane.guardian.ui.viewmodels;

@kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000B\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0012\u0001\u0000\u0018\u0000:\u0001\u001AB\u0007\u00A2\u0006\u0004\u0008\u0002\u0010\u0003J\n\u0010\u00142\u0004\u0010\u0016(\u00018\u000BJ\n\u0010\u00172\u0004\u0010\u0018(\u00048\u000BJ\u0004\u0010\u00198\u000BR\u000C\u0010\u0004H\u0002X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0007H\u0003\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\t\u0010\nR\u000C\u0010\u000BH\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u000EH\u0007\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u000F\u0010\nR\u000C\u0010\u0010H\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0012H\n\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u0013\u0010\n\u00F2\u0001L\n\u00020\u0001\n\u00020\u0006\n\u0006\u0012\u0002\u0018\u00010\u0005\n\u0006\u0012\u0002\u0018\u00010\u0008\n\u00020\r\n\u0006\u0012\u0002\u0018\u00040\u000C\n\u0006\u0012\u0002\u0018\u00050\u0005\n\u0006\u0012\u0002\u0018\u00050\u0008\n\u00020\u0011\n\u0006\u0012\u0002\u0018\u00080\u0005\n\u0006\u0012\u0002\u0018\u00080\u0008\n\u00020\u0015\u00A8\u0006\u001B"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/MainViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_userLocation", "Landroidx/lifecycle/MutableLiveData;", "Lcom/google/android/gms/maps/model/LatLng;", "userLocation", "Landroidx/lifecycle/LiveData;", "getUserLocation", "()Landroidx/lifecycle/LiveData;", "_hazardAlerts", "", "Lcom/smartcane/guardian/ui/viewmodels/MainViewModel$HazardAlert;", "hazardAlerts", "getHazardAlerts", "_sosTriggered", "", "sosTriggered", "getSosTriggered", "updateUserLocation", "", "location", "addHazardAlert", "alert", "triggerSOS", "HazardAlert", "app_debug"}, xs= "", pn = "", xi = 48)
public final class MainViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.google.android.gms.maps.model.LatLng> _userLocation = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.google.android.gms.maps.model.LatLng> userLocation = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.smartcane.guardian.ui.viewmodels.MainViewModel.HazardAlert>> _hazardAlerts = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.smartcane.guardian.ui.viewmodels.MainViewModel.HazardAlert>> hazardAlerts = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _sosTriggered = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Boolean> sosTriggered = null;

    public MainViewModel() {
        super();
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.google.android.gms.maps.model.LatLng> getUserLocation() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.smartcane.guardian.ui.viewmodels.MainViewModel.HazardAlert>> getHazardAlerts() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Boolean> getSosTriggered() {
        return null;
    }

    public final void updateUserLocation(@org.jetbrains.annotations.NotNull() com.google.android.gms.maps.model.LatLng location) {
    }

    public final void addHazardAlert(@org.jetbrains.annotations.NotNull() com.smartcane.guardian.ui.viewmodels.MainViewModel.HazardAlert alert) {
    }

    public final void triggerSOS() {
    }

    @kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u000B\n\u0002\u0010\u000B\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0008\u0012\u0001\u0000\u0018\u0000B+\u0012\u0004\u0010\u0002(\u0001\u0012\u0004\u0010\u0004(\u0001\u0012\u0004\u0010\u0005(\u0002\u0012\u0004\u0010\u0007(\u0001\u0012\u0004\u0010\u0008(\u0003\u0012\u0004\u0010\n(\u0001\u00A2\u0006\u0004\u0008\u000B\u0010\u000CJ\u0007\u0010\r8\u0001H\u00C6\u0003J\u0007\u0010\u000E8\u0001H\u00C6\u0003J\u0007\u0010\u000F8\u0002H\u00C6\u0003J\u0007\u0010\u00108\u0001H\u00C6\u0003J\u0007\u0010\u00118\u0003H\u00C6\u0003J\u0007\u0010\u00128\u0001H\u00C6\u0003J7\u0010\u00132\u0006\u0008\u0002\u0010\u0002(\u00012\u0006\u0008\u0002\u0010\u0004(\u00012\u0006\u0008\u0002\u0010\u0005(\u00022\u0006\u0008\u0002\u0010\u0007(\u00012\u0006\u0008\u0002\u0010\u0008(\u00032\u0006\u0008\u0002\u0010\n(\u00018\u0004H\u00C6\u0001J\r\u0010\u00142\u0004\u0010\u0016(\u00068\u0005H\u00D6\u0003J\u0007\u0010\u00178\u0007H\u00D6\u0001J\u0007\u0010\u00198\u0001H\u00D6\u0001R\t\u0010\u0002H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0004H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0005H\u0002\u00A2\u0006\u0002\n\u0000R\t\u0010\u0007H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0008H\u0003\u00A2\u0006\u0002\n\u0000R\t\u0010\nH\u0001\u00A2\u0006\u0002\n\u0000\u00F2\u0001\"\n\u00020\u0001\n\u00020\u0003\n\u00020\u0006\n\u00020\t\n\u00020\u0000\n\u00020\u0015\n\u0004\u0018\u00010\u0001\n\u00020\u0018\u00A8\u0006\u001A"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/MainViewModel$HazardAlert;", "", "id", "", "type", "location", "Lcom/google/android/gms/maps/model/LatLng;", "severity", "timestamp", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/maps/model/LatLng;Ljava/lang/String;JLjava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, xs= "", pn = "", xi = 48)
    public static final class HazardAlert {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String id = null;

        @org.jetbrains.annotations.NotNull()
        private final java.lang.String type = null;

        @org.jetbrains.annotations.NotNull()
        private final com.google.android.gms.maps.model.LatLng location = null;

        @org.jetbrains.annotations.NotNull()
        private final java.lang.String severity = null;

        private final long timestamp = 0L;

        @org.jetbrains.annotations.NotNull()
        private final java.lang.String description = null;

        @org.jetbrains.annotations.NotNull()
        public final com.smartcane.guardian.ui.viewmodels.MainViewModel.HazardAlert copy(@org.jetbrains.annotations.NotNull() java.lang.String id, @org.jetbrains.annotations.NotNull() java.lang.String type, @org.jetbrains.annotations.NotNull() com.google.android.gms.maps.model.LatLng location, @org.jetbrains.annotations.NotNull() java.lang.String severity, long timestamp, @org.jetbrains.annotations.NotNull() java.lang.String description) {
            return null;
        }

        public boolean equals(@org.jetbrains.annotations.Nullable() java.lang.Object other) {
            return false;
        }

        public int hashCode() {
            return 0;
        }

        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }

        public HazardAlert(@org.jetbrains.annotations.NotNull() java.lang.String id, @org.jetbrains.annotations.NotNull() java.lang.String type, @org.jetbrains.annotations.NotNull() com.google.android.gms.maps.model.LatLng location, @org.jetbrains.annotations.NotNull() java.lang.String severity, long timestamp, @org.jetbrains.annotations.NotNull() java.lang.String description) {
            super();
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getId() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getType() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final com.google.android.gms.maps.model.LatLng component3() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final com.google.android.gms.maps.model.LatLng getLocation() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component4() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSeverity() {
            return null;
        }

        public final long component5() {
            return 0L;
        }

        public final long getTimestamp() {
            return 0L;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component6() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDescription() {
            return null;
        }
    }
}
