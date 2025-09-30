package com.smartcane.guardian.data.models;

@kotlin.Metadata(k = 1, mv = {2, 0, 0}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\n\n\u0002\u0010\u000B\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000E\n\u0000\u0008\u0086\u0008\u0012\u0001\u0000\u0018\u0000B%\u0012\u0004\u0010\u0002(\u0001\u0012\u0004\u0010\u0004(\u0001\u0012\u0004\u0010\u0005(\u0002\u0012\u0004\u0010\u0007(\u0003\u0012\u0004\u0010\t(\u0003\u00A2\u0006\u0004\u0008\n\u0010\u000BJ\u0007\u0010\u000C8\u0001H\u00C6\u0003J\u0007\u0010\r8\u0001H\u00C6\u0003J\u0007\u0010\u000E8\u0002H\u00C6\u0003J\u0007\u0010\u000F8\u0003H\u00C6\u0003J\u0007\u0010\u00108\u0003H\u00C6\u0003J/\u0010\u00112\u0006\u0008\u0002\u0010\u0002(\u00012\u0006\u0008\u0002\u0010\u0004(\u00012\u0006\u0008\u0002\u0010\u0005(\u00022\u0006\u0008\u0002\u0010\u0007(\u00032\u0006\u0008\u0002\u0010\t(\u00038\u0004H\u00C6\u0001J\r\u0010\u00122\u0004\u0010\u0014(\u00068\u0005H\u00D6\u0003J\u0007\u0010\u00158\u0007H\u00D6\u0001J\u0007\u0010\u00178\u0008H\u00D6\u0001R\t\u0010\u0002H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0004H\u0001\u00A2\u0006\u0002\n\u0000R\t\u0010\u0005H\u0002\u00A2\u0006\u0002\n\u0000R\t\u0010\u0007H\u0003\u00A2\u0006\u0002\n\u0000R\t\u0010\tH\u0003\u00A2\u0006\u0002\n\u0000\u00F2\u0001&\n\u00020\u0001\n\u00020\u0003\n\u00020\u0006\n\u00020\u0008\n\u00020\u0000\n\u00020\u0013\n\u0004\u0018\u00010\u0001\n\u00020\u0016\n\u00020\u0018\u00A8\u0006\u0019"}, d2 = {"Lcom/smartcane/guardian/data/models/RoutePoint;", "", "latitude", "", "longitude", "timestamp", "Ljava/util/Date;", "speed", "", "accuracy", "<init>", "(DDLjava/util/Date;FF)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, xs= "", pn = "", xi = 48)
public final class RoutePoint {
    private final double latitude = 0.0;

    private final double longitude = 0.0;

    @org.jetbrains.annotations.NotNull()
    private final java.util.Date timestamp = null;

    private final float speed = 0.0F;

    private final float accuracy = 0.0F;

    @org.jetbrains.annotations.NotNull()
    public final com.smartcane.guardian.data.models.RoutePoint copy(double latitude, double longitude, @org.jetbrains.annotations.NotNull() java.util.Date timestamp, float speed, float accuracy) {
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

    public RoutePoint(double latitude, double longitude, @org.jetbrains.annotations.NotNull() java.util.Date timestamp, float speed, float accuracy) {
        super();
    }

    public final double component1() {
        return 0.0;
    }

    public final double getLatitude() {
        return 0.0;
    }

    public final double component2() {
        return 0.0;
    }

    public final double getLongitude() {
        return 0.0;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.util.Date component3() {
        return null;
    }

    @org.jetbrains.annotations.NotNull()
    public final java.util.Date getTimestamp() {
        return null;
    }

    public final float component4() {
        return 0.0F;
    }

    public final float getSpeed() {
        return 0.0F;
    }

    public final float component5() {
        return 0.0F;
    }

    public final float getAccuracy() {
        return 0.0F;
    }
}
