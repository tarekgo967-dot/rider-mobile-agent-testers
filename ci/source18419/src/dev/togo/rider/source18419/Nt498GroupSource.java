package dev.togo.rider.source18419;

import dev.togo.rider.offlinemap.NotificationCenter;
import java.util.ArrayList;
import java.util.List;

/** 18465: نقل داخلية Nt498$Group (إشعارات، من الممنوعات شكلًا
 * وأداءً) من smali إلى سورس Java مترجم، نقل حرفي بلا تغيير:
 * نفس الحقول val$/this$0 والكونستركتور والتوقيعات والنصوص
 * والثوابت وحراس async-guard. الغلاف Nt498$Group في smali بنفس
 * الاسم والأعلام ويرث هذا السورس. وصول Nt498 الخاص عبر
 * access$ حرفيًا (رُفع علمها public فقط لأن السورس في باكدج
 * أخرى). الرئيسي Nt498 لا ينقل في هذا البناء. */
public class Nt498GroupSource {
    // أصل الحقلين package-private؛ public هنا لأن الرئيسي Nt498
    // في باكدج أخرى يقرأهما عبر الغلاف (رفع علم فقط).
    public List all = new ArrayList();
    public NotificationCenter.Item n;

    protected Nt498GroupSource() {
    }
}
