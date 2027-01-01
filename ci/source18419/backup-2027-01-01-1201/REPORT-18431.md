# 18431 — نقل SettingsPage كاملة إلى سورس Java مترجم — 2027-01-01

لا نشر بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18430 (tree130) في tree131، patch131.py.

## النسخة
- versionCode 18431، BuildConfig 0x47ff متطابق، توقيع v2+v3 نفس
  المفتاح، HarnessOrders.enabled()=false.
- الحجم 79,949,849 بايت، sha256
  `c87f4fbfd9de8a2d6ebe5ee06d0e5ad0be01403272850e3182cfcd6cb1140f35`.
- classes5.dex من CI: 112,048 بايت، sha256
  `6a332d06d85a15a25754bc7bbcb28ef6712b5741cf47cf5c67e8ee5810692983`،
  53 كلاس source18419 معرف (منهم SettingsView+14 لامبدا)، صفر تكرار.
- مراجع source18419 في smali: 348 موقع، صفر غير محلول.

## اللي اتنقل
- `SettingsView` (~732 سطر Java): وحدة SettingsPage كلها —
  constructor/header/sectionProfile/sectionHomeWork/sectionPassword/
  sectionAlarm/placeCard/bindPlace/togglePlace/render/open/close/
  refreshPermissions$app_release/setInsets$app_release/setPhotoPreview/
  setPlaceStatus/setStatus/debugNameText$app_release/
  debugTopInset$app_release وكل getters/setters والخاص
  applyInsetsNow/block/card/dp/dpf/heading/note/primary/quiet/txt.
  SettingsPage في smali بقت غلافًا رفيعًا (74 سطرًا) يرث SettingsView
  وبيحتفظ بـrender$default/setPlaceStatus$default/setStatus$default
  الأصلية حرفيًا، وSettingsPage$Place فضلت في smali زي ما هي.
  اتحذفت ملفات SettingsPage$$ExternalSyntheticLambda0-6 السبعة
  وplaceCard$8/$9/$11 وsectionAlarm$2/$6/$11 وsectionProfile$8
  (1,012 سطرًا) لأن مرجعها الوحيد كان جسم SettingsPage القديم.
- شرط setPhotoPreview المقلوب في smali الأصلي (if-nez يقفز للنهاية
  فالتنفيذ عند null بس) اتنقل حرفيًا كما هو من غير «إصلاح».
- تكافؤ سطر بسطر، صفر تغيير مرئي مقصود. الممنوعات (قائمة التنقل/
  الكبسولة/الإشعارات/الرفريش) والخريطة وبطاقة الدعم لم تُلمس
  (القائمة اتفتحت في البوابة بس للوصول لصفحة الإعدادات).
  SupportPage وAccountPage وAssignmentsPage وSupportSheet
  وExpandableSurface وOrdersPeek اتسابوا لنسخ تالية.
  لا توصيل لأي factTextSp/noteOrDefault/orderRef/confirmCardText،
  ولا AlertDialog جديد.
- إصلاح عيب قديم كشفته البوابة (موجود قبل 18431): Delete102 كان
  بينده Typefaces.bold() على p1 بدل v1 في onClick/onClick/run
  فالكلاس كله VerifyError وصفحة الإعدادات بتوقع التطبيق عند الفتح.
  اتصلح 3 سطور في patch131 واتوثق في تقرير البوابة (attempt1-crash).

## CI
- كوميت 1ea4fbf6d0ebe761a8ac097a05d239798db8dc23، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53121020095
  أخضر من أول مرة بما فيه Units18431Test (واجهة SettingsView كاملة:
  render بتوقيع Place وكل callbacks وdebug/isPageOpen)،
  artifact 18394097781.

## بوابة Revyl — الحساب الرئيسي
- build `18431-source-main-b`، Pixel 7/Android 14، جلسة اتقفلت ولا
  جلسات نشطة. لقطات محاكي حقيقية في ../revyl-18431-main-2027-01-01/:
  إقلاع/دخول/شيفت ToGo Test 0 من 2/مطوية/دعم/إنستاباي (نسخ+إرسال
  معطل بلا صورة+رجوع)/إلغاء بلا تنفيذ/تأجيل/بطاقة تأكيد/رجوع/
  استراحة بلا بدء/قائمة تنقل/صفحة الإعدادات المنقولة مفتوحة بصريًا
  (ملف شخصي+منزل وعمل) وسكرولها (كلمة مرور+منبه) وتوسيع بطاقة
  المنزل بلا حفظ/تفعيل/إيقاف ورجوع بسهم الرأس. لا قرار اتنفذ.
- اللوج المحفوظ كامل 90,853 سطر: صفر FATAL/VerifyError/
  NoSuchMethodError/ClassCastException/AndroidRuntime.

## قياس النسبة
- smali dev/togo: 886 ملف، 377,245 سطر (نزل 5,255 عن 18430؛
  تراكمي 22,142 عن 18422)، 6,239 method.
- سورس Java المستهلك ~6,006 سطر (~1.6% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين حتت أكبر. لا نشر، القناة 18419.
