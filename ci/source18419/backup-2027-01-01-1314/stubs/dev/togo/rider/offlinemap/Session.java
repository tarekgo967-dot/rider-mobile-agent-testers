package dev.togo.rider.offlinemap;
import android.content.Context;
/** Stub تجميع فقط. */
public class Session {
    public static final Session INSTANCE = new Session();
    public String subject(Context c) { return null; }
    public String jwt(Context c) { return null; }
    public String cookie(Context c) { return null; }
    public void save(Context c, String token, String subject, String email) { }
    public void saveCookie(Context c, String v) { }
    public void saveJwt(Context c, String v) { }
    public void saveSubject(Context c, String v) { }
}
