package dev.togo.rider.offlinemap;
/** Stub تجميع فقط: PlaceStore الحقيقية غلاف smali يرث PlaceStoreSource. */
public class PlaceStore extends dev.togo.rider.source18419.PlaceStoreSource {
    public static final PlaceStore INSTANCE = new PlaceStore();
    private PlaceStore() { super(); }
    public static class Place extends dev.togo.rider.source18419.PlaceStorePlaceSource {
        public Place(double lat, double lng) { super(lat, lng); }
    }
}
