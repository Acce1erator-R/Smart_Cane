package com.smartcane.guardian.ui.viewmodels;

@kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u000B\n\u0002\u0008\u000C\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000E\u0012\u0001\u0000\u0018\u0000B\u0007\u00A2\u0006\u0004\u0008\u0002\u0010\u0003J\n\u0010\u001E2\u0004\u0010 (\u000C8\u000BJ\n\u0010\"2\u0004\u0010#(\u00018\u000BJ\n\u0010$2\u0004\u0010%(\u00048\u000BJ\n\u0010&2\u0004\u0010'(\u00078\u000BJ\n\u0010(2\u0004\u0010'(\u00078\u000BJ\n\u0010)2\u0004\u0010'(\u00078\u000BJ\n\u0010*2\u0004\u0010'(\u00078\u000BJ\u0004\u0010+8\u000BJ\u0006\u0010,8\u000BH\u0002J\u0006\u0010-8\u000BH\u0002J\u0006\u0010.8\u0001H\u0002R\u000C\u0010\u0004H\u0002X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0007H\u0003\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\t\u0010\nR\u000C\u0010\u000BH\u0005X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\rH\u0006\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u000E\u0010\nR\u000C\u0010\u000FH\u0008X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0011H\t\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u0012\u0010\nR\u000C\u0010\u0013H\u0008X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0014H\t\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u0015\u0010\nR\u000C\u0010\u0016H\u0008X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0017H\t\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u0018\u0010\nR\u000C\u0010\u0019H\u0008X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u001AH\t\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u001B\u0010\nR\u000C\u0010\u001CH\nX\u0082.\u00A2\u0006\u0002\n\u0000\u00F2\u0001L\n\u00020\u0001\n\u00020\u0006\n\u0006\u0012\u0002\u0018\u00010\u0005\n\u0006\u0012\u0002\u0018\u00010\u0008\n\u00020\u000C\n\u0006\u0012\u0002\u0018\u00040\u0005\n\u0006\u0012\u0002\u0018\u00040\u0008\n\u00020\u0010\n\u0006\u0012\u0002\u0018\u00070\u0005\n\u0006\u0012\u0002\u0018\u00070\u0008\n\u00020\u001D\n\u00020\u001F\n\u00020!\u00A8\u0006/"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_currentLanguage", "Landroidx/lifecycle/MutableLiveData;", "", "currentLanguage", "Landroidx/lifecycle/LiveData;", "getCurrentLanguage", "()Landroidx/lifecycle/LiveData;", "_fontSize", "", "fontSize", "getFontSize", "_highContrastMode", "", "highContrastMode", "getHighContrastMode", "_voiceFeedback", "voiceFeedback", "getVoiceFeedback", "_vibrationFeedback", "vibrationFeedback", "getVibrationFeedback", "_locationSharing", "locationSharing", "getLocationSharing", "sharedPreferences", "Landroid/content/SharedPreferences;", "initialize", "", "context", "Landroid/content/Context;", "setLanguage", "language", "setFontSize", "size", "setHighContrastMode", "enabled", "setVoiceFeedback", "setVibrationFeedback", "setLocationSharing", "resetToDefaults", "loadSettings", "saveSettings", "getSystemLanguage", "app_debug"}, xs= "", pn = "", xi = 48)
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _currentLanguage = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.String> currentLanguage = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Float> _fontSize = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Float> fontSize = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _highContrastMode = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Boolean> highContrastMode = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _voiceFeedback = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Boolean> voiceFeedback = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _vibrationFeedback = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Boolean> vibrationFeedback = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _locationSharing = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Boolean> locationSharing = null;

    private android.content.SharedPreferences sharedPreferences;

    public SettingsViewModel() {
        super();
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.String> getCurrentLanguage() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Float> getFontSize() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Boolean> getHighContrastMode() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Boolean> getVoiceFeedback() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Boolean> getVibrationFeedback() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Boolean> getLocationSharing() {
        return null;
    }

    public final void initialize(@org.jetbrains.annotations.NotNull() android.content.Context context) {
    }

    public final void setLanguage(@org.jetbrains.annotations.NotNull() java.lang.String language) {
    }

    public final void setFontSize(float size) {
    }

    public final void setHighContrastMode(boolean enabled) {
    }

    public final void setVoiceFeedback(boolean enabled) {
    }

    public final void setVibrationFeedback(boolean enabled) {
    }

    public final void setLocationSharing(boolean enabled) {
    }

    public final void resetToDefaults() {
    }

    private final void loadSettings() {
    }

    private final void saveSettings() {
    }

    private final java.lang.String getSystemLanguage() {
        return null;
    }
}
