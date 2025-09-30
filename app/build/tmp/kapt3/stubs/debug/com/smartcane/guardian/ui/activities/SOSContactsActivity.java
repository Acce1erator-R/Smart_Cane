package com.smartcane.guardian.ui.activities;

@kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000E\n\u0002\u0008\u0003\n\u0002\u0010\u000B\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0003\u0012\u0001\u0000\u0018\u0000 \u001E:\u0001\u001EB\u0007\u00A2\u0006\u0004\u0008\u0002\u0010\u0003J\u000C\u0010\u00062\u0004\u0010\u0008(\u00038\u0002H\u0014J\u0006\u0010\n8\u0002H\u0002J\u0006\u0010\u000B8\u0002H\u0002J\u0006\u0010\u000C8\u0002H\u0002J\u0006\u0010\r8\u0002H\u0002J\u000C\u0010\u000E2\u0004\u0010\u000F(\u00048\u0002H\u0002J\u0006\u0010\u00118\u0002H\u0002J\u0006\u0010\u00128\u0002H\u0002J\u0006\u0010\u00138\u0005H\u0002J\u0006\u0010\u00158\u0002H\u0002J\u001D\u0010\u00162\u0004\u0010\u0017(\u00062\u0004\u0010\u0019(\u00072\u0004\u0010\u001B(\u00088\u0002H\u0016\u00A2\u0006\u0002\u0010\u001DR\u000C\u0010\u0004H\u0001X\u0082.\u00A2\u0006\u0002\n\u0000\u00F2\u0001,\n\u00020\u0001\n\u00020\u0005\n\u00020\u0007\n\u0004\u0018\u00010\t\n\u00020\u0010\n\u00020\u0014\n\u00020\u0018\n\u0008\u0012\u0004\u0008\u0001\u0018\u00040\u001A\n\u00020\u001C\u00A8\u0006\u001F"}, d2 = {"Lcom/smartcane/guardian/ui/activities/SOSContactsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "binding", "Lcom/smartcane/guardian/databinding/ActivitySosContactsBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setupToolbar", "setupEmergencyButtons", "setupContactsList", "setupAddContact", "makeEmergencyCall", "phoneNumber", "", "sendLocationSMS", "showAddContactDialog", "checkCallPermission", "", "requestCallPermission", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "Companion", "app_debug"}, xs= "", pn = "", xi = 48)
public final class SOSContactsActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.smartcane.guardian.databinding.ActivitySosContactsBinding binding;

    @org.jetbrains.annotations.NotNull()
    public static final com.smartcane.guardian.ui.activities.SOSContactsActivity.Companion Companion = null;

    private static final int CALL_PHONE_REQUEST_CODE = 1001;

    public SOSContactsActivity() {
        super();
    }

    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable() android.os.Bundle savedInstanceState) {
    }

    private final void setupToolbar() {
    }

    private final void setupEmergencyButtons() {
    }

    private final void setupContactsList() {
    }

    private final void setupAddContact() {
    }

    private final void makeEmergencyCall(java.lang.String phoneNumber) {
    }

    private final void sendLocationSMS() {
    }

    private final void showAddContactDialog() {
    }

    private final boolean checkCallPermission() {
        return false;
    }

    private final void requestCallPermission() {
    }

    @java.lang.Override()
    public void onRequestPermissionsResult(int requestCode, @org.jetbrains.annotations.NotNull() java.lang.String[] permissions, @org.jetbrains.annotations.NotNull() int[] grantResults) {
    }

    @kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\u0008\u0086\u0003\u0012\u0001\u0000\u0018\u0000B\t\u0008\u0002\u00A2\u0006\u0004\u0008\u0002\u0010\u0003R\u0007\u0010\u0004H\u0001X\u0082T\u00F2\u0001\u0008\n\u00020\u0001\n\u00020\u0005\u00A8\u0006\u0006"}, d2 = {"Lcom/smartcane/guardian/ui/activities/SOSContactsActivity$Companion;", "", "<init>", "()V", "CALL_PHONE_REQUEST_CODE", "", "app_debug"}, xs= "", pn = "", xi = 48)
    public static final class Companion {

        private Companion() {
            super();
        }
    }
}
