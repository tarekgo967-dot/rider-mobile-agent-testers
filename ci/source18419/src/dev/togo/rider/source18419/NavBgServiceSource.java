package dev.togo.rider.source18419;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import dev.togo.rider.offlinemap.MainActivity;
import dev.togo.rider.offlinemap.Nav053;
import dev.togo.rider.offlinemap.NavBgService;
import dev.togo.rider.offlinemap.nav.voice.NavVoicePlayer;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 18451: نقل NavBgService (Service في المانيفست بنفس الاسم
 * الحرفي) من smali إلى سورس Java مترجم (jadx exit 0 متقاطعًا مع
 * smali tree150؛ الثوابت من smali: أعلام 0x24000000 وPendingIntent
 * ‏0x4000000 عند SDK>=23 وstartForeground ‏501 وwake ‏7200000ms،
 * وclipFor ARRIVE ترجع "arrived" حرفيًا لا ثابت VoiceCatalog).
 * الغلاف بنفس الاسم والكونستركتور العام؛ instance/setUiPaused
 * هنا بتوقيعاتهما وموروثان. Nav053 لم يُنقل: snapshotJson/
 * alongNearest/log/uiPaused بتوقيعات حرفية.
 */
public class NavBgServiceSource extends Service implements LocationListener {
    public static NavBgService instance;
    private double destLat;
    private double destLng;
    private boolean gpsOn;
    private long lastCheckAt;
    private boolean muted;
    private NavVoicePlayer player;
    private String points;
    private String sid;
    private long snapAt;
    private HashSet spoken = new HashSet();
    private JSONArray steps;
    private PowerManager.WakeLock wake;

    public NavBgServiceSource() {
    }

    private String clipFor(String str, String str2) {
        if ("ARRIVE".equals(str)) {
            return "arrived";
        }
        if ("UTURN".equals(str)) {
            return "uturn";
        }
        boolean equals = "LEFT".equals(str2);
        return "MERGE".equals(str) ? equals ? "merge_left" : "merge_right" : "ON_RAMP".equals(str) ? equals ? "on_ramp_left" : "on_ramp_right" : "OFF_RAMP".equals(str) ? equals ? "off_ramp_left" : "off_ramp_right" : "FORK".equals(str) ? equals ? "fork_left" : "fork_right" : "END_OF_ROAD".equals(str) ? equals ? "eor_left" : "eor_right" : "ROUNDABOUT".equals(str) ? "rb_enter" : "EXIT_ROUNDABOUT".equals(str) ? "rb_exit" : "SLIGHT".equals(str) ? equals ? "slight_left" : "slight_right" : "SHARP".equals(str) ? equals ? "sharp_left" : "sharp_right" : "STRAIGHT".equals(str) ? "straight" : equals ? "turn_left" : "turn_right";
    }

    private void gpsStart() {
        if (this.gpsOn) {
            return;
        }
        try {
            ((LocationManager) getSystemService("location")).requestLocationUpdates("gps", 1000L, 0.0f, this);
            this.gpsOn = true;
        } catch (Throwable unused) {
        }
    }

    private void gpsStop() {
        if (this.gpsOn) {
            try {
                ((LocationManager) getSystemService("location")).removeUpdates(this);
            } catch (Throwable unused) {
            }
        }
        this.gpsOn = false;
    }

