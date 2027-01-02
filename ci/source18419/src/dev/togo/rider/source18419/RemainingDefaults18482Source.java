package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.AccountPage;
import dev.togo.rider.offlinemap.AssignmentsPage;
import dev.togo.rider.offlinemap.DataApiClient;
import dev.togo.rider.offlinemap.GatewayClient;
import dev.togo.rider.offlinemap.LoginPage;
import dev.togo.rider.offlinemap.PostgrestClient;
import dev.togo.rider.offlinemap.ProfileData;
import dev.togo.rider.offlinemap.ProfilePage;
import dev.togo.rider.offlinemap.SettingsPage;
import dev.togo.rider.offlinemap.WalletPage;
import dev.togo.rider.offlinemap.routing.Maneuver;
import dev.togo.rider.offlinemap.routing.VoiceHintMapper;
import java.util.Calendar;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/** 18482: كل $default الخام الباقية خارج الرئيسي (15)
 * منقولة حرفيًا من smali؛ غلاف smali بنفس الاسم والتوقيع
 * والأعلام (synthetic) يفوّض لstatic هنا وself أول وسيط
 * كما توقيع $default الأصلي. عيوب أصلية محفوظة وقرارها
 * لطارق: Postgrest table$default يتجاهل mask كليًا، و
 * Settings render$default يعالج mask ‏0x10 فقط. throws
 * JSONException في إعلان السورس فقط حيث النداء الأصلي
 * يرميها (لا يدخل descriptor). */
public final class RemainingDefaults18482Source {
    private RemainingDefaults18482Source() {
    }

    public static final class AccountPageDefault {
        public static void render$default(AccountPage self,
                WalletPage.Summary summary, String error, int mask,
                Object marker) {
            if ((mask & 2) != 0) {
                error = null;
            }
            self.render(summary, error);
        }
    }

    public static final class AssignmentsPageDefault {
        public static void render$default(AssignmentsPage self,
                List rows, String error, boolean loading, int mask,
                Object marker) {
            if ((mask & 2) != 0) {
                error = null;
            }
            if ((mask & 4) != 0) {
                loading = false;
            }
            self.render(rows, error, loading);
        }
    }

    public static final class DataApiClientDefault {
        public static DataApiClient.Outcome courierState$default(
                DataApiClient self, String subject, String columns,
                int mask, Object marker) throws JSONException {
            if ((mask & 2) != 0) {
                columns = "working,full_name,phone,rate";
            }
            return self.courierState(subject, columns);
        }

        public static DataApiClient.Outcome rpc$default(
                DataApiClient self, String function, JSONObject body,
                int mask, Object marker) {
            if ((mask & 2) != 0) {
                body = new JSONObject();
            }
            return self.rpc(function, body);
        }
    }

    public static final class GatewayClientDefault {
        public static GatewayClient.Answer rpc$default(
                GatewayClient self, String name, JSONObject args,
                int mask, Object marker) throws JSONException {
            if ((mask & 2) != 0) {
                args = new JSONObject();
            }
            return self.rpc(name, args);
        }

        public static GatewayClient.Answer table$default(
                GatewayClient self, String table, String projection,
                JSONArray filters, int limit, String single, int mask,
                Object marker) throws JSONException {
            if ((mask & 8) != 0) {
                limit = 1;
            }
            if ((mask & 16) != 0) {
                single = null;
            }
            return self.table(table, projection, filters, limit, single);
        }
    }

    public static final class LoginPageDefault {
        public static void render$default(LoginPage self, String error,
                String identifier, String passwordSeed, int mask,
                Object marker) {
            if ((mask & 1) != 0) {
                error = null;
            }
            if ((mask & 2) != 0) {
                identifier = "";
            }
            if ((mask & 4) != 0) {
                passwordSeed = "";
            }
            self.render(error, identifier, passwordSeed);
        }
    }

    public static final class PostgrestClientDefault {
        // عيب أصلي محفوظ: mask متجاهل كليًا كما smali
        public static GatewayClient.Answer table$default(
                PostgrestClient self, String name, String select,
                JSONArray ignoredRows, int ignoredLimit,
                String ignoredOrder, int mask, Object marker) {
            return self.table(name, select, ignoredRows, ignoredLimit,
                    ignoredOrder);
        }
    }

    public static final class ProfilePageDefault {
        public static void render$default(ProfilePage self,
                ProfileData data, boolean saveEnabled, int mask,
                Object marker) {
            if ((mask & 2) != 0) {
                saveEnabled = false;
            }
            self.render(data, saveEnabled);
        }
    }

    public static final class SettingsPageDefault {
        // عيب أصلي محفوظ: mask ‏0x10 فقط كما smali
        public static void render$default(SettingsPage self,
                String name, String phone, SettingsPage.Place home,
                SettingsPage.Place work, String error, int mask,
                Object marker) {
            if ((mask & 16) != 0) {
                error = null;
            }
            self.render(name, phone, home, work, error);
        }

        public static void setPlaceStatus$default(SettingsPage self,
                String key, String text, boolean danger, int mask,
                Object marker) {
            if ((mask & 4) != 0) {
                danger = false;
            }
            self.setPlaceStatus(key, text, danger);
        }

        public static void setStatus$default(SettingsPage self,
                String text, boolean danger, int mask, Object marker) {
            if ((mask & 2) != 0) {
                danger = false;
            }
            self.setStatus(text, danger);
        }
    }

    public static final class VoiceHintMapperDefault {
        public static Maneuver map$default(VoiceHintMapper self,
                String command, int exitNumber, Double angleDegrees,
                String roadName, int mask, Object marker) {
            if ((mask & 4) != 0) {
                angleDegrees = null;
            }
            if ((mask & 8) != 0) {
                roadName = null;
            }
            return self.map(command, exitNumber, angleDegrees, roadName);
        }
    }

    public static final class WalletPageDefault {
        public static boolean dismissSheet$default(WalletPage self,
                String source, int mask, Object marker) {
            if ((mask & 1) != 0) {
                source = "outside";
            }
            return self.dismissSheet(source);
        }

        public static void render$default(WalletPage self,
                WalletPage.Summary summary, WalletPage.Period period,
                String error, Calendar calendar, int mask,
                Object marker) {
            if ((mask & 2) != 0) {
                period = WalletPage.Period.MONTH;
            }
            if ((mask & 4) != 0) {
                error = null;
            }
            if ((mask & 8) != 0) {
                calendar = null;
            }
            self.render(summary, period, error, calendar);
        }
    }
}
