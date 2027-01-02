package dev.togo.rider.offlinemap;
import dev.togo.rider.source18419.MenuDrawerSource;

/**
 * 18461: نقل MenuDrawer$Companion (352 سطر smali، أخطر قطعة في
 * عنقود C7 بمراجع access$ الاثنين والعشرين) إلى سورس Java مترجم،
 * نقل حرفي: نفس 22 getter بنفس الأسماء والتوقيعات والقيم، كل واحد
 * يفوّض لـaccess$getX$cp في MenuDrawerSource كما كان يفوّض في
 * smali. الغلاف MenuDrawer$Companion في smali يرث هذا السورس
 * ويحتفظ بالكونستركتور الخاص والـsynthetic بعلامة
 * DefaultConstructorMarker؛ وMenuDrawer.Companion وclinit في
 * غلاف MenuDrawer. لا تغيير شكل أو أداء في قائمة التنقل.
 */
public final class MenuDrawer$Companion {
    private MenuDrawer$Companion() {
    }

    public final int getSCRIM() {
        return MenuDrawerSource.access$getSCRIM$cp();
    }
    public final int getAVATAR_BG() {
        return MenuDrawerSource.access$getAVATAR_BG$cp();
    }
    public final int getNAME_INK() {
        return MenuDrawerSource.access$getNAME_INK$cp();
    }
    public final int getMUTED() {
        return MenuDrawerSource.access$getMUTED$cp();
    }
    public final int getSECTION() {
        return MenuDrawerSource.access$getSECTION$cp();
    }
    public final int getCARD_BG() {
        return MenuDrawerSource.access$getCARD_BG$cp();
    }
    public final int getCARD_INK() {
        return MenuDrawerSource.access$getCARD_INK$cp();
    }
    public final int getCARD_TEXT() {
        return MenuDrawerSource.access$getCARD_TEXT$cp();
    }
    public final int getCARD_ICON() {
        return MenuDrawerSource.access$getCARD_ICON$cp();
    }
    public final int getCARD_MUTED() {
        return MenuDrawerSource.access$getCARD_MUTED$cp();
    }
    public final int getROW_INK() {
        return MenuDrawerSource.access$getROW_INK$cp();
    }
    public final int getIC_BG() {
        return MenuDrawerSource.access$getIC_BG$cp();
    }
    public final int getIC_INK() {
        return MenuDrawerSource.access$getIC_INK$cp();
    }
    public final int getON_BG() {
        return MenuDrawerSource.access$getON_BG$cp();
    }
    public final int getON_INK() {
        return MenuDrawerSource.access$getON_INK$cp();
    }
    public final int getON_IC_BG() {
        return MenuDrawerSource.access$getON_IC_BG$cp();
    }
    public final int getON_IC_INK() {
        return MenuDrawerSource.access$getON_IC_INK$cp();
    }
    public final int getOUT_INK() {
        return MenuDrawerSource.access$getOUT_INK$cp();
    }
    public final int getRATIO_BG() {
        return MenuDrawerSource.access$getRATIO_BG$cp();
    }
    public final int getSOON() {
        return MenuDrawerSource.access$getSOON$cp();
    }
    public final int getORANGE() {
        return MenuDrawerSource.access$getORANGE$cp();
    }
    public final int getBADGE() {
        return MenuDrawerSource.access$getBADGE$cp();
    }
}