    private void loadSnapshot() {
        try {
            JSONObject snapshotJson = Nav053.snapshotJson(this);
            if (snapshotJson != null) {
                long optLong = snapshotJson.optLong("at", 0L);
                if (optLong != this.snapAt) {
                    this.snapAt = optLong;
                    String optString = snapshotJson.optString("sid");
                    if (!optString.equals(this.sid)) {
                        this.sid = optString;
                        this.spoken.clear();
                    }
                    boolean optBoolean = snapshotJson.optBoolean("muted");
                    this.muted = optBoolean;
                    NavVoicePlayer navVoicePlayer = this.player;
                    if (navVoicePlayer != null) {
                        navVoicePlayer.setMuted(optBoolean);
                    }
                    this.destLat = snapshotJson.optDouble("lat");
                    this.destLng = snapshotJson.optDouble("lng");
                    this.steps = snapshotJson.optJSONArray("steps");
                    this.points = snapshotJson.optString("points");
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void setUiPaused(boolean z) {
        NavBgService navBgService = instance;
        if (navBgService != null) {
            if (z) {
                ((NavBgServiceSource) navBgService).gpsStart();
            } else {
                ((NavBgServiceSource) navBgService).gpsStop();
            }
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        instance = (NavBgService) this;
        try {
            PowerManager.WakeLock newWakeLock = ((PowerManager) getSystemService("power")).newWakeLock(1, "togo:navbg");
            this.wake = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            newWakeLock.acquire(7200000L);
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            if (Build.VERSION.SDK_INT >= 26) {
                notificationManager.createNotificationChannel(new NotificationChannel("nav053", "الملاحة", 2));
            }
            Notification.Builder contentText = (Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(this, "nav053") : new Notification.Builder(this)).setContentTitle("ToGo — الملاحة شغالة").setContentText("التوجيه الصوتي مكمل في الخلفية");
            int i = getApplicationInfo().icon;
            if (i == 0) {
                i = 0x1080081;
            }
            Notification.Builder ongoing = contentText.setSmallIcon(i).setOngoing(true);
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(0x24000000);
                ongoing = ongoing.setContentIntent(PendingIntent.getActivity(this, 0, launchIntentForPackage, Build.VERSION.SDK_INT >= 23 ? 0x4000000 : 0));
            }
            Notification build = ongoing.build();
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    startForeground(501, build, 8);
                } catch (Throwable th) {
                    Nav053.log(th.toString());
                    try {
                        startForeground(501, build);
                    } catch (Throwable th2) {
                        Nav053.log(th2.toString());
                        stopSelf();
                    }
                }
            } else {
                startForeground(501, build);
            }
            Nav053.log("nav-bg fg ok");
            this.player = new NavVoicePlayer(this, "voice");
            loadSnapshot();
            if (Nav053.uiPaused) {
                gpsStart();
            }
        } catch (Throwable th3) {
            Nav053.log(th3.toString());
        }
        Nav053.log("nav-bg created");
    }

    @Override
    public void onDestroy() {
        gpsStop();
        try {
            PowerManager.WakeLock wakeLock = this.wake;
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
            NavVoicePlayer navVoicePlayer = this.player;
            if (navVoicePlayer != null) {
                navVoicePlayer.release();
            }
            stopForeground(true);
        } catch (Throwable unused) {
        }
        instance = null;
        Nav053.log("nav-bg destroyed");
        super.onDestroy();
    }

    @Override
    public void onLocationChanged(Location location) {
        try {
            onLocationChanged$orig112(location);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard112 navBgLocation", th);
        }
    }

    public void onLocationChanged$orig112(Location location) {
        String str;
        int i = 0;
        if (!Nav053.uiPaused || this.muted) {
            return;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.lastCheckAt > 5000) {
                this.lastCheckAt = currentTimeMillis;
                loadSnapshot();
            }
            JSONArray jSONArray = this.steps;
            if (jSONArray == null || (str = this.points) == null) {
                return;
            }
            double alongNearest = Nav053.alongNearest(str, location.getLatitude(), location.getLongitude());
            if (alongNearest >= 0.0d) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    if (optJSONObject != null) {
                        double optDouble = optJSONObject.optDouble("start") - alongNearest;
                        if (optDouble <= 500.0d) {
                            if (optDouble > 200.0d) {
                                i = 1;
                            } else if (optDouble > 40.0d) {
                                i = 2;
                            } else if (optDouble >= -20.0d) {
                                i = 3;
                            } else {
                                continue;
                            }
                            String str2 = this.sid + ":" + i2 + ":" + i;
                            if (!this.spoken.contains(str2)) {
                                this.spoken.add(str2);
                                String clipFor = clipFor(optJSONObject.optString("type"), optJSONObject.optString("side"));
                                NavVoicePlayer navVoicePlayer = this.player;
                                if (navVoicePlayer != null) {
                                    navVoicePlayer.say(i == 1 ? new String[]{"d500", clipFor} : i == 2 ? new String[]{"d200", clipFor} : new String[]{clipFor}, false);
                                    Nav053.log("nav-bg speak step level done");
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override
    public void onProviderDisabled(String str) {
        try {
            onProviderDisabled$orig112(str);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard112 navBgProviderOff", th);
        }
    }

    public void onProviderDisabled$orig112(String str) {
    }

    @Override
    public void onProviderEnabled(String str) {
        try {
            onProviderEnabled$orig112(str);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard112 navBgProviderOn", th);
        }
    }

    public void onProviderEnabled$orig112(String str) {
    }

    @Override
    public int onStartCommand(Intent intent, int i, int i2) {
        try {
            loadSnapshot();
            if (!Nav053.uiPaused) {
                return 1;
            }
            gpsStart();
            return 1;
        } catch (Throwable unused) {
            return 1;
        }
    }

    @Override
    public void onStatusChanged(String str, int i, Bundle bundle) {
        try {
            onStatusChanged$orig112(str, i, bundle);
        } catch (Throwable th) {
            Log.e(MainActivity.TAG, "async-guard112 navBgStatus", th);
        }
    }

    public void onStatusChanged$orig112(String str, int i, Bundle bundle) {
    }
}
