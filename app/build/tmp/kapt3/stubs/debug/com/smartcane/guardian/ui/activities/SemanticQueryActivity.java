package com.smartcane.guardian.ui.activities;

@kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000E\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0003\u0012\u0001\u0000\u0018\u0000  :\u0001 B\u0007\u00A2\u0006\u0004\u0008\u0002\u0010\u0003J\u000C\u0010\u00082\u0004\u0010\n(\u00048\u0003H\u0014J\u0006\u0010\u000C8\u0003H\u0002J\u0006\u0010\r8\u0003H\u0002J\u0006\u0010\u000E8\u0003H\u0002J\u0006\u0010\u000F8\u0003H\u0002J\u0006\u0010\u00108\u0003H\u0002J\u0006\u0010\u00118\u0003H\u0002J\u0006\u0010\u00128\u0003H\u0002J\u000C\u0010\u00132\u0004\u0010\u0014(\u00058\u0003H\u0002J\u0006\u0010\u00168\u0002H\u0002J\u0006\u0010\u00178\u0003H\u0002J\u001D\u0010\u00182\u0004\u0010\u0019(\u00062\u0004\u0010\u001B(\u00072\u0004\u0010\u001D(\u00088\u0003H\u0016\u00A2\u0006\u0002\u0010\u001FR\u000C\u0010\u0004H\u0001X\u0082.\u00A2\u0006\u0002\n\u0000R\u000C\u0010\u0006H\u0002X\u0082\u000E\u00A2\u0006\u0002\n\u0000\u00F2\u0001,\n\u00020\u0001\n\u00020\u0005\n\u00020\u0007\n\u00020\t\n\u0004\u0018\u00010\u000B\n\u00020\u0015\n\u00020\u001A\n\u0008\u0012\u0004\u0008\u0001\u0018\u00050\u001C\n\u00020\u001E\u00A8\u0006!"}, d2 = {"Lcom/smartcane/guardian/ui/activities/SemanticQueryActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "binding", "Lcom/smartcane/guardian/databinding/ActivitySemanticQueryBinding;", "isRecording", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setupToolbar", "setupVoiceInput", "setupQueryHistory", "toggleVoiceRecording", "updateVoiceButton", "startVoiceRecording", "stopVoiceRecording", "processQuery", "query", "", "checkAudioPermission", "requestAudioPermission", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "Companion", "app_debug"}, xs= "", pn = "", xi = 48)
public final class SemanticQueryActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.smartcane.guardian.databinding.ActivitySemanticQueryBinding binding;

    private boolean isRecording = false;

    @org.jetbrains.annotations.NotNull()
    public static final com.smartcane.guardian.ui.activities.SemanticQueryActivity.Companion Companion = null;

    private static final int RECORD_AUDIO_REQUEST_CODE = 1001;

    public SemanticQueryActivity() {
        super();
    }

    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable() android.os.Bundle savedInstanceState) {
    }

    private final void setupToolbar() {
    }

    private final void setupVoiceInput() {
    }

    private final void setupQueryHistory() {
    }

    private final void toggleVoiceRecording() {
    }

    private final void updateVoiceButton() {
    }

    private final void startVoiceRecording() {
    }

    private final void stopVoiceRecording() {
    }

    private final void processQuery(java.lang.String query) {
    }

    private final boolean checkAudioPermission() {
        return false;
    }

    private final void requestAudioPermission() {
    }

    @java.lang.Override()
    public void onRequestPermissionsResult(int requestCode, @org.jetbrains.annotations.NotNull() java.lang.String[] permissions, @org.jetbrains.annotations.NotNull() int[] grantResults) {
    }

    @kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\u0008\u0086\u0003\u0012\u0001\u0000\u0018\u0000B\t\u0008\u0002\u00A2\u0006\u0004\u0008\u0002\u0010\u0003R\u0007\u0010\u0004H\u0001X\u0082T\u00F2\u0001\u0008\n\u00020\u0001\n\u00020\u0005\u00A8\u0006\u0006"}, d2 = {"Lcom/smartcane/guardian/ui/activities/SemanticQueryActivity$Companion;", "", "<init>", "()V", "RECORD_AUDIO_REQUEST_CODE", "", "app_debug"}, xs= "", pn = "", xi = 48)
    public static final class Companion {

        private Companion() {
            super();
        }
    }
}
