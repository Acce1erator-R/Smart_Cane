package com.smartcane.guardian.data.models;

@kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\u0008\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0008\u0012\u0001\u0000\u0018\u0000BA\u0012\u0004\u0010\u0002(\u0001\u0012\u0004\u0010\u0004(\u0002\u0012\u0004\u0010\u0006(\u0001\u0012\u0004\u0010\u0007(\u0001\u0012\u0004\u0010\u0008(\u0003\u0012\u0004\u0010\n(\u0001\u0012\u0004\u0010\u000B(\u0004\u0012\u0006\u0008\u0002\u0010\r(\u0005\u0012\u0006\u0008\u0002\u0010\u000F(\u0006\u00A2\u0006\u0004\u0008\u0010\u0010\u0011J\u0007\u0010\u00128\u0001H\u00C6\u0003J\u0007\u0010\u00138\u0002H\u00C6\u0003J\u0007\u0010\u00148\u0001H\u00C6\u0003J\u0007\u0010\u00158\u0001H\u00C6\u0003J\u0007\u0010\u00168\u0003H\u00C6\u0003J\u0007\u0010\u00178\u0001H\u00C6\u0003J\u0007\u0010\u00188\u0004H\u00C6\u0003J\u0007\u0010\u00198\u0005H\u00C6\u0003J\u0007\u0010\u001A8\u0006H\u00C6\u0003JO\u0010\u001B2\u0006\u0008\u0002\u0010\u0002(\u00012\u0006\u0008\u0002\u0010\u0004(\u00022\u0006\u0008\u0002\u0010\u0006(\u00012\u0006\u0008\u0002\u0010\u0007(\u00012\u0006\u0008\u0002\u0010\u0008(\u00032\u0006\u0008\u0002\u0010\n(\u00012\u0006\u0008\u0002\u0010\u000B(\u00042\u0006\u0008\u0002\u0010\r(\u00052\u0006\u0008\u0002\u0010\u000F(\u00068\u0007H\u00C6\u0001J\r\u0010\u001C2\u0004\u0010\u001D(\u00088\u0005H\u00D6\u0003J\u0007\u0010\u001E8\tH\u00D6\u0001J\u0007\u0010 8\u0001H\u00D6\u0001R\t\u0010\u0002H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0004H\u0002\u00A2\u0006\u0002\n\u0000R\t\u0010\u0006H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0007H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0008H\u0003\u00A2\u0006\u0002\n\u0000R\t\u0010\nH\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u000BH\u0004\u00A2\u0006\u0002\n\u0000R\t\u0010\rH\u0005\u00A2\u0006\u0002\n\u0000R\t\u0010\u000FH\u0006\u00A2\u0006\u0002\n\u0000\u00F2\u0001,\n\u00020\u0001\n\u00020\u0003\n\u00020\u0005\n\u00020\t\n\u00020\u000C\n\u00020\u000E\n\u0004\u0018\u00010\u0003\n\u00020\u0000\n\u0004\u0018\u00010\u0001\n\u00020\u001F\u00A8\u0006!"}, d2 = {"Lcom/smartcane/guardian/data/models/AlertItem;", "", "id", "", "type", "Lcom/smartcane/guardian/data/models/AlertType;", "title", "description", "timestamp", "Ljava/util/Date;", "location", "severity", "Lcom/smartcane/guardian/data/models/AlertSeverity;", "isRead", "", "actionTaken", "<init>", "(Ljava/lang/String;Lcom/smartcane/guardian/data/models/AlertType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Lcom/smartcane/guardian/data/models/AlertSeverity;ZLjava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, xs= "", pn = "", xi = 48)
public final class AlertItem {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;

    @org.jetbrains.annotations.NotNull()
    private final com.smartcane.guardian.data.models.AlertType type = null;

    @org.jetbrains.annotations.NotNull()
    private final java.lang.String title = null;

    @org.jetbrains.annotations.NotNull()
    private final java.lang.String description = null;

    @org.jetbrains.annotations.NotNull()
    private final java.util.Date timestamp = null;

    @org.jetbrains.annotations.NotNull()
    private final java.lang.String location = null;

    @org.jetbrains.annotations.NotNull()
    private final com.smartcane.guardian.data.models.AlertSeverity severity = null;

    private final boolean isRead = false;

    @org.jetbrains.annotations.Nullable()
    private final java.lang.String actionTaken = null;

    @org.jetbrains.annotations.NotNull()
    public final com.smartcane.guardian.data.models.AlertItem copy(@org.jetbrains.annotations.NotNull() java.lang.String id, @org.jetbrains.annotations.NotNull() com.smartcane.guardian.data.models.AlertType type, @org.jetbrains.annotations.NotNull() java.lang.String title, @org.jetbrains.annotations.NotNull() java.lang.String description, @org.jetbrains.annotations.NotNull() java.util.Date timestamp, @org.jetbrains.annotations.NotNull() java.lang.String location, @org.jetbrains.annotations.NotNull() com.smartcane.guardian.data.models.AlertSeverity severity, boolean isRead, @org.jetbrains.annotations.Nullable() java.lang.String actionTaken) {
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

    public AlertItem(@org.jetbrains.annotations.NotNull() java.lang.String id, @org.jetbrains.annotations.NotNull() com.smartcane.guardian.data.models.AlertType type, @org.jetbrains.annotations.NotNull() java.lang.String title, @org.jetbrains.annotations.NotNull() java.lang.String description, @org.jetbrains.annotations.NotNull() java.util.Date timestamp, @org.jetbrains.annotations.NotNull() java.lang.String location, @org.jetbrains.annotations.NotNull() com.smartcane.guardian.data.models.AlertSeverity severity, boolean isRead, @org.jetbrains.annotations.Nullable() java.lang.String actionTaken) {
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
    public final com.smartcane.guardian.data.models.AlertType component2() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final com.smartcane.guardian.data.models.AlertType getType() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTitle() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDescription() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.util.Date component5() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.util.Date getTimestamp() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLocation() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final com.smartcane.guardian.data.models.AlertSeverity component7() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final com.smartcane.guardian.data.models.AlertSeverity getSeverity() {
        return null;
    }

    public final boolean component8() {
        return false;
    }

    public final boolean isRead() {
        return false;
    }

    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }

    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getActionTaken() {
        return null;
    }
}
