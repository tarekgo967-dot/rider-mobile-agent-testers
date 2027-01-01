# 18432 — نقل AccountPage وAssignmentsPage كاملتين إلى سورس Java مترجم — 2027-01-01

لا نشر نهائيًا بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18431 (tree131) في tree132، patch132.py.

## النسخة
- versionCode 18432، BuildConfig 0x4800 متطابق، توقيع v2+v3 نفس
  المفتاح، HarnessOrders.enabled()=false.
- الحجم 79,945,753 بايت، sha256
  `2716c9caa212e69899cfde0667be573e46b30085b0e8b62e25fbcf8372e8b97e`.
- classes5.dex من CI (جاهز محليًا، لم يُنزَّل artifact تاني):
  129,936 بايت، sha256
  `a087e3c33da092e8bf6a03bb4ee1493d75eac14648087388604bb74befad137c`،
  67 كلاس source18419 معرف (منهم AccountView+4 لامبدا
  وAssignmentsPageView+8 لامبدا)، صفر تكرار.
- مراجع source18419 في smali: 348 موقع، صفر غير محلول.

## اللي اتنقل
- `AccountView` (408 أسطر Java): وحدة AccountPage كلها —
  constructor/applyInsetsNow/block/card/dp/header/hero/heroValue/
  money/monthText/rangeText/rangePart/retryButton/sp/txt/close/open/
  render/isPageOpen وكل getters/setters. AccountPage في smali بقت
  غلافًا رفيعًا (40 سطرًا، من 2,899) يرث AccountView وبيحتفظ
  بـrender$default الأصلية حرفيًا وبثابتي NA/TAG المهملين.
  اتحذفت ملفات AccountPage$$ExternalSyntheticLambda0-3 الأربعة
  وAccountPage$Companion (268 سطرًا) لأن مرجعها الوحيد كان جسم
  AccountPage القديم.
- `AssignmentsPageView` (372 سطر Java): وحدة AssignmentsPage كلها —
  constructor/card/dp/fact/header/iconButton/modeLine/muted/
  refreshButton/title/close/open/render/isPageOpen وكل
  getters/setters. AssignmentsPage في smali بقت غلافًا رفيعًا
  (37 سطرًا، من 2,455) يرث AssignmentsPageView وبيحتفظ
  بـrender$default الأصلية حرفيًا. اتحذفت ملفات
  AssignmentsPage$$ExternalSyntheticLambda0-5 الستة
  وcard$1$2$2$1/$2 (480 سطرًا) لنفس السبب.
- تكافؤ سطر بسطر، صفر تغيير مرئي مقصود. الممنوعات (قائمة التنقل/
  الكبسولة/الإشعارات/الرفريش) والخريطة وبطاقة الدعم لم تُلمس
  (القائمة اتفتحت في البوابة بس للوصول لحسابي والطلبات).
  SupportPage وSupportSheet وExpandableSurface وOrdersPeek
  اتسابوا لنسخ تالية.

## CI
- كوميت b414d3261affab654280a34f6335edfc14cf7e52، تشغيلا
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53123243057
  و53123294914 أخضر بما فيه Units18432Test (واجهتا AccountView
  وAssignmentsPageView كاملتين: render بتوقيعيهما وكل callbacks
  وisPageOpen).

## بوابة Revyl — الحساب الرئيسي
- build `18432-source-main-b`، Pixel 7/Android 14، جلستان اتقفلوا
  ولا جلسات نشطة. لقطات محاكي حقيقية في ../revyl-18432-main-2027-01-01/:
  إقلاع/دخول/شيفت ToGo Test 0 من 2/مطوية/دعم/إنستاباي (نسخ+إرسال
  معطل بلا صورة+رجوع)/إلغاء بلا تنفيذ/تأجيل/بطاقة تأكيد/رجوع/
  استراحة بلا بدء/قائمة تنقل/صفحة حسابي المنقولة مفتوحة بصريًا
  وسكرولها ورجوع بسهم الرأس/الطلبات (OrdersPage). لا قرار اتنفذ.
- حد صريح: المشاوير (AssignmentsPageView) لا مدخل مرئي لها في
  التطبيق الحالي — MenuDrawer لا يدرج بند «مشاويري» (ASSIGNED)
  أصلًا، وده قبل 18432 والقائمة ممنوع تغييرها — فلم تُفتح بصريًا
  في البوابة رغم جلسة تانية لسكرول القائمة والتأكد. تغطيتها CI
  وفحص مراجع بس، وتفاصيلها في تقرير البوابة.
- اللوج المحفوظ 50,000 + 38,691 سطر: صفر FATAL/VerifyError/
  NoSuchMethodError/ClassCastException/AndroidRuntime.

## قياس النسبة
- smali dev/togo: 873 ملفًا، 371,220 سطر (نزل 6,025 عن 18431؛
  تراكمي 28,167 عن 18422)، 6,130 method (نزل 109).
- سورس Java المستهلك 6,786 سطر (~1.8% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين حتت أكبر. لا نشر، القناة 18419.
