package com.smartcane.guardian.ui.viewmodels;

@kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\u0008\t\n\u0002\u0010\u0002\n\u0002\u0008\u0008\u0012\u0001\u0000\u0018\u0000B\u0007\u00A2\u0006\u0004\u0008\u0002\u0010\u0003J\n\u0010\u001A2\u0004\u0010\u001C(\u00058\u000BJ\n\u0010\u001D2\u0004\u0010\u001E(\u00058\u0005J\u0004\u0010\u001F8\u0005J\u000C\u0010 2\u0004\u0010\u001C(\u00058\u000BH\u0002J\u0006\u0010!8\u0005H\u0002J\u0006\u0010\"8\u0005H\u0002R\u000C\u0010\u0004H\u0003X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0008H\u0004\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\n\u0010\u000BR\u000C\u0010\u000CH\u0003X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\rH\u0004\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u000E\u0010\u000BR\u000C\u0010\u000FH\u0007X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0012H\u0008\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u0013\u0010\u000BR\u000C\u0010\u0014H\u0003X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0015H\u0004\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u0016\u0010\u000BR\u000C\u0010\u0017H\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0018H\n\u00A2\u0006\u0008\n\u0000\u001A\u0004\u0008\u0019\u0010\u000B\u00F2\u0001T\n\u00020\u0001\n\u00020\u0007\n\u0006\u0012\u0002\u0018\u00010\u0006\n\u0006\u0012\u0002\u0018\u00020\u0005\n\u0006\u0012\u0002\u0018\u00020\t\n\u00020\u0011\n\n\u0012\u0002\u0018\u0005\u0012\u0002\u0018\u00010\u0010\n\u0006\u0012\u0002\u0018\u00060\u0005\n\u0006\u0012\u0002\u0018\u00060\t\n\u0006\u0012\u0002\u0018\u00050\u0005\n\u0006\u0012\u0002\u0018\u00050\t\n\u00020\u001B\u00A8\u0006#"}, d2 = {"Lcom/smartcane/guardian/ui/viewmodels/AnalyticsViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_weeklySteps", "Landroidx/lifecycle/MutableLiveData;", "", "", "weeklySteps", "Landroidx/lifecycle/LiveData;", "getWeeklySteps", "()Landroidx/lifecycle/LiveData;", "_alertCounts", "alertCounts", "getAlertCounts", "_routeTypes", "", "", "routeTypes", "getRouteTypes", "_performanceScores", "performanceScores", "getPerformanceScores", "_timeRange", "timeRange", "getTimeRange", "loadDataForTimeRange", "", "range", "generateReport", "type", "exportData", "loadAnalyticsData", "generateWeeklyReport", "generateMonthlyReport", "app_debug"}, xs= "", pn = "", xi = 48)
public final class AnalyticsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<java.lang.Float>> _weeklySteps = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<java.lang.Float>> weeklySteps = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<java.lang.Float>> _alertCounts = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<java.lang.Float>> alertCounts = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.Map<java.lang.String, java.lang.Float>> _routeTypes = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.Map<java.lang.String, java.lang.Float>> routeTypes = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<java.lang.Float>> _performanceScores = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<java.lang.Float>> performanceScores = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _timeRange = null;

    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.String> timeRange = null;

    public AnalyticsViewModel() {
        super();
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<java.lang.Float>> getWeeklySteps() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<java.lang.Float>> getAlertCounts() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.Map<java.lang.String, java.lang.Float>> getRouteTypes() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<java.lang.Float>> getPerformanceScores() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.String> getTimeRange() {
        return null;
    }

    public final void loadDataForTimeRange(@org.jetbrains.annotations.NotNull() java.lang.String range) {
    }

    @org.jetbrains.annotations.NotNull()
    public final java.lang.String generateReport(@org.jetbrains.annotations.NotNull() java.lang.String type) {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.lang.String exportData() {
        return null;
    }

    private final void loadAnalyticsData(java.lang.String range) {
    }

    private final java.lang.String generateWeeklyReport() {
        return null;
    }

    private final java.lang.String generateMonthlyReport() {
        return null;
    }
}
