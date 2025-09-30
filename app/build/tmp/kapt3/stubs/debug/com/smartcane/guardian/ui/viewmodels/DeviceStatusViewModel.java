package com.smartcane.guardian.ui.viewmodels;

@kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000E\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\u0012\u0001\u0000\u0018\u0000:\u0001\u001CB\u0007\u00A2\u0006\u0004\u0008\u0002\u0010\u0003J\u0004\u0010\u00178\rJ\u0004\u0010\u00198\rJ\u0004\u0010\u001A8\rJ\u0006\u0010\u001B8\rH\u0002R\u000C\u0010\u0004H\u0002X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0007H\u0003\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\t\u0010\nR\u000C\u0010\u000BH\u0005X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\rH\u0006\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u000E\u0010\nR\u000C\u0010\u000FH\u0008X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0011H\t\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u0012\u0010\nR\u000C\u0010\u0013H\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0015H\u000C\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u0016\u0010\n\u00F2\u0001`\n\u00020\u0001\n\u00020\u0006\n\u0006\u0012\u0002\u0018\u00010\u0005\n\u0006\u0012\u0002\u0018\u00010\u0008\n\u00020\u000C\n\u0006\u0012\u0002\u0018\u00040\u0005\n\u0006\u0012\u0002\u0018\u00040\u0008\n\n\u0012\u0002\u0018\u0004\u0012\u0002\u0018\u00040\u0010\n\u0006\u0012\u0002\u0018\u00070\u0005\n\u0006\u0012\u0002\u0018\u00070\u0008\n\u00020\u0014\n\u0006\u0012\u0002\u0018\n0\u0005\n\u0006\u0012\u0002\u0018\n0\u0008\n\u00020\u0018\u00A8\u0006\u001D"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/DeviceStatusViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_batteryLevel", "Landroidx/lifecycle/MutableLiveData;", "", "batteryLevel", "Landroidx/lifecycle/LiveData;", "getBatteryLevel", "()Landroidx/lifecycle/LiveData;", "_connectionStatus", "", "connectionStatus", "getConnectionStatus", "_sensorStatus", "", "sensorStatus", "getSensorStatus", "_deviceInfo", "Lcom/smartcane/guardian/ui/viewmodels/DeviceStatusViewModel$DeviceInfo;", "deviceInfo", "getDeviceInfo", "refreshDeviceStatus", "", "calibrateSensors", "runDiagnostics", "loadDeviceStatus", "DeviceInfo", "app_debug"}, xs= "", pn = "", xi = 48)
public final class DeviceStatusViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> _batteryLevel = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Integer> batteryLevel = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _connectionStatus = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.String> connectionStatus = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.Map<java.lang.String, java.lang.String>> _sensorStatus = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.Map<java.lang.String, java.lang.String>> sensorStatus = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.smartcane.guardian.ui.viewmodels.DeviceStatusViewModel.DeviceInfo> _deviceInfo = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.smartcane.guardian.ui.viewmodels.DeviceStatusViewModel.DeviceInfo> deviceInfo = null;

    public DeviceStatusViewModel() {
        super();
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Integer> getBatteryLevel() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.String> getConnectionStatus() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.Map<java.lang.String, java.lang.String>> getSensorStatus() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.smartcane.guardian.ui.viewmodels.DeviceStatusViewModel.DeviceInfo> getDeviceInfo() {
        return null;
    }

    public final void refreshDeviceStatus() {
    }

    public final void calibrateSensors() {
    }

    public final void runDiagnostics() {
    }

    private final void loadDeviceStatus() {
    }

    @kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\u0008\t\n\u0002\u0010\u000B\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0008\u0012\u0001\u0000\u0018\u0000B\u0019\u0012\u0004\u0010\u0002(\u0001\u0012\u0004\u0010\u0004(\u0001\u0012\u0004\u0010\u0005(\u0001\u00A2\u0006\u0004\u0008\u0006\u0010\u0007J\u0007\u0010\u00088\u0001H\u00C6\u0003J\u0007\u0010\t8\u0001H\u00C6\u0003J\u0007\u0010\n8\u0001H\u00C6\u0003J\u001F\u0010\u000B2\u0006\u0008\u0002\u0010\u0002(\u00012\u0006\u0008\u0002\u0010\u0004(\u00012\u0006\u0008\u0002\u0010\u0005(\u00018\u0002H\u00C6\u0001J\r\u0010\u000C2\u0004\u0010\u000E(\u00048\u0003H\u00D6\u0003J\u0007\u0010\u000F8\u0005H\u00D6\u0001J\u0007\u0010\u00118\u0001H\u00D6\u0001R\t\u0010\u0002H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0004H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0005H\u0001\u00A2\u0006\u0002\n\u0000\u00F2\u0001\u001A\n\u00020\u0001\n\u00020\u0003\n\u00020\u0000\n\u00020\r\n\u0004\u0018\u00010\u0001\n\u00020\u0010\u00A8\u0006\u0012"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/DeviceStatusViewModel$DeviceInfo;", "", "name", "", "firmwareVersion", "lastSync", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, xs= "", pn = "", xi = 48)
    public static final class DeviceInfo {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String name = null;

        @org.jetbrains.annotations.NotNull()
        private final java.lang.String firmwareVersion = null;

        @org.jetbrains.annotations.NotNull()
        private final java.lang.String lastSync = null;

        @org.jetbrains.annotations.NotNull()
        public final com.smartcane.guardian.ui.viewmodels.DeviceStatusViewModel.DeviceInfo copy(@org.jetbrains.annotations.NotNull() java.lang.String name, @org.jetbrains.annotations.NotNull() java.lang.String firmwareVersion, @org.jetbrains.annotations.NotNull() java.lang.String lastSync) {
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

        public DeviceInfo(@org.jetbrains.annotations.NotNull() java.lang.String name, @org.jetbrains.annotations.NotNull() java.lang.String firmwareVersion, @org.jetbrains.annotations.NotNull() java.lang.String lastSync) {
            super();
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getName() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getFirmwareVersion() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }

        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getLastSync() {
            return null;
        }
    }
}
