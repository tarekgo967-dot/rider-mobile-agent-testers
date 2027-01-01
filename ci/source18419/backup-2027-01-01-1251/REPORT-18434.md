# 18434 — نقل ProfilePage كاملة إلى سورس Java مترجم — 2027-01-01

لا نشر نهائيًا بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18433 (tree133) في tree134، patch134.py.

## النسخة
- versionCode 18434، BuildConfig 0x4802 متطابق، توقيع v2+v3 نفس
  المفتاح، HarnessOrders.enabled()=false.
- الحجم 79,941,657 بايت، sha256
  `042e6130461e519ef13fb193e76bd9e7ebf158ae8d415ef252303df6e9b460d1`.
- classes5.dex من CI (artifact 18395683657 اتنزّل عبر gh.py download
  واتفك محليًا): 172,908 بايت، sha256
  `dc72ce1657a1ab8ed2a07d40aa2806266b3bfd9a49fe1a7920b3c14f36f14751`،
  91 كلاس source18419 معرف (منهم ProfileView+Bar+NumSpan+9 لامبدا)،
  صفر تكرار، وبصمته جوه الـAPK مطابقة.
- مراجع source18419 في smali: 363 موقع، صفر غير محلول.

## اللي اتنقل
- `ProfileView` (1,163 سطر Java): وحدة ProfilePage كلها —
  constructor/addScroll/avatar/backButton/block/boxedField/
  buildHero/buildMinimal/buildStructured/circle/clock/clockLine/
  countLine/countsText/deleteButton/dp/dpf/header/iconRow/idName/
  idPhone/infoLine/mapSize/matchWrap/num/numberLine/row/rule/
  ruleLp/ruledRow/saveButton/scoreCell/scoreRow/scoreValue/
  sectionLabel/shiftBlock/spacer/successCard/txt/close/open/
  isPageOpen/pushProfile/render/renderLegacy/setInsets وكل
  getters/setters، وBar وNumSpan بقوا كلاسات داخلية فيها.
  ProfilePage في smali بقت غلافًا رفيعًا (183 سطرًا، من 7,716)
  يرث ProfileView وبيحتفظ بـCompanion وclinit (إنشاء Companion)
  وrender$default والكونستركتور الافتراضي الأصلية حرفيًا،
  وaccess$get*$cp الخمسة عشر بتقرأ ثوابت ألوان ProfileView بنفس
  قيم clinit الأصلية بالضبط (BG النهائية 0xfff2f5f8 بعد الكتابة
  الثانية في الأصل). Companion باقية smali زي ما هي. اتحذفت ملفات
  ProfilePage$$ExternalSyntheticLambda0-6 السبعة وpush$1 و
  scoreRow$half$1 وscoreRow$rule$1 وWhenMappings وBar وNumSpan
  (1,058 سطرًا) لأن مرجعها الوحيد كان جسم ProfilePage القديم.
  pushProfile اتنقلت حرفيًا بمنطقها الأصلي كما هو في smali
  (شروط isBlank وrate==null قبل doubleValue جوه try) من غير أي
  «تصليح» من عندنا.
- تكافؤ سطر بسطر، صفر تغيير مرئي مقصود، وكل نصوص const-string
  في ProfilePage الأصلية موجودة في السورس. الممنوعات (قائمة التنقل/
  الكبسولة/الإشعارات/الرفريش) والخريطة وبطاقة الدعم لم تُلمس
  (القائمة اتفتحت في البوابة بس للوصول للملف الشخصي، و⟳ ما اتضغطش).
  SupportPage وغيرها اتسابوا لنسخ تالية.

## CI
- كوميت 90b4abad015ee59669174c3d4b56729c9da8d35d، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53126979846
  أخضر بما فيه Units18434Test (واجهة ProfileView كاملة: constructor
  وrender وrenderLegacy وكل callbacks وisPageOpen وقيم الألوان
  وBar/NumSpan).

## بوابة Revyl — الحساب الرئيسي
- build `18434-source-main-b`، Pixel 7/Android 14، جلسة واحدة
  اتقفلت ولا جلسات نشطة. لقطات محاكي حقيقية في
  ../revyl-18434-main-2027-01-01/: إقلاع/دخول/شيفت ToGo Test/
  مطوية/دعم/إنستاباي (نسخ+إرسال معطل بلا صورة+رجوع)/إلغاء بلا
  تنفيذ/تأجيل/بطاقة تأكيد/رجوع/استراحة بلا بدء/قائمة تنقل/
  الملف الشخصي المنقول مفتوح بصريًا مرتين ورجوع بسهم › كل مرة.
  لا قرار اتنفذ.
- اللوج المحفوظ 53,200 سطر (جزئي، logs timeout): صفر FATAL/
  VerifyError/NoSuchMethodError/ClassCastException/AndroidRuntime.
- حد صريح: المسار الحي renderLegacy بس؛ buildHero/buildMinimal/
  buildStructured مش موصولة حاليًا فما اتجربتش بصريًا.

## قياس النسبة
- smali dev/togo: 848 ملفًا، 355,416 سطر (نزل 8,591 عن 18433؛
  تراكمي 43,971 عن 18422)، 5,933 method (نزل 112).
- سورس Java المستهلك 8,867 سطر (~2.5% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين حتت أكبر. لا نشر، القناة 18419.
