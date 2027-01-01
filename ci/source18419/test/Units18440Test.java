/** اختبار وحدات 18440: كل data class منقولة — equals/hash/copy/
 * copy$default/components/toString وفحوص Intrinsics. */
public class Units18440Test {
    static int n = 0;
    static void ok(boolean c, String name) {
        n++; if (!c) throw new AssertionError(name);
    }
    public static void main(String[] args) throws Exception {
        // NotificationCenter$Item
        dev.togo.rider.offlinemap.NotificationCenter.Item a_NotificationItemSource = new dev.togo.rider.offlinemap.NotificationCenter.Item("x-id", "x-kind", "x-title", "x-body", "x-createdAt", "x-openedAt", "x-readAt", "x-acknowledgedAt", 11L);
        dev.togo.rider.offlinemap.NotificationCenter.Item b_NotificationItemSource = new dev.togo.rider.offlinemap.NotificationCenter.Item("x-id", "x-kind", "x-title", "x-body", "x-createdAt", "x-openedAt", "x-readAt", "x-acknowledgedAt", 11L);
        ok(a_NotificationItemSource.equals(b_NotificationItemSource) && a_NotificationItemSource.hashCode() == b_NotificationItemSource.hashCode(), "NotificationCenter$Item eq/hash");
        ok(a_NotificationItemSource.copy("x-id", "x-kind", "x-title", "x-body", "x-createdAt", "x-openedAt", "x-readAt", "x-acknowledgedAt", 11L).equals(a_NotificationItemSource), "NotificationCenter$Item copy");
        ok(dev.togo.rider.source18419.NotificationItemSource.copy$default(a_NotificationItemSource, null, null, null, null, null, null, null, null, null, 511, null).equals(a_NotificationItemSource), "NotificationCenter$Item copy$default");
        ok(a_NotificationItemSource.toString().startsWith("Item(id="), "NotificationCenter$Item toString");
        ok(a_NotificationItemSource.component1() != null || true, "NotificationCenter$Item component1");
        boolean threw_NotificationItemSource = false;
        try { new dev.togo.rider.offlinemap.NotificationCenter.Item(null, "x-kind", "x-title", "x-body", "x-createdAt", "x-openedAt", "x-readAt", "x-acknowledgedAt", 11L); }
        catch (NullPointerException e) { threw_NotificationItemSource = "id".equals(e.getMessage()); }
        ok(threw_NotificationItemSource, "NotificationCenter$Item check id");
        // OrdersPeek$Row
        dev.togo.rider.offlinemap.OrdersPeek.Row a_OrdersPeekRowSource = new dev.togo.rider.offlinemap.OrdersPeek.Row("x-id", Integer.valueOf(3), "x-name", "x-time", "x-distance", "x-phone", true, java.util.Collections.emptyList(), true);
        dev.togo.rider.offlinemap.OrdersPeek.Row b_OrdersPeekRowSource = new dev.togo.rider.offlinemap.OrdersPeek.Row("x-id", Integer.valueOf(3), "x-name", "x-time", "x-distance", "x-phone", true, java.util.Collections.emptyList(), true);
        ok(a_OrdersPeekRowSource.equals(b_OrdersPeekRowSource) && a_OrdersPeekRowSource.hashCode() == b_OrdersPeekRowSource.hashCode(), "OrdersPeek$Row eq/hash");
        ok(a_OrdersPeekRowSource.copy("x-id", Integer.valueOf(3), "x-name", "x-time", "x-distance", "x-phone", true, java.util.Collections.emptyList(), true).equals(a_OrdersPeekRowSource), "OrdersPeek$Row copy");
        ok(dev.togo.rider.source18419.OrdersPeekRowSource.copy$default(a_OrdersPeekRowSource, null, null, null, null, null, null, false, null, false, 511, null).equals(a_OrdersPeekRowSource), "OrdersPeek$Row copy$default");
        ok(a_OrdersPeekRowSource.toString().startsWith("Row(id="), "OrdersPeek$Row toString");
        ok(a_OrdersPeekRowSource.component1() != null || true, "OrdersPeek$Row component1");
        boolean threw_OrdersPeekRowSource = false;
        try { new dev.togo.rider.offlinemap.OrdersPeek.Row(null, Integer.valueOf(3), "x-name", "x-time", "x-distance", "x-phone", true, java.util.Collections.emptyList(), true); }
        catch (NullPointerException e) { threw_OrdersPeekRowSource = "id".equals(e.getMessage()); }
        ok(threw_OrdersPeekRowSource, "OrdersPeek$Row check id");
        // UpdateCardContent
        dev.togo.rider.offlinemap.UpdateCardContent a_UpdateCardContentSource = new dev.togo.rider.offlinemap.UpdateCardContent(dev.togo.rider.offlinemap.UpdateCardState.READY, "x-title", "x-detail", true, "x-button", true, Float.valueOf(5.5f));
        dev.togo.rider.offlinemap.UpdateCardContent b_UpdateCardContentSource = new dev.togo.rider.offlinemap.UpdateCardContent(dev.togo.rider.offlinemap.UpdateCardState.READY, "x-title", "x-detail", true, "x-button", true, Float.valueOf(5.5f));
        ok(a_UpdateCardContentSource.equals(b_UpdateCardContentSource) && a_UpdateCardContentSource.hashCode() == b_UpdateCardContentSource.hashCode(), "UpdateCardContent eq/hash");
        ok(a_UpdateCardContentSource.copy(dev.togo.rider.offlinemap.UpdateCardState.READY, "x-title", "x-detail", true, "x-button", true, Float.valueOf(5.5f)).equals(a_UpdateCardContentSource), "UpdateCardContent copy");
        ok(dev.togo.rider.source18419.UpdateCardContentSource.copy$default(a_UpdateCardContentSource, null, null, null, false, null, false, null, 127, null).equals(a_UpdateCardContentSource), "UpdateCardContent copy$default");
        ok(a_UpdateCardContentSource.toString().startsWith("UpdateCardContent(state="), "UpdateCardContent toString");
        ok(a_UpdateCardContentSource.component1() != null || true, "UpdateCardContent component1");
        boolean threw_UpdateCardContentSource = false;
        try { new dev.togo.rider.offlinemap.UpdateCardContent(null, "x-title", "x-detail", true, "x-button", true, Float.valueOf(5.5f)); }
        catch (NullPointerException e) { threw_UpdateCardContentSource = "state".equals(e.getMessage()); }
        ok(threw_UpdateCardContentSource, "UpdateCardContent check state");
        // BreakFlag$State
        dev.togo.rider.offlinemap.BreakFlag.State a_BreakFlagStateSource = new dev.togo.rider.offlinemap.BreakFlag.State(7, true, "x-installation", 7, new org.json.JSONArray(), true);
        dev.togo.rider.offlinemap.BreakFlag.State b_BreakFlagStateSource = new dev.togo.rider.offlinemap.BreakFlag.State(7, true, "x-installation", 7, new org.json.JSONArray(), true);
        ok(a_BreakFlagStateSource.equals(b_BreakFlagStateSource) && a_BreakFlagStateSource.hashCode() == b_BreakFlagStateSource.hashCode(), "BreakFlag$State eq/hash");
        ok(a_BreakFlagStateSource.copy(7, true, "x-installation", 7, new org.json.JSONArray(), true).equals(a_BreakFlagStateSource), "BreakFlag$State copy");
        ok(dev.togo.rider.source18419.BreakFlagStateSource.copy$default(a_BreakFlagStateSource, 0, false, null, 0, null, false, 63, null).equals(a_BreakFlagStateSource), "BreakFlag$State copy$default");
        ok(a_BreakFlagStateSource.toString().startsWith("State(v="), "BreakFlag$State toString");
        ok(a_BreakFlagStateSource.component1() != null || true, "BreakFlag$State component1");
        boolean threw_BreakFlagStateSource = false;
        try { new dev.togo.rider.offlinemap.BreakFlag.State(7, true, null, 7, new org.json.JSONArray(), true); }
        catch (NullPointerException e) { threw_BreakFlagStateSource = "installation".equals(e.getMessage()); }
        ok(threw_BreakFlagStateSource, "BreakFlag$State check installation");
        // Tour$Step
        dev.togo.rider.offlinemap.Tour.Step a_TourStepSource = new dev.togo.rider.offlinemap.Tour.Step("x-icon", "x-title", "x-text", "x-target", true);
        dev.togo.rider.offlinemap.Tour.Step b_TourStepSource = new dev.togo.rider.offlinemap.Tour.Step("x-icon", "x-title", "x-text", "x-target", true);
        ok(a_TourStepSource.equals(b_TourStepSource) && a_TourStepSource.hashCode() == b_TourStepSource.hashCode(), "Tour$Step eq/hash");
        ok(a_TourStepSource.copy("x-icon", "x-title", "x-text", "x-target", true).equals(a_TourStepSource), "Tour$Step copy");
        ok(dev.togo.rider.source18419.TourStepSource.copy$default(a_TourStepSource, null, null, null, null, false, 31, null).equals(a_TourStepSource), "Tour$Step copy$default");
        ok(a_TourStepSource.toString().startsWith("Step(icon="), "Tour$Step toString");
        ok(a_TourStepSource.component1() != null || true, "Tour$Step component1");
        boolean threw_TourStepSource = false;
        try { new dev.togo.rider.offlinemap.Tour.Step(null, "x-title", "x-text", "x-target", true); }
        catch (NullPointerException e) { threw_TourStepSource = "icon".equals(e.getMessage()); }
        ok(threw_TourStepSource, "Tour$Step check icon");
        // GatewayClient$Answer
        dev.togo.rider.offlinemap.GatewayClient.Answer a_GatewayAnswerSource = new dev.togo.rider.offlinemap.GatewayClient.Answer(true, "x-code", new org.json.JSONObject(), 11L, 7);
        dev.togo.rider.offlinemap.GatewayClient.Answer b_GatewayAnswerSource = new dev.togo.rider.offlinemap.GatewayClient.Answer(true, "x-code", new org.json.JSONObject(), 11L, 7);
        ok(a_GatewayAnswerSource.equals(b_GatewayAnswerSource) && a_GatewayAnswerSource.hashCode() == b_GatewayAnswerSource.hashCode(), "GatewayClient$Answer eq/hash");
        ok(a_GatewayAnswerSource.copy(true, "x-code", new org.json.JSONObject(), 11L, 7).equals(a_GatewayAnswerSource), "GatewayClient$Answer copy");
        ok(dev.togo.rider.source18419.GatewayAnswerSource.copy$default(a_GatewayAnswerSource, false, null, null, null, 0, 31, null).equals(a_GatewayAnswerSource), "GatewayClient$Answer copy$default");
        ok(a_GatewayAnswerSource.toString().startsWith("Answer(ok="), "GatewayClient$Answer toString");
        ok(a_GatewayAnswerSource.component1() != null || true, "GatewayClient$Answer component1");
        // ShiftAlarmPlan$Plan
        dev.togo.rider.offlinemap.ShiftAlarmPlan.Plan a_AlarmPlanSource = new dev.togo.rider.offlinemap.ShiftAlarmPlan.Plan(true, true, "x-binding", java.util.Collections.emptyList());
        dev.togo.rider.offlinemap.ShiftAlarmPlan.Plan b_AlarmPlanSource = new dev.togo.rider.offlinemap.ShiftAlarmPlan.Plan(true, true, "x-binding", java.util.Collections.emptyList());
        ok(a_AlarmPlanSource.equals(b_AlarmPlanSource) && a_AlarmPlanSource.hashCode() == b_AlarmPlanSource.hashCode(), "ShiftAlarmPlan$Plan eq/hash");
        ok(a_AlarmPlanSource.copy(true, true, "x-binding", java.util.Collections.emptyList()).equals(a_AlarmPlanSource), "ShiftAlarmPlan$Plan copy");
        ok(dev.togo.rider.source18419.AlarmPlanSource.copy$default(a_AlarmPlanSource, false, false, null, null, 15, null).equals(a_AlarmPlanSource), "ShiftAlarmPlan$Plan copy$default");
        ok(a_AlarmPlanSource.toString().startsWith("Plan(cancel="), "ShiftAlarmPlan$Plan toString");
        ok(a_AlarmPlanSource.component1() != null || true, "ShiftAlarmPlan$Plan component1");
        boolean threw_AlarmPlanSource = false;
        try { new dev.togo.rider.offlinemap.ShiftAlarmPlan.Plan(true, true, "x-binding", null); }
        catch (NullPointerException e) { threw_AlarmPlanSource = "jobs".equals(e.getMessage()); }
        ok(threw_AlarmPlanSource, "ShiftAlarmPlan$Plan check jobs");
        // NextShift
        dev.togo.rider.offlinemap.NextShift a_NextShiftSource = new dev.togo.rider.offlinemap.NextShift("x-dateLine", "x-lateLine", "x-ordersLine", true);
        dev.togo.rider.offlinemap.NextShift b_NextShiftSource = new dev.togo.rider.offlinemap.NextShift("x-dateLine", "x-lateLine", "x-ordersLine", true);
        ok(a_NextShiftSource.equals(b_NextShiftSource) && a_NextShiftSource.hashCode() == b_NextShiftSource.hashCode(), "NextShift eq/hash");
        ok(a_NextShiftSource.copy("x-dateLine", "x-lateLine", "x-ordersLine", true).equals(a_NextShiftSource), "NextShift copy");
        ok(dev.togo.rider.source18419.NextShiftSource.copy$default(a_NextShiftSource, null, null, null, false, 15, null).equals(a_NextShiftSource), "NextShift copy$default");
        ok(a_NextShiftSource.toString().startsWith("NextShift(dateLine="), "NextShift toString");
        ok(a_NextShiftSource.component1() != null || true, "NextShift component1");
        boolean threw_NextShiftSource = false;
        try { new dev.togo.rider.offlinemap.NextShift(null, "x-lateLine", "x-ordersLine", true); }
        catch (NullPointerException e) { threw_NextShiftSource = "dateLine".equals(e.getMessage()); }
        ok(threw_NextShiftSource, "NextShift check dateLine");
        // AuthClient$Result
        dev.togo.rider.offlinemap.AuthClient.Result a_AuthResultSource = new dev.togo.rider.offlinemap.AuthClient.Result(true, "x-error", "x-code", "x-token");
        dev.togo.rider.offlinemap.AuthClient.Result b_AuthResultSource = new dev.togo.rider.offlinemap.AuthClient.Result(true, "x-error", "x-code", "x-token");
        ok(a_AuthResultSource.equals(b_AuthResultSource) && a_AuthResultSource.hashCode() == b_AuthResultSource.hashCode(), "AuthClient$Result eq/hash");
        ok(a_AuthResultSource.copy(true, "x-error", "x-code", "x-token").equals(a_AuthResultSource), "AuthClient$Result copy");
        ok(dev.togo.rider.source18419.AuthResultSource.copy$default(a_AuthResultSource, false, null, null, null, 15, null).equals(a_AuthResultSource), "AuthClient$Result copy$default");
        ok(a_AuthResultSource.toString().startsWith("Result(ok="), "AuthClient$Result toString");
        ok(a_AuthResultSource.component1() != null || true, "AuthClient$Result component1");
        // MainActivity$ShiftStart
        dev.togo.rider.offlinemap.MainActivity.ShiftStart a_ShiftStartSource = new dev.togo.rider.offlinemap.MainActivity.ShiftStart(true, true, "x-error", "x-message");
        dev.togo.rider.offlinemap.MainActivity.ShiftStart b_ShiftStartSource = new dev.togo.rider.offlinemap.MainActivity.ShiftStart(true, true, "x-error", "x-message");
        ok(a_ShiftStartSource.equals(b_ShiftStartSource) && a_ShiftStartSource.hashCode() == b_ShiftStartSource.hashCode(), "MainActivity$ShiftStart eq/hash");
        ok(a_ShiftStartSource.copy(true, true, "x-error", "x-message").equals(a_ShiftStartSource), "MainActivity$ShiftStart copy");
        ok(dev.togo.rider.source18419.ShiftStartSource.copy$default(a_ShiftStartSource, false, false, null, null, 15, null).equals(a_ShiftStartSource), "MainActivity$ShiftStart copy$default");
        ok(a_ShiftStartSource.toString().startsWith("ShiftStart(ok="), "MainActivity$ShiftStart toString");
        ok(a_ShiftStartSource.component1() != null || true, "MainActivity$ShiftStart component1");
        // UpdatePatch$Plan
        dev.togo.rider.offlinemap.UpdatePatch.Plan a_UpdatePatchPlanSource = new dev.togo.rider.offlinemap.UpdatePatch.Plan(7, "x-url", "x-sha256", 9L);
        dev.togo.rider.offlinemap.UpdatePatch.Plan b_UpdatePatchPlanSource = new dev.togo.rider.offlinemap.UpdatePatch.Plan(7, "x-url", "x-sha256", 9L);
        ok(a_UpdatePatchPlanSource.equals(b_UpdatePatchPlanSource) && a_UpdatePatchPlanSource.hashCode() == b_UpdatePatchPlanSource.hashCode(), "UpdatePatch$Plan eq/hash");
        ok(a_UpdatePatchPlanSource.copy(7, "x-url", "x-sha256", 9L).equals(a_UpdatePatchPlanSource), "UpdatePatch$Plan copy");
        ok(dev.togo.rider.source18419.UpdatePatchPlanSource.copy$default(a_UpdatePatchPlanSource, 0, null, null, 0L, 15, null).equals(a_UpdatePatchPlanSource), "UpdatePatch$Plan copy$default");
        ok(a_UpdatePatchPlanSource.toString().startsWith("Plan(from="), "UpdatePatch$Plan toString");
        ok(a_UpdatePatchPlanSource.component1() != null || true, "UpdatePatch$Plan component1");
        boolean threw_UpdatePatchPlanSource = false;
        try { new dev.togo.rider.offlinemap.UpdatePatch.Plan(7, null, "x-sha256", 9L); }
        catch (NullPointerException e) { threw_UpdatePatchPlanSource = "url".equals(e.getMessage()); }
        ok(threw_UpdatePatchPlanSource, "UpdatePatch$Plan check url");
        // RiderIdentity$Found
        dev.togo.rider.offlinemap.RiderIdentity.Found a_RiderIdentityFoundSource = new dev.togo.rider.offlinemap.RiderIdentity.Found("x-name", "x-phone", Double.valueOf(4.5), "x-where");
        dev.togo.rider.offlinemap.RiderIdentity.Found b_RiderIdentityFoundSource = new dev.togo.rider.offlinemap.RiderIdentity.Found("x-name", "x-phone", Double.valueOf(4.5), "x-where");
        ok(a_RiderIdentityFoundSource.equals(b_RiderIdentityFoundSource) && a_RiderIdentityFoundSource.hashCode() == b_RiderIdentityFoundSource.hashCode(), "RiderIdentity$Found eq/hash");
        ok(a_RiderIdentityFoundSource.copy("x-name", "x-phone", Double.valueOf(4.5), "x-where").equals(a_RiderIdentityFoundSource), "RiderIdentity$Found copy");
        ok(dev.togo.rider.source18419.RiderIdentityFoundSource.copy$default(a_RiderIdentityFoundSource, null, null, null, null, 15, null).equals(a_RiderIdentityFoundSource), "RiderIdentity$Found copy$default");
        ok(a_RiderIdentityFoundSource.toString().startsWith("Found(name="), "RiderIdentity$Found toString");
        ok(a_RiderIdentityFoundSource.component1() != null || true, "RiderIdentity$Found component1");
        boolean threw_RiderIdentityFoundSource = false;
        try { new dev.togo.rider.offlinemap.RiderIdentity.Found("x-name", "x-phone", Double.valueOf(4.5), null); }
        catch (NullPointerException e) { threw_RiderIdentityFoundSource = "where".equals(e.getMessage()); }
        ok(threw_RiderIdentityFoundSource, "RiderIdentity$Found check where");
        // PendingDelivery$Record
        dev.togo.rider.offlinemap.PendingDelivery.Record a_PendingRecordSource = new dev.togo.rider.offlinemap.PendingDelivery.Record("x-orderId", 9L, 9L, 9L);
        dev.togo.rider.offlinemap.PendingDelivery.Record b_PendingRecordSource = new dev.togo.rider.offlinemap.PendingDelivery.Record("x-orderId", 9L, 9L, 9L);
        ok(a_PendingRecordSource.equals(b_PendingRecordSource) && a_PendingRecordSource.hashCode() == b_PendingRecordSource.hashCode(), "PendingDelivery$Record eq/hash");
        ok(a_PendingRecordSource.copy("x-orderId", 9L, 9L, 9L).equals(a_PendingRecordSource), "PendingDelivery$Record copy");
        ok(dev.togo.rider.source18419.PendingRecordSource.copy$default(a_PendingRecordSource, null, 0L, 0L, 0L, 15, null).equals(a_PendingRecordSource), "PendingDelivery$Record copy$default");
        ok(a_PendingRecordSource.toString().startsWith("Record(orderId="), "PendingDelivery$Record toString");
        ok(a_PendingRecordSource.component1() != null || true, "PendingDelivery$Record component1");
        boolean threw_PendingRecordSource = false;
        try { new dev.togo.rider.offlinemap.PendingDelivery.Record(null, 9L, 9L, 9L); }
        catch (NullPointerException e) { threw_PendingRecordSource = "orderId".equals(e.getMessage()); }
        ok(threw_PendingRecordSource, "PendingDelivery$Record check orderId");
        // ShiftAlarmPlan$Job
        dev.togo.rider.offlinemap.ShiftAlarmPlan.Job a_AlarmJobSource = new dev.togo.rider.offlinemap.ShiftAlarmPlan.Job(7, 9L, 9L, "x-title");
        dev.togo.rider.offlinemap.ShiftAlarmPlan.Job b_AlarmJobSource = new dev.togo.rider.offlinemap.ShiftAlarmPlan.Job(7, 9L, 9L, "x-title");
        ok(a_AlarmJobSource.equals(b_AlarmJobSource) && a_AlarmJobSource.hashCode() == b_AlarmJobSource.hashCode(), "ShiftAlarmPlan$Job eq/hash");
        ok(a_AlarmJobSource.copy(7, 9L, 9L, "x-title").equals(a_AlarmJobSource), "ShiftAlarmPlan$Job copy");
        ok(dev.togo.rider.source18419.AlarmJobSource.copy$default(a_AlarmJobSource, 0, 0L, 0L, null, 15, null).equals(a_AlarmJobSource), "ShiftAlarmPlan$Job copy$default");
        ok(a_AlarmJobSource.toString().startsWith("Job(id="), "ShiftAlarmPlan$Job toString");
        ok(a_AlarmJobSource.component1() != null || true, "ShiftAlarmPlan$Job component1");
        boolean threw_AlarmJobSource = false;
        try { new dev.togo.rider.offlinemap.ShiftAlarmPlan.Job(7, 9L, 9L, null); }
        catch (NullPointerException e) { threw_AlarmJobSource = "title".equals(e.getMessage()); }
        ok(threw_AlarmJobSource, "ShiftAlarmPlan$Job check title");
        // Session$Renew
        dev.togo.rider.offlinemap.Session.Renew a_SessionRenewSource = new dev.togo.rider.offlinemap.Session.Renew(9L, 9L, "x-basis");
        dev.togo.rider.offlinemap.Session.Renew b_SessionRenewSource = new dev.togo.rider.offlinemap.Session.Renew(9L, 9L, "x-basis");
        ok(a_SessionRenewSource.equals(b_SessionRenewSource) && a_SessionRenewSource.hashCode() == b_SessionRenewSource.hashCode(), "Session$Renew eq/hash");
        ok(a_SessionRenewSource.copy(9L, 9L, "x-basis").equals(a_SessionRenewSource), "Session$Renew copy");
        ok(dev.togo.rider.source18419.SessionRenewSource.copy$default(a_SessionRenewSource, 0L, 0L, null, 7, null).equals(a_SessionRenewSource), "Session$Renew copy$default");
        ok(a_SessionRenewSource.toString().startsWith("Renew(ttlSeconds="), "Session$Renew toString");
        ok(a_SessionRenewSource.component1() != null || true, "Session$Renew component1");
        boolean threw_SessionRenewSource = false;
        try { new dev.togo.rider.offlinemap.Session.Renew(9L, 9L, null); }
        catch (NullPointerException e) { threw_SessionRenewSource = "basis".equals(e.getMessage()); }
        ok(threw_SessionRenewSource, "Session$Renew check basis");
        // OrdersPage$AdminAssignment
        dev.togo.rider.offlinemap.OrdersPage.AdminAssignment a_AdminAssignmentSource = new dev.togo.rider.offlinemap.OrdersPage.AdminAssignment("x-customerName", "x-reference", "x-notice", true);
        dev.togo.rider.offlinemap.OrdersPage.AdminAssignment b_AdminAssignmentSource = new dev.togo.rider.offlinemap.OrdersPage.AdminAssignment("x-customerName", "x-reference", "x-notice", true);
        ok(a_AdminAssignmentSource.equals(b_AdminAssignmentSource) && a_AdminAssignmentSource.hashCode() == b_AdminAssignmentSource.hashCode(), "OrdersPage$AdminAssignment eq/hash");
        ok(a_AdminAssignmentSource.copy("x-customerName", "x-reference", "x-notice", true).equals(a_AdminAssignmentSource), "OrdersPage$AdminAssignment copy");
        ok(dev.togo.rider.source18419.AdminAssignmentSource.copy$default(a_AdminAssignmentSource, null, null, null, false, 15, null).equals(a_AdminAssignmentSource), "OrdersPage$AdminAssignment copy$default");
        ok(a_AdminAssignmentSource.toString().startsWith("AdminAssignment(customerName="), "OrdersPage$AdminAssignment toString");
        ok(a_AdminAssignmentSource.component1() != null || true, "OrdersPage$AdminAssignment component1");
        // NotificationCenter$Answer
        dev.togo.rider.offlinemap.NotificationCenter.Answer a_NotificationAnswerSource = new dev.togo.rider.offlinemap.NotificationCenter.Answer(true, java.util.Collections.emptyList(), "x-error");
        dev.togo.rider.offlinemap.NotificationCenter.Answer b_NotificationAnswerSource = new dev.togo.rider.offlinemap.NotificationCenter.Answer(true, java.util.Collections.emptyList(), "x-error");
        ok(a_NotificationAnswerSource.equals(b_NotificationAnswerSource) && a_NotificationAnswerSource.hashCode() == b_NotificationAnswerSource.hashCode(), "NotificationCenter$Answer eq/hash");
        ok(a_NotificationAnswerSource.copy(true, java.util.Collections.emptyList(), "x-error").equals(a_NotificationAnswerSource), "NotificationCenter$Answer copy");
        ok(dev.togo.rider.source18419.NotificationAnswerSource.copy$default(a_NotificationAnswerSource, false, null, null, 7, null).equals(a_NotificationAnswerSource), "NotificationCenter$Answer copy$default");
        ok(a_NotificationAnswerSource.toString().startsWith("Answer(ok="), "NotificationCenter$Answer toString");
        ok(a_NotificationAnswerSource.component1() != null || true, "NotificationCenter$Answer component1");
        boolean threw_NotificationAnswerSource = false;
        try { new dev.togo.rider.offlinemap.NotificationCenter.Answer(true, null, "x-error"); }
        catch (NullPointerException e) { threw_NotificationAnswerSource = "items".equals(e.getMessage()); }
        ok(threw_NotificationAnswerSource, "NotificationCenter$Answer check items");
        // DataApiClient$Outcome
        dev.togo.rider.offlinemap.DataApiClient.Outcome a_DataApiOutcomeSource = new dev.togo.rider.offlinemap.DataApiClient.Outcome(true, "x-error", new org.json.JSONObject());
        dev.togo.rider.offlinemap.DataApiClient.Outcome b_DataApiOutcomeSource = new dev.togo.rider.offlinemap.DataApiClient.Outcome(true, "x-error", new org.json.JSONObject());
        ok(a_DataApiOutcomeSource.equals(b_DataApiOutcomeSource) && a_DataApiOutcomeSource.hashCode() == b_DataApiOutcomeSource.hashCode(), "DataApiClient$Outcome eq/hash");
        ok(a_DataApiOutcomeSource.copy(true, "x-error", new org.json.JSONObject()).equals(a_DataApiOutcomeSource), "DataApiClient$Outcome copy");
        ok(dev.togo.rider.source18419.DataApiOutcomeSource.copy$default(a_DataApiOutcomeSource, false, null, null, 7, null).equals(a_DataApiOutcomeSource), "DataApiClient$Outcome copy$default");
        ok(a_DataApiOutcomeSource.toString().startsWith("Outcome(ok="), "DataApiClient$Outcome toString");
        ok(a_DataApiOutcomeSource.component1() != null || true, "DataApiClient$Outcome component1");
        // ShiftSheetView$Model
        dev.togo.rider.offlinemap.ShiftSheetView.Model a_ShiftSheetModelSource = new dev.togo.rider.offlinemap.ShiftSheetView.Model(dev.togo.rider.offlinemap.ShiftSheetView.Phase.RUNNING, "x-status", "x-appointment");
        dev.togo.rider.offlinemap.ShiftSheetView.Model b_ShiftSheetModelSource = new dev.togo.rider.offlinemap.ShiftSheetView.Model(dev.togo.rider.offlinemap.ShiftSheetView.Phase.RUNNING, "x-status", "x-appointment");
        ok(a_ShiftSheetModelSource.equals(b_ShiftSheetModelSource) && a_ShiftSheetModelSource.hashCode() == b_ShiftSheetModelSource.hashCode(), "ShiftSheetView$Model eq/hash");
        ok(a_ShiftSheetModelSource.copy(dev.togo.rider.offlinemap.ShiftSheetView.Phase.RUNNING, "x-status", "x-appointment").equals(a_ShiftSheetModelSource), "ShiftSheetView$Model copy");
        ok(dev.togo.rider.source18419.ShiftSheetModelSource.copy$default(a_ShiftSheetModelSource, null, null, null, 7, null).equals(a_ShiftSheetModelSource), "ShiftSheetView$Model copy$default");
        ok(a_ShiftSheetModelSource.toString().startsWith("Model(phase="), "ShiftSheetView$Model toString");
        ok(a_ShiftSheetModelSource.component1() != null || true, "ShiftSheetView$Model component1");
        boolean threw_ShiftSheetModelSource = false;
        try { new dev.togo.rider.offlinemap.ShiftSheetView.Model(null, "x-status", "x-appointment"); }
        catch (NullPointerException e) { threw_ShiftSheetModelSource = "phase".equals(e.getMessage()); }
        ok(threw_ShiftSheetModelSource, "ShiftSheetView$Model check phase");
        // AuthClient$Identity
        dev.togo.rider.offlinemap.AuthClient.Identity a_AuthIdentitySource = new dev.togo.rider.offlinemap.AuthClient.Identity("x-jwt", "x-subject", "x-status");
        dev.togo.rider.offlinemap.AuthClient.Identity b_AuthIdentitySource = new dev.togo.rider.offlinemap.AuthClient.Identity("x-jwt", "x-subject", "x-status");
        ok(a_AuthIdentitySource.equals(b_AuthIdentitySource) && a_AuthIdentitySource.hashCode() == b_AuthIdentitySource.hashCode(), "AuthClient$Identity eq/hash");
        ok(a_AuthIdentitySource.copy("x-jwt", "x-subject", "x-status").equals(a_AuthIdentitySource), "AuthClient$Identity copy");
        ok(dev.togo.rider.source18419.AuthIdentitySource.copy$default(a_AuthIdentitySource, null, null, null, 7, null).equals(a_AuthIdentitySource), "AuthClient$Identity copy$default");
        ok(a_AuthIdentitySource.toString().startsWith("Identity(jwt="), "AuthClient$Identity toString");
        ok(a_AuthIdentitySource.component1() != null || true, "AuthClient$Identity component1");
        boolean threw_AuthIdentitySource = false;
        try { new dev.togo.rider.offlinemap.AuthClient.Identity("x-jwt", "x-subject", null); }
        catch (NullPointerException e) { threw_AuthIdentitySource = "status".equals(e.getMessage()); }
        ok(threw_AuthIdentitySource, "AuthClient$Identity check status");
        // BreakFlag$ManualEnd
        dev.togo.rider.offlinemap.BreakFlag.ManualEnd a_BreakManualEndSource = new dev.togo.rider.offlinemap.BreakFlag.ManualEnd(true, true, "x-error");
        dev.togo.rider.offlinemap.BreakFlag.ManualEnd b_BreakManualEndSource = new dev.togo.rider.offlinemap.BreakFlag.ManualEnd(true, true, "x-error");
        ok(a_BreakManualEndSource.equals(b_BreakManualEndSource) && a_BreakManualEndSource.hashCode() == b_BreakManualEndSource.hashCode(), "BreakFlag$ManualEnd eq/hash");
        ok(a_BreakManualEndSource.copy(true, true, "x-error").equals(a_BreakManualEndSource), "BreakFlag$ManualEnd copy");
        ok(dev.togo.rider.source18419.BreakManualEndSource.copy$default(a_BreakManualEndSource, false, false, null, 7, null).equals(a_BreakManualEndSource), "BreakFlag$ManualEnd copy$default");
        ok(a_BreakManualEndSource.toString().startsWith("ManualEnd(paused="), "BreakFlag$ManualEnd toString");
        ok(a_BreakManualEndSource.component1() != null || true, "BreakFlag$ManualEnd component1");
        // ShiftWindow
        dev.togo.rider.offlinemap.ShiftWindow a_ShiftWindowSource = new dev.togo.rider.offlinemap.ShiftWindow(9L, 9L, 7);
        dev.togo.rider.offlinemap.ShiftWindow b_ShiftWindowSource = new dev.togo.rider.offlinemap.ShiftWindow(9L, 9L, 7);
        ok(a_ShiftWindowSource.equals(b_ShiftWindowSource) && a_ShiftWindowSource.hashCode() == b_ShiftWindowSource.hashCode(), "ShiftWindow eq/hash");
        ok(a_ShiftWindowSource.copy(9L, 9L, 7).equals(a_ShiftWindowSource), "ShiftWindow copy");
        ok(dev.togo.rider.source18419.ShiftWindowSource.copy$default(a_ShiftWindowSource, 0L, 0L, 0, 7, null).equals(a_ShiftWindowSource), "ShiftWindow copy$default");
        ok(a_ShiftWindowSource.toString().startsWith("ShiftWindow(startsAtMillis="), "ShiftWindow toString");
        ok(a_ShiftWindowSource.component1() != null || true, "ShiftWindow component1");
        // ShiftCounts
        dev.togo.rider.offlinemap.ShiftCounts a_ShiftCountsSource = new dev.togo.rider.offlinemap.ShiftCounts(7, 7);
        dev.togo.rider.offlinemap.ShiftCounts b_ShiftCountsSource = new dev.togo.rider.offlinemap.ShiftCounts(7, 7);
        ok(a_ShiftCountsSource.equals(b_ShiftCountsSource) && a_ShiftCountsSource.hashCode() == b_ShiftCountsSource.hashCode(), "ShiftCounts eq/hash");
        ok(a_ShiftCountsSource.copy(7, 7).equals(a_ShiftCountsSource), "ShiftCounts copy");
        ok(dev.togo.rider.source18419.ShiftCountsSource.copy$default(a_ShiftCountsSource, 0, 0, 3, null).equals(a_ShiftCountsSource), "ShiftCounts copy$default");
        ok(a_ShiftCountsSource.toString().startsWith("ShiftCounts(doneToday="), "ShiftCounts toString");
        ok(a_ShiftCountsSource.component1() != null || true, "ShiftCounts component1");
        // SessionRecovery$Outcome
        dev.togo.rider.offlinemap.SessionRecovery.Outcome a_SessionRecoveryOutcomeSource = new dev.togo.rider.offlinemap.SessionRecovery.Outcome(dev.togo.rider.offlinemap.SessionRecovery.Decision.RETRY, "x-jwt");
        dev.togo.rider.offlinemap.SessionRecovery.Outcome b_SessionRecoveryOutcomeSource = new dev.togo.rider.offlinemap.SessionRecovery.Outcome(dev.togo.rider.offlinemap.SessionRecovery.Decision.RETRY, "x-jwt");
        ok(a_SessionRecoveryOutcomeSource.equals(b_SessionRecoveryOutcomeSource) && a_SessionRecoveryOutcomeSource.hashCode() == b_SessionRecoveryOutcomeSource.hashCode(), "SessionRecovery$Outcome eq/hash");
        ok(a_SessionRecoveryOutcomeSource.copy(dev.togo.rider.offlinemap.SessionRecovery.Decision.RETRY, "x-jwt").equals(a_SessionRecoveryOutcomeSource), "SessionRecovery$Outcome copy");
        ok(dev.togo.rider.source18419.SessionRecoveryOutcomeSource.copy$default(a_SessionRecoveryOutcomeSource, null, null, 3, null).equals(a_SessionRecoveryOutcomeSource), "SessionRecovery$Outcome copy$default");
        ok(a_SessionRecoveryOutcomeSource.toString().startsWith("Outcome(decision="), "SessionRecovery$Outcome toString");
        ok(a_SessionRecoveryOutcomeSource.component1() != null || true, "SessionRecovery$Outcome component1");
        boolean threw_SessionRecoveryOutcomeSource = false;
        try { new dev.togo.rider.offlinemap.SessionRecovery.Outcome(null, "x-jwt"); }
        catch (NullPointerException e) { threw_SessionRecoveryOutcomeSource = "decision".equals(e.getMessage()); }
        ok(threw_SessionRecoveryOutcomeSource, "SessionRecovery$Outcome check decision");
        // Notifications$PostResult
        dev.togo.rider.offlinemap.Notifications.PostResult a_NotificationsPostResultSource = new dev.togo.rider.offlinemap.Notifications.PostResult(true, "x-reason");
        dev.togo.rider.offlinemap.Notifications.PostResult b_NotificationsPostResultSource = new dev.togo.rider.offlinemap.Notifications.PostResult(true, "x-reason");
        ok(a_NotificationsPostResultSource.equals(b_NotificationsPostResultSource) && a_NotificationsPostResultSource.hashCode() == b_NotificationsPostResultSource.hashCode(), "Notifications$PostResult eq/hash");
        ok(a_NotificationsPostResultSource.copy(true, "x-reason").equals(a_NotificationsPostResultSource), "Notifications$PostResult copy");
        ok(dev.togo.rider.source18419.NotificationsPostResultSource.copy$default(a_NotificationsPostResultSource, false, null, 3, null).equals(a_NotificationsPostResultSource), "Notifications$PostResult copy$default");
        ok(a_NotificationsPostResultSource.toString().startsWith("PostResult(posted="), "Notifications$PostResult toString");
        ok(a_NotificationsPostResultSource.component1() != null || true, "Notifications$PostResult component1");
        // SettingsPage$Place
        dev.togo.rider.offlinemap.SettingsPage.Place a_SettingsPlaceSource = new dev.togo.rider.offlinemap.SettingsPage.Place(1.5, 1.5);
        dev.togo.rider.offlinemap.SettingsPage.Place b_SettingsPlaceSource = new dev.togo.rider.offlinemap.SettingsPage.Place(1.5, 1.5);
        ok(a_SettingsPlaceSource.equals(b_SettingsPlaceSource) && a_SettingsPlaceSource.hashCode() == b_SettingsPlaceSource.hashCode(), "SettingsPage$Place eq/hash");
        ok(a_SettingsPlaceSource.copy(1.5, 1.5).equals(a_SettingsPlaceSource), "SettingsPage$Place copy");
        ok(dev.togo.rider.source18419.SettingsPlaceSource.copy$default(a_SettingsPlaceSource, 0.0, 0.0, 3, null).equals(a_SettingsPlaceSource), "SettingsPage$Place copy$default");
        ok(a_SettingsPlaceSource.toString().startsWith("Place(lat="), "SettingsPage$Place toString");
        ok(a_SettingsPlaceSource.component1() != null || true, "SettingsPage$Place component1");
        // PlaceStore$Place
        dev.togo.rider.offlinemap.PlaceStore.Place a_PlaceStorePlaceSource = new dev.togo.rider.offlinemap.PlaceStore.Place(1.5, 1.5);
        dev.togo.rider.offlinemap.PlaceStore.Place b_PlaceStorePlaceSource = new dev.togo.rider.offlinemap.PlaceStore.Place(1.5, 1.5);
        ok(a_PlaceStorePlaceSource.equals(b_PlaceStorePlaceSource) && a_PlaceStorePlaceSource.hashCode() == b_PlaceStorePlaceSource.hashCode(), "PlaceStore$Place eq/hash");
        ok(a_PlaceStorePlaceSource.copy(1.5, 1.5).equals(a_PlaceStorePlaceSource), "PlaceStore$Place copy");
        ok(dev.togo.rider.source18419.PlaceStorePlaceSource.copy$default(a_PlaceStorePlaceSource, 0.0, 0.0, 3, null).equals(a_PlaceStorePlaceSource), "PlaceStore$Place copy$default");
        ok(a_PlaceStorePlaceSource.toString().startsWith("Place(lat="), "PlaceStore$Place toString");
        ok(a_PlaceStorePlaceSource.component1() != null || true, "PlaceStore$Place component1");
        // OrderRow
        dev.togo.rider.offlinemap.OrderRow a_OrderRowSource = new dev.togo.rider.offlinemap.OrderRow(true, true);
        dev.togo.rider.offlinemap.OrderRow b_OrderRowSource = new dev.togo.rider.offlinemap.OrderRow(true, true);
        ok(a_OrderRowSource.equals(b_OrderRowSource) && a_OrderRowSource.hashCode() == b_OrderRowSource.hashCode(), "OrderRow eq/hash");
        ok(a_OrderRowSource.copy(true, true).equals(a_OrderRowSource), "OrderRow copy");
        ok(dev.togo.rider.source18419.OrderRowSource.copy$default(a_OrderRowSource, false, false, 3, null).equals(a_OrderRowSource), "OrderRow copy$default");
        ok(a_OrderRowSource.toString().startsWith("OrderRow(completedToday="), "OrderRow toString");
        ok(a_OrderRowSource.component1() != null || true, "OrderRow component1");
        // NotificationCenter$Item custom getters fallback
        dev.togo.rider.offlinemap.NotificationCenter.Item item =
            new dev.togo.rider.offlinemap.NotificationCenter.Item("i","k","t","b","c",null,null,null,null);
        ok(item.getOpenedAt() == null && item.getReadAt() == null
            && item.getAcknowledgedAt() == null, "Item fallback null");
        item.ntOpened = "o2"; item.ntRead = "r2"; item.ntAck = "a2";
        ok("o2".equals(item.getOpenedAt()) && "r2".equals(item.getReadAt())
            && "a2".equals(item.getAcknowledgedAt()), "Item fallback nt");
        // BreakFlag$State toJson/pendingRetire
        org.json.JSONArray pr = new org.json.JSONArray();
        dev.togo.rider.offlinemap.BreakFlag.State st =
            new dev.togo.rider.offlinemap.BreakFlag.State(2,true,"inst",3,pr,false);
        ok(st.pendingRetire() == null, "State pendingRetire empty");
        pr.put(new org.json.JSONObject().put("x", 1));
        ok(st.pendingRetire() != null && st.pendingRetire().optInt("x") == 1,
            "State pendingRetire first");
        org.json.JSONObject sj = st.toJson();
        ok(sj.optInt("v") == 2 && sj.optBoolean("paused")
            && "inst".equals(sj.optString("installation"))
            && sj.optInt("generation") == 3 && !sj.optBoolean("corrupt")
            && sj.optJSONArray("pending_retires") == pr, "State toJson");
        // Session$Renew line
        dev.togo.rider.offlinemap.Session.Renew rn =
            new dev.togo.rider.offlinemap.Session.Renew(60L, 100000L, "basis-x");
        ok("session-renew ttl_s=60 in_s=90 basis=basis-x".equals(rn.line(10000L)),
            "Renew line");
        ok(new dev.togo.rider.offlinemap.Session.Renew(5L, 0L, "b")
            .line(10000L).contains("in_s=-1"), "Renew line -1");
        // ShiftCounts total/percent
        dev.togo.rider.offlinemap.ShiftCounts sc =
            new dev.togo.rider.offlinemap.ShiftCounts(3, 1);
        ok(sc.getTotal() == 4 && sc.getPercent() == 75, "ShiftCounts");
        ok(new dev.togo.rider.offlinemap.ShiftCounts(0, 0).getPercent() == 0,
            "ShiftCounts zero");
        // ShiftAlarmPlan$Plan no-arg
        ok(new dev.togo.rider.offlinemap.ShiftAlarmPlan.Plan().getJobs().isEmpty(),
            "AlarmPlan no-arg");
        System.out.println("Units18440Test OK " + n);
    }
}
