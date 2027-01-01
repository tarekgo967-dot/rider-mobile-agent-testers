# 18433 — نقل WalletPage كاملة إلى سورس Java مترجم — 2027-01-01

لا نشر نهائيًا بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18432 (tree132) في tree133، patch133.py.

## النسخة
- versionCode 18433، BuildConfig 0x4801 متطابق، توقيع v2+v3 نفس
  المفتاح، HarnessOrders.enabled()=false.
- الحجم 79,945,753 بايت، sha256
  `84fd8b88a557e0b42e674f6aa0b5e109449a6e98d51850f82d46917738e0edd6`.
- classes5.dex من CI (artifact 18396401544 اتنزّل عبر gh.py download
  واتفك محليًا): 149,596 بايت، sha256
  `d3eed20761e5b46edf98cb644b0a4325fd740b0ec56c78ed23dfcbe78547bd64`،
  79 كلاس source18419 معرف (منهم WalletView+12 لامبدا)، صفر تكرار،
  وبصمته جوه الـAPK مطابقة.
- مراجع source18419 في smali: 348 موقع، صفر غير محلول.

## اللي اتنقل
- `WalletView` (918 سطر Java): وحدة WalletPage كلها —
  constructor/applyInsetsNow/archiveSection/block/dayKey/dp/egp/
  errorCard/header/hero/ledger/ledgerBody/monthLine/openingRow/
  periodBar/rebuildLedger/sheetLine/showSheet/stopBanner/tile/tiles/
  txt/close/dismissSheet/open/render/isPageOpen/isSheetOpen وكل
  getters/setters. WalletPage في smali بقت غلافًا رفيعًا (80 سطرًا،
  من 6,695) يرث WalletView وبيحتفظ بـCompanion وclinit و
  render$default وdismissSheet$default الأصلية حرفيًا.
  Companion/Summary/Entry/Period باقية smali زي ما هي (parse
  والبيانات لم تُنقل في النسخة دي). اتحذفت ملفات
  WalletPage$$ExternalSyntheticLambda0-8 التسعة وWalletPage$tiles$1-3
  (598 سطرًا) لأن مرجعها الوحيد كان جسم WalletPage القديم.
  زر التحديث بيستخدم WalletRefreshClick الأصلي بنفس التوقيع
  (الكائن الفعلي هو الغلاف WalletPage).
- تكافؤ سطر بسطر، صفر تغيير مرئي مقصود، وكل نصوص const-string
  في WalletPage الأصلية موجودة في السورس. الممنوعات (قائمة التنقل/
  الكبسولة/الإشعارات/الرفريش) والخريطة وبطاقة الدعم لم تُلمس
  (القائمة اتفتحت في البوابة بس للوصول للمحفظة).
  ProfilePage وSupportPage وغيرهما اتسابوا لنسخ تالية.

## CI
- كوميت fa77b4adaeabe26c3dc13ca42c3805e7dd41eeb6، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53125354200
  أخضر بما فيه Units18433Test (واجهة WalletView كاملة: render
  بتوقيعها وdismissSheet وكل callbacks وisPageOpen/isSheetOpen).

## بوابة Revyl — الحساب الرئيسي
- build `18433-source-main-b`، Pixel 7/Android 14، جلسة واحدة
  اتقفلت ولا جلسات نشطة. لقطات محاكي حقيقية في
  ../revyl-18433-main-2027-01-01/: إقلاع/دخول/شيفت ToGo Test/
  مطوية/دعم/إنستاباي (نسخ+إرسال معطل بلا صورة+رجوع)/إلغاء بلا
  تنفيذ/تأجيل/بطاقة تأكيد/رجوع/استراحة بلا بدء/قائمة تنقل/
  المحفظة المنقولة مفتوحة بصريًا وسكرولها وبطاقة العهدة
  (showSheet) واتقفلت ورجوع بسهم الرأس. لا قرار اتنفذ.
- اللوج المحفوظ 59,200 سطر (جزئي، logs timeout): صفر FATAL/
  VerifyError/NoSuchMethodError/ClassCastException/AndroidRuntime.

## قياس النسبة
- smali dev/togo: 861 ملفًا، 364,007 سطر (نزل 7,213 عن 18432؛
  تراكمي 35,380 عن 18422)، 6,045 method (نزل 85).
- سورس Java المستهلك 7,704 سطر (~2.1% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين حتت أكبر. لا نشر، القناة 18419.
