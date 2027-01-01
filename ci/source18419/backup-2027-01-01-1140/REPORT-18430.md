# 18430 — نقل SpeedModel وLoginPage كاملتين إلى سورس Java مترجم — 2027-01-01

لا نشر بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18429 (tree129) في tree130، patch130.py.

## النسخة
- versionCode 18430، BuildConfig 0x47fe متطابق، توقيع v2+v3 نفس
  المفتاح، HarnessOrders=false.
- الحجم 79,949,849 بايت، sha256
  `bdb6c150965623042002ade4e48ff5fd8cce5874288b9eaeca406c78a818706c`.
- classes5.dex من CI: 94,612 بايت، sha256
  `8c8c898fbc92c388ccd5e8cdd1ae92cbfcb7de8919ec92608eba5f72046aa896`،
  38 كلاس source18419 معرف، صفر تكرار.
- مراجع source18419 في smali: 348 موقع، صفر غير محلول.

## اللي اتنقل
- `SpeedModelView` (519 سطر Java): وحدة SpeedModel كلها —
  applyState/effSec/feedFix/init/roadBetween/roadMeters/
  roadMetersByPin/setMatrix/setRoadMeters/setRoadMetersByPin/
  setRoadProgress/setRoadRemaining والخاص cellAdd/cellKey/cellLoad/
  cellSave/effV/fleetFrom/fleetSpeed/learnedV/matrixIndex/prefs/
  roadFresh/storeKey وكل الحقول الستاتيك. SpeedModel في smali بقت
  12 غلافًا public static declared-synchronized بنفس التوقيع
  (2,492 -> 118 سطرًا) فالقفل فضل على SpeedModel.class زي الأصل.
  حساب roadFresh اتنقل حرفيًا كما هو في smali (dx تتربع قبل
  الضرب في cos) من غير «إصلاح» — التكافؤ أولًا.
- `LoginView` (340 سطر Java): وحدة LoginPage كلها — constructor/
  field/logo/matchWrap/scrollToButton/signInButton/txt/clearPassword/
  getOnLogin/open/render/setInsets/setOnLogin/setRevealed وثوابت
  AUTH_BG/INK/BAD. LoginPage في smali بقت غلافًا رفيعًا (86 سطرًا)
  يرث LoginView وبيحتفظ بـCompanion وaccess$get* وrender$default
  الأصلي حرفيًا (توقيعه مرجع خارجي من MainActivity)، واتحذفت
  ملفات LoginPage$$ExternalSyntheticLambda0-5 الستة وLoginPage$field$2
  (334 سطرًا) لأن مرجعها الوحيد كان جسم LoginPage القديم.
- تكافؤ سطر بسطر، صفر تغيير مرئي مقصود. الممنوعات (قائمة التنقل/
  الكبسولة/الإشعارات/الرفريش) والخريطة وبطاقة الدعم لم تُلمس
  (القائمة اتفتحت في البوابة بس للوصول لصفحة عن التطبيق).
  SupportSheet وAccountPage وSettingsPage وSupportPage وOrdersPeek
  وExpandableSurface وAssignmentsPage اتسابوا لنسخ تالية.
  لا توصيل لأي factTextSp/noteOrDefault/orderRef/confirmCardText.

## CI
- كوميت be5de72e977e0a870da67882bcdd23362086db45، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53119636145
  أخضر بما فيه Units18430Test (effSec/cellKey/learnedV/fleetFrom-null/
  road cache وتوقيعات SpeedModelView وواجهة LoginView؛ بناء org.json
  في الاختبار اتشال لأن stub أندرويد في CI بيرمي)، artifact 18393697471.
  تشغيل أول 53119418315 فشل في Units18430 لنفس سبب org.json واتصلح.

## بوابة Revyl — الحساب الرئيسي
- build `18430-source-main`، Pixel 7/Android 14، جلسة اتقفلت ولا
  جلسات نشطة. لقطات محاكي حقيقية في ../revyl-18430-main-2027-01-01/:
  إقلاع/دخول (LoginView المنقولة ظاهرة ودخلنا بيها)/شيفت ToGo Test
  0 من 2/مطوية/دعم/إنستاباي (بطاقة حساب+نسخ+إرسال معطل بلا صورة+
  رجوع)/إلغاء بلا تنفيذ/تأجيل/بطاقة تأكيد/رجوع/استراحة بلا بدء/
  قائمة تنقل/عن التطبيق مفتوحة بصريًا والإصدار 18430 ظاهر.
  لا قرار اتنفذ. حد 18429 المفتوح (فتح عن التطبيق بصريًا) اتقفل.
- اللوج المحفوظ 39,600 سطر (أمر logs timeout عند 45 ثانية فالفحص
  على الجزئي): صفر FATAL/VerifyError/NoSuchMethodError/
  ClassCastException/AndroidRuntime.

## قياس النسبة
- smali dev/togo: 900 ملف، 382,500 سطر (نزل 4,889 عن 18429؛
  تراكمي 16,887 عن 18422)، 6,341 method.
- سورس Java المستهلك ~5,274 سطر (~1.4% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين حتت أكبر. لا نشر، القناة 18419.
