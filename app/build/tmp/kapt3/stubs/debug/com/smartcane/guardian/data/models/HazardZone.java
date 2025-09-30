package com.smartcane.guardian.data.models;

@kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000B\n\u0002\u0008\r\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0008\u0012\u0001\u0000\u0018\u0000B3\u0012\u0004\u0010\u0002(\u0001\u0012\u0004\u0010\u0004(\u0001\u0012\u0004\u0010\u0005(\u0002\u0012\u0004\u0010\u0007(\u0004\u0012\u0004\u0010\n(\u0005\u0012\u0004\u0010\u000C(\u0001\u0012\u0006\u0008\u0002\u0010\r(\u0006\u00A2\u0006\u0004\u0008\u000F\u0010\u0010J\u0007\u0010\u00118\u0001H\u00C6\u0003J\u0007\u0010\u00128\u0001H\u00C6\u0003J\u0007\u0010\u00138\u0002H\u00C6\u0003J\u0007\u0010\u00148\u0004H\u00C6\u0003J\u0007\u0010\u00158\u0005H\u00C6\u0003J\u0007\u0010\u00168\u0001H\u00C6\u0003J\u0007\u0010\u00178\u0006H\u00C6\u0003J?\u0010\u00182\u0006\u0008\u0002\u0010\u0002(\u00012\u0006\u0008\u0002\u0010\u0004(\u00012\u0006\u0008\u0002\u0010\u0005(\u00022\u0006\u0008\u0002\u0010\u0007(\u00042\u0006\u0008\u0002\u0010\n(\u00052\u0006\u0008\u0002\u0010\u000C(\u00012\u0006\u0008\u0002\u0010\r(\u00068\u0007H\u00C6\u0001J\r\u0010\u00192\u0004\u0010\u001A(\u00088\u0006H\u00D6\u0003J\u0007\u0010\u001B8\tH\u00D6\u0001J\u0007\u0010\u001D8\u0001H\u00D6\u0001R\t\u0010\u0002H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0004H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0005H\u0002\u00A2\u0006\u0002\n\u0000R\t\u0010\u0007H\u0004\u00A2\u0006\u0002\n\u0000R\t\u0010\nH\u0005\u00A2\u0006\u0002\n\u0000R\t\u0010\u000CH\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\rH\u0006\u00A2\u0006\u0002\n\u0000\u00F2\u0001.\n\u00020\u0001\n\u00020\u0003\n\u00020\u0006\n\u00020\t\n\u0006\u0012\u0002\u0018\u00030\u0008\n\u00020\u000B\n\u00020\u000E\n\u00020\u0000\n\u0004\u0018\u00010\u0001\n\u00020\u001C\u00A8\u0006\u001E"}, d2 = {"Lcom/smartcane/guardian/data/models/HazardZone;", "", "id", "", "name", "type", "Lcom/smartcane/guardian/data/models/HazardType;", "coordinates", "", "Lcom/smartcane/guardian/data/models/RoutePoint;", "severity", "Lcom/smartcane/guardian/data/models/AlertSeverity;", "description", "isActive", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/smartcane/guardian/data/models/HazardType;Ljava/util/List;Lcom/smartcane/guardian/data/models/AlertSeverity;Ljava/lang/String;Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, xs= "", pn = "", xi = 48)
public final class HazardZone {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;

    @org.jetbrains.annotations.NotNull()
    private final java.lang.String name = null;

    @org.jetbrains.annotations.NotNull()
    private final com.smartcane.guardian.data.models.HazardType type = null;

    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.smartcane.guardian.data.models.RoutePoint> coordinates = null;

    @org.jetbrains.annotations.NotNull()
    private final com.smartcane.guardian.data.models.AlertSeverity severity = null;

    @org.jetbrains.annotations.NotNull()
    private final java.lang.String description = null;

    private final boolean isActive = false;

    @org.jetbrains.annotations.NotNull()
    public final com.smartcane.guardian.data.models.HazardZone copy(@org.jetbrains.annotations.NotNull() java.lang.String id, @org.jetbrains.annotations.NotNull() java.lang.String name, @org.jetbrains.annotations.NotNull() com.smartcane.guardian.data.models.HazardType type, @org.jetbrains.annotations.NotNull() java.util.List<com.smartcane.guardian.data.models.RoutePoint> coordinates, @org.jetbrains.annotations.NotNull() com.smartcane.guardian.data.models.AlertSeverity severity, @org.jetbrains.annotations.NotNull() java.lang.String description, boolean isActive) {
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

    public HazardZone(@org.jetbrains.annotations.NotNull() java.lang.String id, @org.jetbrains.annotations.NotNull() java.lang.String name, @org.jetbrains.annotations.NotNull() com.smartcane.guardian.data.models.HazardType type, @org.jetbrains.annotations.NotNull() java.util.List<com.smartcane.guardian.data.models.RoutePoint> coordinates, @org.jetbrains.annotations.NotNull() com.smartcane.guardian.data.models.AlertSeverity severity, @org.jetbrains.annotations.NotNull() java.lang.String description, boolean isActive) {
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
    public final java.lang.String getName() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final com.smartcane.guardian.data.models.HazardType component3() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final com.smartcane.guardian.data.models.HazardType getType() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smartcane.guardian.data.models.RoutePoint> component4() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smartcane.guardian.data.models.RoutePoint> getCoordinates() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final com.smartcane.guardian.data.models.AlertSeverity component5() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final com.smartcane.guardian.data.models.AlertSeverity getSeverity() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDescription() {
        return null;
    }

    public final boolean component7() {
        return false;
    }

    public final boolean isActive() {
        return false;
    }
}
