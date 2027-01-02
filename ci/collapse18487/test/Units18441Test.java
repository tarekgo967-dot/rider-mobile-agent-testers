/** اختبار وحدات 18441: كل data class ملاحة/خريطة منقولة. */
public class Units18441Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    public static void main(String[] args) throws Exception {
        byte[] sharedBytes = new byte[] {1, 2, 3};
        kotlin.Triple sharedTriple = new kotlin.Triple(null, null, null);
        // 18445: BrouterRoute بقى سورس حقيقي بفحوص كونستركتور،
        // فالفيكستشر لازم مسار صالح (نقطتين وخطوة) بدل الفاضي.
        dev.togo.rider.offlinemap.routing.BrouterRoute sharedRoute =
            new dev.togo.rider.offlinemap.routing.BrouterRoute(
                java.util.Arrays.asList(
                    new dev.togo.rider.offlinemap.routing.LatLng(30.0, 31.0),
                    new dev.togo.rider.offlinemap.routing.LatLng(30.01, 31.0)),
                new double[] {0.0, 1113.2}, new double[] {0.0, 40.0},
                java.util.Arrays.asList(
                    new dev.togo.rider.offlinemap.routing.RouteStep(0.0, 1113.2, 40.0,
                        new dev.togo.rider.offlinemap.routing.Maneuver(
                            dev.togo.rider.offlinemap.routing.ManeuverType.DEPART,
                            dev.togo.rider.offlinemap.routing.TurnSide.NONE, null, null))),
                1113.2, 40.0,
                dev.togo.rider.offlinemap.routing.StepSource.GEOMETRY);
        dev.togo.rider.offlinemap.routing.Maneuver sharedManeuver =
            new dev.togo.rider.offlinemap.routing.Maneuver(
                dev.togo.rider.offlinemap.routing.ManeuverType.TURN,
                dev.togo.rider.offlinemap.routing.TurnSide.LEFT, null, "r");
        dev.togo.rider.offlinemap.OrdersPage.Order sharedOrder =
            new dev.togo.rider.offlinemap.OrdersPage.Order("id","n","ref",
                "z","a","due","fee",false,"k",null,null,"zc","ls",
                "nb","bld","apt","det","010",null,"pay",null,false,
                null,"last");
        // TurnIcon$Shape
        dev.togo.rider.offlinemap.nav.TurnIcon.Shape a_TurnShapeSource = new dev.togo.rider.offlinemap.nav.TurnIcon.Shape(dev.togo.rider.offlinemap.nav.TurnIcon.Kind.ARROW, java.util.Collections.emptyList(), java.util.Collections.emptyList(), java.util.Collections.emptyList(), sharedTriple, java.util.Collections.emptyList());
        dev.togo.rider.offlinemap.nav.TurnIcon.Shape b_TurnShapeSource = new dev.togo.rider.offlinemap.nav.TurnIcon.Shape(dev.togo.rider.offlinemap.nav.TurnIcon.Kind.ARROW, java.util.Collections.emptyList(), java.util.Collections.emptyList(), java.util.Collections.emptyList(), sharedTriple, java.util.Collections.emptyList());
        ok(a_TurnShapeSource.equals(b_TurnShapeSource) && a_TurnShapeSource.hashCode() == b_TurnShapeSource.hashCode(), "TurnIcon$Shape eq/hash");
        ok(a_TurnShapeSource.copy(dev.togo.rider.offlinemap.nav.TurnIcon.Kind.ARROW, java.util.Collections.emptyList(), java.util.Collections.emptyList(), java.util.Collections.emptyList(), sharedTriple, java.util.Collections.emptyList()).equals(a_TurnShapeSource), "TurnIcon$Shape copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.nav.TurnIcon.Shape.copy$default(a_TurnShapeSource, null, null, null, null, null, null, 63, null).equals(a_TurnShapeSource), "TurnIcon$Shape copy$default");
        ok(a_TurnShapeSource.toString().startsWith("Shape(kind="), "TurnIcon$Shape toString");
        boolean threw_TurnShapeSource = false;
        try { new dev.togo.rider.offlinemap.nav.TurnIcon.Shape(null, java.util.Collections.emptyList(), java.util.Collections.emptyList(), java.util.Collections.emptyList(), sharedTriple, java.util.Collections.emptyList()); }
        catch (NullPointerException e) { threw_TurnShapeSource = "kind".equals(e.getMessage()); }
        ok(threw_TurnShapeSource, "TurnIcon$Shape check kind");
        // NavDestination
        dev.togo.rider.offlinemap.nav.NavDestination a_NavDestinationSource = new dev.togo.rider.offlinemap.nav.NavDestination(1.5, 1.5, java.util.Collections.emptyList(), "x-source", "x-sid", "x-name");
        dev.togo.rider.offlinemap.nav.NavDestination b_NavDestinationSource = new dev.togo.rider.offlinemap.nav.NavDestination(1.5, 1.5, java.util.Collections.emptyList(), "x-source", "x-sid", "x-name");
        ok(a_NavDestinationSource.equals(b_NavDestinationSource) && a_NavDestinationSource.hashCode() == b_NavDestinationSource.hashCode(), "NavDestination eq/hash");
        ok(a_NavDestinationSource.copy(1.5, 1.5, java.util.Collections.emptyList(), "x-source", "x-sid", "x-name").equals(a_NavDestinationSource), "NavDestination copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.nav.NavDestination.copy$default(a_NavDestinationSource, 0.0, 0.0, null, null, null, null, 63, null).equals(a_NavDestinationSource), "NavDestination copy$default");
        ok(a_NavDestinationSource.toString().startsWith("NavDestination(lat="), "NavDestination toString");
        boolean threw_NavDestinationSource = false;
        try { new dev.togo.rider.offlinemap.nav.NavDestination(1.5, 1.5, null, "x-source", "x-sid", "x-name"); }
        catch (NullPointerException e) { threw_NavDestinationSource = "stations".equals(e.getMessage()); }
        ok(threw_NavDestinationSource, "NavDestination check stations");
        // RouteBuilder$RawHint
        dev.togo.rider.offlinemap.routing.RouteBuilder.RawHint a_RawHintSource = new dev.togo.rider.offlinemap.routing.RouteBuilder.RawHint(1.5, "x-command", 7, 7, Double.valueOf(4.5), "x-roadName");
        dev.togo.rider.offlinemap.routing.RouteBuilder.RawHint b_RawHintSource = new dev.togo.rider.offlinemap.routing.RouteBuilder.RawHint(1.5, "x-command", 7, 7, Double.valueOf(4.5), "x-roadName");
        ok(a_RawHintSource.equals(b_RawHintSource) && a_RawHintSource.hashCode() == b_RawHintSource.hashCode(), "RouteBuilder$RawHint eq/hash");
        ok(a_RawHintSource.copy(1.5, "x-command", 7, 7, Double.valueOf(4.5), "x-roadName").equals(a_RawHintSource), "RouteBuilder$RawHint copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.RouteBuilder.RawHint.copy$default(a_RawHintSource, 0.0, null, 0, 0, null, null, 63, null).equals(a_RawHintSource), "RouteBuilder$RawHint copy$default");
        ok(a_RawHintSource.toString().startsWith("RawHint(seconds="), "RouteBuilder$RawHint toString");
        // MapPayload$Manifest
        dev.togo.rider.offlinemap.MapPayload.Manifest a_MapManifestSource = new dev.togo.rider.offlinemap.MapPayload.Manifest("x-version", 9L, "x-sha256", "x-partsBase", java.util.Collections.emptyList());
        dev.togo.rider.offlinemap.MapPayload.Manifest b_MapManifestSource = new dev.togo.rider.offlinemap.MapPayload.Manifest("x-version", 9L, "x-sha256", "x-partsBase", java.util.Collections.emptyList());
        ok(a_MapManifestSource.equals(b_MapManifestSource) && a_MapManifestSource.hashCode() == b_MapManifestSource.hashCode(), "MapPayload$Manifest eq/hash");
        ok(a_MapManifestSource.copy("x-version", 9L, "x-sha256", "x-partsBase", java.util.Collections.emptyList()).equals(a_MapManifestSource), "MapPayload$Manifest copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.MapPayload.Manifest.copy$default(a_MapManifestSource, null, 0L, null, null, null, 31, null).equals(a_MapManifestSource), "MapPayload$Manifest copy$default");
        ok(a_MapManifestSource.toString().startsWith("Manifest(version="), "MapPayload$Manifest toString");
        boolean threw_MapManifestSource = false;
        try { new dev.togo.rider.offlinemap.MapPayload.Manifest(null, 9L, "x-sha256", "x-partsBase", java.util.Collections.emptyList()); }
        catch (NullPointerException e) { threw_MapManifestSource = "version".equals(e.getMessage()); }
        ok(threw_MapManifestSource, "MapPayload$Manifest check version");
        // LocationSource$Fix
        dev.togo.rider.offlinemap.LocationSource.Fix a_LocationFixSource = new dev.togo.rider.offlinemap.LocationSource.Fix(1.5, 1.5, 2.5f, 2.5f, Float.valueOf(5.5f), 9L);
        dev.togo.rider.offlinemap.LocationSource.Fix b_LocationFixSource = new dev.togo.rider.offlinemap.LocationSource.Fix(1.5, 1.5, 2.5f, 2.5f, Float.valueOf(5.5f), 9L);
        ok(a_LocationFixSource.equals(b_LocationFixSource) && a_LocationFixSource.hashCode() == b_LocationFixSource.hashCode(), "LocationSource$Fix eq/hash");
        ok(a_LocationFixSource.copy(1.5, 1.5, 2.5f, 2.5f, Float.valueOf(5.5f), 9L).equals(a_LocationFixSource), "LocationSource$Fix copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.LocationSource.Fix.copy$default(a_LocationFixSource, 0.0, 0.0, 0f, 0f, null, 0L, 63, null).equals(a_LocationFixSource), "LocationSource$Fix copy$default");
        ok(a_LocationFixSource.toString().startsWith("Fix(lat="), "LocationSource$Fix toString");
        // MenuHeader
        dev.togo.rider.offlinemap.MenuHeader a_MenuHeaderSource = new dev.togo.rider.offlinemap.MenuHeader("x-name", "x-phone", Integer.valueOf(3), Integer.valueOf(3), dev.togo.rider.offlinemap.CompletedGlyph.CUP);
        dev.togo.rider.offlinemap.MenuHeader b_MenuHeaderSource = new dev.togo.rider.offlinemap.MenuHeader("x-name", "x-phone", Integer.valueOf(3), Integer.valueOf(3), dev.togo.rider.offlinemap.CompletedGlyph.CUP);
        ok(a_MenuHeaderSource.equals(b_MenuHeaderSource) && a_MenuHeaderSource.hashCode() == b_MenuHeaderSource.hashCode(), "MenuHeader eq/hash");
        ok(a_MenuHeaderSource.copy("x-name", "x-phone", Integer.valueOf(3), Integer.valueOf(3), dev.togo.rider.offlinemap.CompletedGlyph.CUP).equals(a_MenuHeaderSource), "MenuHeader copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.MenuHeader.copy$default(a_MenuHeaderSource, null, null, null, null, null, 31, null).equals(a_MenuHeaderSource), "MenuHeader copy$default");
        ok(a_MenuHeaderSource.toString().startsWith("MenuHeader(name="), "MenuHeader toString");
        boolean threw_MenuHeaderSource = false;
        try { new dev.togo.rider.offlinemap.MenuHeader(null, "x-phone", Integer.valueOf(3), Integer.valueOf(3), dev.togo.rider.offlinemap.CompletedGlyph.CUP); }
        catch (NullPointerException e) { threw_MenuHeaderSource = "name".equals(e.getMessage()); }
        ok(threw_MenuHeaderSource, "MenuHeader check name");
        // RouteProjector$Fix
        dev.togo.rider.offlinemap.routing.RouteProjector.Fix a_RouteProjectorFixSource = new dev.togo.rider.offlinemap.routing.RouteProjector.Fix(7, 1.5, 1.5, 1.5, 1.5);
        dev.togo.rider.offlinemap.routing.RouteProjector.Fix b_RouteProjectorFixSource = new dev.togo.rider.offlinemap.routing.RouteProjector.Fix(7, 1.5, 1.5, 1.5, 1.5);
        ok(a_RouteProjectorFixSource.equals(b_RouteProjectorFixSource) && a_RouteProjectorFixSource.hashCode() == b_RouteProjectorFixSource.hashCode(), "RouteProjector$Fix eq/hash");
        ok(a_RouteProjectorFixSource.copy(7, 1.5, 1.5, 1.5, 1.5).equals(a_RouteProjectorFixSource), "RouteProjector$Fix copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.RouteProjector.Fix.copy$default(a_RouteProjectorFixSource, 0, 0.0, 0.0, 0.0, 0.0, 31, null).equals(a_RouteProjectorFixSource), "RouteProjector$Fix copy$default");
        ok(a_RouteProjectorFixSource.toString().startsWith("Fix(segmentIndex="), "RouteProjector$Fix toString");
        // PromptPolicy$Prompt
        dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt a_PromptPolicyPromptSource = new dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt("x-route", "x-step", 7, 1.5, 9L);
        dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt b_PromptPolicyPromptSource = new dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt("x-route", "x-step", 7, 1.5, 9L);
        ok(a_PromptPolicyPromptSource.equals(b_PromptPolicyPromptSource) && a_PromptPolicyPromptSource.hashCode() == b_PromptPolicyPromptSource.hashCode(), "PromptPolicy$Prompt eq/hash");
        ok(a_PromptPolicyPromptSource.copy("x-route", "x-step", 7, 1.5, 9L).equals(a_PromptPolicyPromptSource), "PromptPolicy$Prompt copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt.copy$default(a_PromptPolicyPromptSource, null, null, 0, 0.0, 0L, 31, null).equals(a_PromptPolicyPromptSource), "PromptPolicy$Prompt copy$default");
        ok(a_PromptPolicyPromptSource.toString().startsWith("Prompt(route="), "PromptPolicy$Prompt toString");
        boolean threw_PromptPolicyPromptSource = false;
        try { new dev.togo.rider.offlinemap.nav.voice.PromptPolicy.Prompt(null, "x-step", 7, 1.5, 9L); }
        catch (NullPointerException e) { threw_PromptPolicyPromptSource = "route".equals(e.getMessage()); }
        ok(threw_PromptPolicyPromptSource, "PromptPolicy$Prompt check route");
        // WalletPage$Entry
        dev.togo.rider.offlinemap.WalletPage.Entry a_WalletEntrySource = new dev.togo.rider.offlinemap.WalletPage.Entry("x-kind", true, "x-day", 9L, 9L);
        dev.togo.rider.offlinemap.WalletPage.Entry b_WalletEntrySource = new dev.togo.rider.offlinemap.WalletPage.Entry("x-kind", true, "x-day", 9L, 9L);
        ok(a_WalletEntrySource.equals(b_WalletEntrySource) && a_WalletEntrySource.hashCode() == b_WalletEntrySource.hashCode(), "WalletPage$Entry eq/hash");
        ok(a_WalletEntrySource.copy("x-kind", true, "x-day", 9L, 9L).equals(a_WalletEntrySource), "WalletPage$Entry copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.WalletPage.Entry.copy$default(a_WalletEntrySource, null, false, null, 0L, 0L, 31, null).equals(a_WalletEntrySource), "WalletPage$Entry copy$default");
        ok(a_WalletEntrySource.toString().startsWith("Entry(kind="), "WalletPage$Entry toString");
        boolean threw_WalletEntrySource = false;
        try { new dev.togo.rider.offlinemap.WalletPage.Entry(null, true, "x-day", 9L, 9L); }
        catch (NullPointerException e) { threw_WalletEntrySource = "kind".equals(e.getMessage()); }
        ok(threw_WalletEntrySource, "WalletPage$Entry check kind");
        // ApproachPolicy$Offer
        dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer a_ApproachOfferSource = new dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer("x-leg", 7, 7, 9L, 9L);
        dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer b_ApproachOfferSource = new dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer("x-leg", 7, 7, 9L, 9L);
        ok(a_ApproachOfferSource.equals(b_ApproachOfferSource) && a_ApproachOfferSource.hashCode() == b_ApproachOfferSource.hashCode(), "ApproachPolicy$Offer eq/hash");
        ok(a_ApproachOfferSource.copy("x-leg", 7, 7, 9L, 9L).equals(a_ApproachOfferSource), "ApproachPolicy$Offer copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer.copy$default(a_ApproachOfferSource, null, 0, 0, 0L, 0L, 31, null).equals(a_ApproachOfferSource), "ApproachPolicy$Offer copy$default");
        ok(a_ApproachOfferSource.toString().startsWith("Offer(leg="), "ApproachPolicy$Offer toString");
        boolean threw_ApproachOfferSource = false;
        try { new dev.togo.rider.offlinemap.nav.voice.ApproachPolicy.Offer(null, 7, 7, 9L, 9L); }
        catch (NullPointerException e) { threw_ApproachOfferSource = "leg".equals(e.getMessage()); }
        ok(threw_ApproachOfferSource, "ApproachPolicy$Offer check leg");
        // RouteLegs$Plan
        dev.togo.rider.offlinemap.RouteLegs.Plan a_RouteLegsPlanSource = new dev.togo.rider.offlinemap.RouteLegs.Plan(java.util.Collections.emptyList(), java.util.Collections.emptyList(), java.util.Collections.emptyList());
        dev.togo.rider.offlinemap.RouteLegs.Plan b_RouteLegsPlanSource = new dev.togo.rider.offlinemap.RouteLegs.Plan(java.util.Collections.emptyList(), java.util.Collections.emptyList(), java.util.Collections.emptyList());
        ok(a_RouteLegsPlanSource.equals(b_RouteLegsPlanSource) && a_RouteLegsPlanSource.hashCode() == b_RouteLegsPlanSource.hashCode(), "RouteLegs$Plan eq/hash");
        ok(a_RouteLegsPlanSource.copy(java.util.Collections.emptyList(), java.util.Collections.emptyList(), java.util.Collections.emptyList()).equals(a_RouteLegsPlanSource), "RouteLegs$Plan copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.RouteLegs.Plan.copy$default(a_RouteLegsPlanSource, null, null, null, 7, null).equals(a_RouteLegsPlanSource), "RouteLegs$Plan copy$default");
        ok(a_RouteLegsPlanSource.toString().startsWith("Plan(distances="), "RouteLegs$Plan toString");
        boolean threw_RouteLegsPlanSource = false;
        try { new dev.togo.rider.offlinemap.RouteLegs.Plan(null, java.util.Collections.emptyList(), java.util.Collections.emptyList()); }
        catch (NullPointerException e) { threw_RouteLegsPlanSource = "distances".equals(e.getMessage()); }
        ok(threw_RouteLegsPlanSource, "RouteLegs$Plan check distances");
        // StopPins$Stop
        dev.togo.rider.offlinemap.nav.StopPins.Stop a_StopPinSource = new dev.togo.rider.offlinemap.nav.StopPins.Stop("x-id", 1.5, 1.5, "x-zoneHex");
        dev.togo.rider.offlinemap.nav.StopPins.Stop b_StopPinSource = new dev.togo.rider.offlinemap.nav.StopPins.Stop("x-id", 1.5, 1.5, "x-zoneHex");
        ok(a_StopPinSource.equals(b_StopPinSource) && a_StopPinSource.hashCode() == b_StopPinSource.hashCode(), "StopPins$Stop eq/hash");
        ok(a_StopPinSource.copy("x-id", 1.5, 1.5, "x-zoneHex").equals(a_StopPinSource), "StopPins$Stop copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.nav.StopPins.Stop.copy$default(a_StopPinSource, null, 0.0, 0.0, null, 15, null).equals(a_StopPinSource), "StopPins$Stop copy$default");
        ok(a_StopPinSource.toString().startsWith("Stop(id="), "StopPins$Stop toString");
        boolean threw_StopPinSource = false;
        try { new dev.togo.rider.offlinemap.nav.StopPins.Stop(null, 1.5, 1.5, "x-zoneHex"); }
        catch (NullPointerException e) { threw_StopPinSource = "id".equals(e.getMessage()); }
        ok(threw_StopPinSource, "StopPins$Stop check id");
        // RouteStepView
        dev.togo.rider.offlinemap.nav.RouteStepView a_RouteStepViewSource = new dev.togo.rider.offlinemap.nav.RouteStepView(dev.togo.rider.offlinemap.routing.ManeuverType.TURN, dev.togo.rider.offlinemap.routing.TurnSide.LEFT, Integer.valueOf(3), "x-roadName");
        dev.togo.rider.offlinemap.nav.RouteStepView b_RouteStepViewSource = new dev.togo.rider.offlinemap.nav.RouteStepView(dev.togo.rider.offlinemap.routing.ManeuverType.TURN, dev.togo.rider.offlinemap.routing.TurnSide.LEFT, Integer.valueOf(3), "x-roadName");
        ok(a_RouteStepViewSource.equals(b_RouteStepViewSource) && a_RouteStepViewSource.hashCode() == b_RouteStepViewSource.hashCode(), "RouteStepView eq/hash");
        ok(a_RouteStepViewSource.copy(dev.togo.rider.offlinemap.routing.ManeuverType.TURN, dev.togo.rider.offlinemap.routing.TurnSide.LEFT, Integer.valueOf(3), "x-roadName").equals(a_RouteStepViewSource), "RouteStepView copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.nav.RouteStepView.copy$default(a_RouteStepViewSource, null, null, null, null, 15, null).equals(a_RouteStepViewSource), "RouteStepView copy$default");
        ok(a_RouteStepViewSource.toString().startsWith("RouteStepView(type="), "RouteStepView toString");
        boolean threw_RouteStepViewSource = false;
        try { new dev.togo.rider.offlinemap.nav.RouteStepView(null, dev.togo.rider.offlinemap.routing.TurnSide.LEFT, Integer.valueOf(3), "x-roadName"); }
        catch (NullPointerException e) { threw_RouteStepViewSource = "type".equals(e.getMessage()); }
        ok(threw_RouteStepViewSource, "RouteStepView check type");
        // Maneuver
        dev.togo.rider.offlinemap.routing.Maneuver a_ManeuverSource = new dev.togo.rider.offlinemap.routing.Maneuver(dev.togo.rider.offlinemap.routing.ManeuverType.TURN, dev.togo.rider.offlinemap.routing.TurnSide.LEFT, Integer.valueOf(3), "x-roadName");
        dev.togo.rider.offlinemap.routing.Maneuver b_ManeuverSource = new dev.togo.rider.offlinemap.routing.Maneuver(dev.togo.rider.offlinemap.routing.ManeuverType.TURN, dev.togo.rider.offlinemap.routing.TurnSide.LEFT, Integer.valueOf(3), "x-roadName");
        ok(a_ManeuverSource.equals(b_ManeuverSource) && a_ManeuverSource.hashCode() == b_ManeuverSource.hashCode(), "Maneuver eq/hash");
        ok(a_ManeuverSource.copy(dev.togo.rider.offlinemap.routing.ManeuverType.TURN, dev.togo.rider.offlinemap.routing.TurnSide.LEFT, Integer.valueOf(3), "x-roadName").equals(a_ManeuverSource), "Maneuver copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.Maneuver.copy$default(a_ManeuverSource, null, null, null, null, 15, null).equals(a_ManeuverSource), "Maneuver copy$default");
        ok(a_ManeuverSource.toString().startsWith("Maneuver(type="), "Maneuver toString");
        boolean threw_ManeuverSource = false;
        try { new dev.togo.rider.offlinemap.routing.Maneuver(null, dev.togo.rider.offlinemap.routing.TurnSide.LEFT, Integer.valueOf(3), "x-roadName"); }
        catch (NullPointerException e) { threw_ManeuverSource = "type".equals(e.getMessage()); }
        ok(threw_ManeuverSource, "Maneuver check type");
        // RouteStep
        dev.togo.rider.offlinemap.routing.RouteStep a_RouteStepSource = new dev.togo.rider.offlinemap.routing.RouteStep(1.5, 1.5, 1.5, sharedManeuver);
        dev.togo.rider.offlinemap.routing.RouteStep b_RouteStepSource = new dev.togo.rider.offlinemap.routing.RouteStep(1.5, 1.5, 1.5, sharedManeuver);
        ok(a_RouteStepSource.equals(b_RouteStepSource) && a_RouteStepSource.hashCode() == b_RouteStepSource.hashCode(), "RouteStep eq/hash");
        ok(a_RouteStepSource.copy(1.5, 1.5, 1.5, sharedManeuver).equals(a_RouteStepSource), "RouteStep copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.RouteStep.copy$default(a_RouteStepSource, 0.0, 0.0, 0.0, null, 15, null).equals(a_RouteStepSource), "RouteStep copy$default");
        ok(a_RouteStepSource.toString().startsWith("RouteStep(startMeters="), "RouteStep toString");
        boolean threw_RouteStepSource = false;
        try { new dev.togo.rider.offlinemap.routing.RouteStep(1.5, 1.5, 1.5, null); }
        catch (NullPointerException e) { threw_RouteStepSource = "maneuver".equals(e.getMessage()); }
        ok(threw_RouteStepSource, "RouteStep check maneuver");
        // RouteBuilder$RawPoint
        dev.togo.rider.offlinemap.routing.RouteBuilder.RawPoint a_RawPointSource = new dev.togo.rider.offlinemap.routing.RouteBuilder.RawPoint(1.5, 1.5, 1.5, 1.5);
        dev.togo.rider.offlinemap.routing.RouteBuilder.RawPoint b_RawPointSource = new dev.togo.rider.offlinemap.routing.RouteBuilder.RawPoint(1.5, 1.5, 1.5, 1.5);
        ok(a_RawPointSource.equals(b_RawPointSource) && a_RawPointSource.hashCode() == b_RawPointSource.hashCode(), "RouteBuilder$RawPoint eq/hash");
        ok(a_RawPointSource.copy(1.5, 1.5, 1.5, 1.5).equals(a_RawPointSource), "RouteBuilder$RawPoint copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.RouteBuilder.RawPoint.copy$default(a_RawPointSource, 0.0, 0.0, 0.0, 0.0, 15, null).equals(a_RawPointSource), "RouteBuilder$RawPoint copy$default");
        ok(a_RawPointSource.toString().startsWith("RawPoint(lat="), "RouteBuilder$RawPoint toString");
        // NavStation
        dev.togo.rider.offlinemap.nav.NavStation a_NavStationSource = new dev.togo.rider.offlinemap.nav.NavStation(1.5, 1.5, 7, true);
        dev.togo.rider.offlinemap.nav.NavStation b_NavStationSource = new dev.togo.rider.offlinemap.nav.NavStation(1.5, 1.5, 7, true);
        ok(a_NavStationSource.equals(b_NavStationSource) && a_NavStationSource.hashCode() == b_NavStationSource.hashCode(), "NavStation eq/hash");
        ok(a_NavStationSource.copy(1.5, 1.5, 7, true).equals(a_NavStationSource), "NavStation copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.nav.NavStation.copy$default(a_NavStationSource, 0.0, 0.0, 0, false, 15, null).equals(a_NavStationSource), "NavStation copy$default");
        ok(a_NavStationSource.toString().startsWith("NavStation(lat="), "NavStation toString");
        // RouteOrder$Result
        dev.togo.rider.offlinemap.RouteOrder.Result a_RouteOrderResultSource = new dev.togo.rider.offlinemap.RouteOrder.Result(java.util.Collections.emptyList(), "x-basis", 7);
        dev.togo.rider.offlinemap.RouteOrder.Result b_RouteOrderResultSource = new dev.togo.rider.offlinemap.RouteOrder.Result(java.util.Collections.emptyList(), "x-basis", 7);
        ok(a_RouteOrderResultSource.equals(b_RouteOrderResultSource) && a_RouteOrderResultSource.hashCode() == b_RouteOrderResultSource.hashCode(), "RouteOrder$Result eq/hash");
        ok(a_RouteOrderResultSource.copy(java.util.Collections.emptyList(), "x-basis", 7).equals(a_RouteOrderResultSource), "RouteOrder$Result copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.RouteOrder.Result.copy$default(a_RouteOrderResultSource, null, null, 0, 7, null).equals(a_RouteOrderResultSource), "RouteOrder$Result copy$default");
        ok(a_RouteOrderResultSource.toString().startsWith("Result(ids="), "RouteOrder$Result toString");
        boolean threw_RouteOrderResultSource = false;
        try { new dev.togo.rider.offlinemap.RouteOrder.Result(null, "x-basis", 7); }
        catch (NullPointerException e) { threw_RouteOrderResultSource = "ids".equals(e.getMessage()); }
        ok(threw_RouteOrderResultSource, "RouteOrder$Result check ids");
        // NavCamera$Padding
        dev.togo.rider.offlinemap.nav.NavCamera.Padding a_NavCameraPaddingSource = new dev.togo.rider.offlinemap.nav.NavCamera.Padding(7, 7, 7, 7);
        dev.togo.rider.offlinemap.nav.NavCamera.Padding b_NavCameraPaddingSource = new dev.togo.rider.offlinemap.nav.NavCamera.Padding(7, 7, 7, 7);
        ok(a_NavCameraPaddingSource.equals(b_NavCameraPaddingSource) && a_NavCameraPaddingSource.hashCode() == b_NavCameraPaddingSource.hashCode(), "NavCamera$Padding eq/hash");
        ok(a_NavCameraPaddingSource.copy(7, 7, 7, 7).equals(a_NavCameraPaddingSource), "NavCamera$Padding copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.nav.NavCamera.Padding.copy$default(a_NavCameraPaddingSource, 0, 0, 0, 0, 15, null).equals(a_NavCameraPaddingSource), "NavCamera$Padding copy$default");
        ok(a_NavCameraPaddingSource.toString().startsWith("Padding(top="), "NavCamera$Padding toString");
        // Movements$Entry
        dev.togo.rider.offlinemap.Movements.Entry a_MovementsEntrySource = new dev.togo.rider.offlinemap.Movements.Entry("x-dateKey", sharedOrder, 9L);
        dev.togo.rider.offlinemap.Movements.Entry b_MovementsEntrySource = new dev.togo.rider.offlinemap.Movements.Entry("x-dateKey", sharedOrder, 9L);
        ok(a_MovementsEntrySource.equals(b_MovementsEntrySource) && a_MovementsEntrySource.hashCode() == b_MovementsEntrySource.hashCode(), "Movements$Entry eq/hash");
        ok(a_MovementsEntrySource.copy("x-dateKey", sharedOrder, 9L).equals(a_MovementsEntrySource), "Movements$Entry copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.Movements.Entry.copy$default(a_MovementsEntrySource, null, null, 0L, 7, null).equals(a_MovementsEntrySource), "Movements$Entry copy$default");
        ok(a_MovementsEntrySource.toString().startsWith("Entry(dateKey="), "Movements$Entry toString");
        boolean threw_MovementsEntrySource = false;
        try { new dev.togo.rider.offlinemap.Movements.Entry(null, sharedOrder, 9L); }
        catch (NullPointerException e) { threw_MovementsEntrySource = "dateKey".equals(e.getMessage()); }
        ok(threw_MovementsEntrySource, "Movements$Entry check dateKey");
        // RouteOrder$Stop
        dev.togo.rider.offlinemap.RouteOrder.Stop a_RouteOrderStopSource = new dev.togo.rider.offlinemap.RouteOrder.Stop("x-id", Double.valueOf(4.5), Double.valueOf(4.5));
        dev.togo.rider.offlinemap.RouteOrder.Stop b_RouteOrderStopSource = new dev.togo.rider.offlinemap.RouteOrder.Stop("x-id", Double.valueOf(4.5), Double.valueOf(4.5));
        ok(a_RouteOrderStopSource.equals(b_RouteOrderStopSource) && a_RouteOrderStopSource.hashCode() == b_RouteOrderStopSource.hashCode(), "RouteOrder$Stop eq/hash");
        ok(a_RouteOrderStopSource.copy("x-id", Double.valueOf(4.5), Double.valueOf(4.5)).equals(a_RouteOrderStopSource), "RouteOrder$Stop copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.RouteOrder.Stop.copy$default(a_RouteOrderStopSource, null, null, null, 7, null).equals(a_RouteOrderStopSource), "RouteOrder$Stop copy$default");
        ok(a_RouteOrderStopSource.toString().startsWith("Stop(id="), "RouteOrder$Stop toString");
        boolean threw_RouteOrderStopSource = false;
        try { new dev.togo.rider.offlinemap.RouteOrder.Stop(null, Double.valueOf(4.5), Double.valueOf(4.5)); }
        catch (NullPointerException e) { threw_RouteOrderStopSource = "id".equals(e.getMessage()); }
        ok(threw_RouteOrderStopSource, "RouteOrder$Stop check id");
        // BrouterAssets$Plan
        dev.togo.rider.offlinemap.routing.BrouterAssets.Plan a_BrouterAssetsPlanSource = new dev.togo.rider.offlinemap.routing.BrouterAssets.Plan(java.util.Collections.emptyList(), "x-marker");
        dev.togo.rider.offlinemap.routing.BrouterAssets.Plan b_BrouterAssetsPlanSource = new dev.togo.rider.offlinemap.routing.BrouterAssets.Plan(java.util.Collections.emptyList(), "x-marker");
        ok(a_BrouterAssetsPlanSource.equals(b_BrouterAssetsPlanSource) && a_BrouterAssetsPlanSource.hashCode() == b_BrouterAssetsPlanSource.hashCode(), "BrouterAssets$Plan eq/hash");
        ok(a_BrouterAssetsPlanSource.copy(java.util.Collections.emptyList(), "x-marker").equals(a_BrouterAssetsPlanSource), "BrouterAssets$Plan copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.BrouterAssets.Plan.copy$default(a_BrouterAssetsPlanSource, null, null, 3, null).equals(a_BrouterAssetsPlanSource), "BrouterAssets$Plan copy$default");
        ok(a_BrouterAssetsPlanSource.toString().startsWith("Plan(files="), "BrouterAssets$Plan toString");
        boolean threw_BrouterAssetsPlanSource = false;
        try { new dev.togo.rider.offlinemap.routing.BrouterAssets.Plan(null, "x-marker"); }
        catch (NullPointerException e) { threw_BrouterAssetsPlanSource = "files".equals(e.getMessage()); }
        ok(threw_BrouterAssetsPlanSource, "BrouterAssets$Plan check files");
        // OsrmEngine$Outcome$Ok
        dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok a_OsrmOkSource = new dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok(sharedRoute, java.util.Collections.emptyList());
        dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok b_OsrmOkSource = new dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok(sharedRoute, java.util.Collections.emptyList());
        ok(a_OsrmOkSource.equals(b_OsrmOkSource) && a_OsrmOkSource.hashCode() == b_OsrmOkSource.hashCode(), "OsrmEngine$Outcome$Ok eq/hash");
        ok(a_OsrmOkSource.copy(sharedRoute, java.util.Collections.emptyList()).equals(a_OsrmOkSource), "OsrmEngine$Outcome$Ok copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok.copy$default(a_OsrmOkSource, null, null, 3, null).equals(a_OsrmOkSource), "OsrmEngine$Outcome$Ok copy$default");
        ok(a_OsrmOkSource.toString().startsWith("Ok(primary="), "OsrmEngine$Outcome$Ok toString");
        boolean threw_OsrmOkSource = false;
        try { new dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Ok(null, java.util.Collections.emptyList()); }
        catch (NullPointerException e) { threw_OsrmOkSource = "primary".equals(e.getMessage()); }
        ok(threw_OsrmOkSource, "OsrmEngine$Outcome$Ok check primary");
        // ProgressPhrase$Phrase
        dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase a_ProgressPhraseSource = new dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase(java.util.Collections.emptyList(), 1.5);
        dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase b_ProgressPhraseSource = new dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase(java.util.Collections.emptyList(), 1.5);
        ok(a_ProgressPhraseSource.equals(b_ProgressPhraseSource) && a_ProgressPhraseSource.hashCode() == b_ProgressPhraseSource.hashCode(), "ProgressPhrase$Phrase eq/hash");
        ok(a_ProgressPhraseSource.copy(java.util.Collections.emptyList(), 1.5).equals(a_ProgressPhraseSource), "ProgressPhrase$Phrase copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase.copy$default(a_ProgressPhraseSource, null, 0.0, 3, null).equals(a_ProgressPhraseSource), "ProgressPhrase$Phrase copy$default");
        ok(a_ProgressPhraseSource.toString().startsWith("Phrase(keys="), "ProgressPhrase$Phrase toString");
        boolean threw_ProgressPhraseSource = false;
        try { new dev.togo.rider.offlinemap.nav.voice.ProgressPhrase.Phrase(null, 1.5); }
        catch (NullPointerException e) { threw_ProgressPhraseSource = "keys".equals(e.getMessage()); }
        ok(threw_ProgressPhraseSource, "ProgressPhrase$Phrase check keys");
        // LocalTileArchive$Tile
        dev.togo.rider.offlinemap.LocalTileArchive.Tile a_LocalTileSource = new dev.togo.rider.offlinemap.LocalTileArchive.Tile(9L, sharedBytes);
        dev.togo.rider.offlinemap.LocalTileArchive.Tile b_LocalTileSource = new dev.togo.rider.offlinemap.LocalTileArchive.Tile(9L, sharedBytes);
        ok(a_LocalTileSource.equals(b_LocalTileSource) && a_LocalTileSource.hashCode() == b_LocalTileSource.hashCode(), "LocalTileArchive$Tile eq/hash");
        ok(a_LocalTileSource.copy(9L, sharedBytes).equals(a_LocalTileSource), "LocalTileArchive$Tile copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.LocalTileArchive.Tile.copy$default(a_LocalTileSource, 0L, null, 3, null).equals(a_LocalTileSource), "LocalTileArchive$Tile copy$default");
        ok(a_LocalTileSource.toString().startsWith("Tile(offset="), "LocalTileArchive$Tile toString");
        boolean threw_LocalTileSource = false;
        try { new dev.togo.rider.offlinemap.LocalTileArchive.Tile(9L, null); }
        catch (NullPointerException e) { threw_LocalTileSource = "data".equals(e.getMessage()); }
        ok(threw_LocalTileSource, "LocalTileArchive$Tile check data");
        // LatLng
        dev.togo.rider.offlinemap.routing.LatLng a_LatLngSource = new dev.togo.rider.offlinemap.routing.LatLng(1.5, 1.5);
        dev.togo.rider.offlinemap.routing.LatLng b_LatLngSource = new dev.togo.rider.offlinemap.routing.LatLng(1.5, 1.5);
        ok(a_LatLngSource.equals(b_LatLngSource) && a_LatLngSource.hashCode() == b_LatLngSource.hashCode(), "LatLng eq/hash");
        ok(a_LatLngSource.copy(1.5, 1.5).equals(a_LatLngSource), "LatLng copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.LatLng.copy$default(a_LatLngSource, 0.0, 0.0, 3, null).equals(a_LatLngSource), "LatLng copy$default");
        ok(a_LatLngSource.toString().startsWith("LatLng(lat="), "LatLng toString");
        // BrouterEngine$Result$Ok
        dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok a_BrouterOkSource = new dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok(sharedRoute);
        dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok b_BrouterOkSource = new dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok(sharedRoute);
        ok(a_BrouterOkSource.equals(b_BrouterOkSource) && a_BrouterOkSource.hashCode() == b_BrouterOkSource.hashCode(), "BrouterEngine$Result$Ok eq/hash");
        ok(a_BrouterOkSource.copy(sharedRoute).equals(a_BrouterOkSource), "BrouterEngine$Result$Ok copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok.copy$default(a_BrouterOkSource, null, 1, null).equals(a_BrouterOkSource), "BrouterEngine$Result$Ok copy$default");
        ok(a_BrouterOkSource.toString().startsWith("Ok(route="), "BrouterEngine$Result$Ok toString");
        boolean threw_BrouterOkSource = false;
        try { new dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Ok(null); }
        catch (NullPointerException e) { threw_BrouterOkSource = "route".equals(e.getMessage()); }
        ok(threw_BrouterOkSource, "BrouterEngine$Result$Ok check route");
        // BrouterEngine$Result$Failed
        dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed a_BrouterFailedSource = new dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed("x-reason");
        dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed b_BrouterFailedSource = new dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed("x-reason");
        ok(a_BrouterFailedSource.equals(b_BrouterFailedSource) && a_BrouterFailedSource.hashCode() == b_BrouterFailedSource.hashCode(), "BrouterEngine$Result$Failed eq/hash");
        ok(a_BrouterFailedSource.copy("x-reason").equals(a_BrouterFailedSource), "BrouterEngine$Result$Failed copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed.copy$default(a_BrouterFailedSource, null, 1, null).equals(a_BrouterFailedSource), "BrouterEngine$Result$Failed copy$default");
        ok(a_BrouterFailedSource.toString().startsWith("Failed(reason="), "BrouterEngine$Result$Failed toString");
        boolean threw_BrouterFailedSource = false;
        try { new dev.togo.rider.offlinemap.routing.BrouterEngine.Result.Failed(null); }
        catch (NullPointerException e) { threw_BrouterFailedSource = "reason".equals(e.getMessage()); }
        ok(threw_BrouterFailedSource, "BrouterEngine$Result$Failed check reason");
        // OsrmEngine$Outcome$Failed
        dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed a_OsrmFailedSource = new dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed("x-reason");
        dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed b_OsrmFailedSource = new dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed("x-reason");
        ok(a_OsrmFailedSource.equals(b_OsrmFailedSource) && a_OsrmFailedSource.hashCode() == b_OsrmFailedSource.hashCode(), "OsrmEngine$Outcome$Failed eq/hash");
        ok(a_OsrmFailedSource.copy("x-reason").equals(a_OsrmFailedSource), "OsrmEngine$Outcome$Failed copy");
        ok(dev.togo.rider.source18419.dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed.copy$default(a_OsrmFailedSource, null, 1, null).equals(a_OsrmFailedSource), "OsrmEngine$Outcome$Failed copy$default");
        ok(a_OsrmFailedSource.toString().startsWith("Failed(reason="), "OsrmEngine$Outcome$Failed toString");
        boolean threw_OsrmFailedSource = false;
        try { new dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome.Failed(null); }
        catch (NullPointerException e) { threw_OsrmFailedSource = "reason".equals(e.getMessage()); }
        ok(threw_OsrmFailedSource, "OsrmEngine$Outcome$Failed check reason");
        // MapPayload$Manifest getChunked
        ok(!new dev.togo.rider.offlinemap.MapPayload.Manifest("v",1L,"s","  ",
            java.util.Collections.emptyList()).getChunked(), "Manifest blank");
        ok(new dev.togo.rider.offlinemap.MapPayload.Manifest("v",1L,"s","base",
            java.util.Collections.singletonList("p")).getChunked(), "Manifest chunked");
        ok(!new dev.togo.rider.offlinemap.MapPayload.Manifest("v",1L,"s","base",
            java.util.Collections.emptyList()).getChunked(), "Manifest no parts");
        // RouteLegs$Plan getOk
        ok(!new dev.togo.rider.offlinemap.RouteLegs.Plan(
            java.util.Collections.emptyList(), java.util.Collections.emptyList(),
            java.util.Collections.singletonList("p")).getOk(), "RouteLegs 1pt");
        ok(new dev.togo.rider.offlinemap.RouteLegs.Plan(
            java.util.Collections.emptyList(), java.util.Collections.emptyList(),
            java.util.Arrays.asList("a","b")).getOk(), "RouteLegs 2pt");
        // NavStation secondary ctor zoneHex
        dev.togo.rider.offlinemap.nav.NavStation ns =
            new dev.togo.rider.offlinemap.nav.NavStation(1.0, 2.0, 3, true, "abc");
        ok("abc".equals(ns.getZoneHex()) && ns.getNumber() == 3, "NavStation zone");
        ok(new dev.togo.rider.offlinemap.nav.NavStation(1.0,2.0,3,true)
            .getZoneHex() == null, "NavStation no zone");
        // sealed supertypes preserved
        ok(a_OsrmOkSource instanceof dev.togo.rider.offlinemap.routing.OsrmEngine.Outcome,
            "OsrmOk sealed");
        ok(a_BrouterOkSource instanceof dev.togo.rider.offlinemap.routing.BrouterEngine.Result,
            "BrouterOk sealed");
        System.out.println("Units18441Test OK " + n);
    }
}
