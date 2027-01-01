package dev.togo.rider.offlinemap.routing;
/** Stub تجميع فقط. */
public class RouteStep {
    private final double startMeters;
    public RouteStep(double startMeters, double distanceMeters,
            double durationSeconds, Maneuver maneuver) {
        this.startMeters = startMeters;
    }
    public double getStartMeters() { return startMeters; }
}
