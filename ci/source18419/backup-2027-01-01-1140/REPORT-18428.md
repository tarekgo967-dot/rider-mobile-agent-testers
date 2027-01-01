# 18428 — نقل Instapay102 كلها إلى سورس Java مترجم — 2027-01-01

لا نشر بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18427 (tree127) في tree128، patch128.py.

## النسخة
- versionCode 18428، توقيع v2+v3 نفس المفتاح، HarnessOrders=false.
- الحجم 79,945,753 بايت، sha256
  `542e1ec89e553779d1405850417650b56b32773e487ee27577d7c34916f14338`.
- classes5.dex من CI: 62,036 بايت، sha256
  `3a8445c2c813ce43c9483aa22c76188b82f45cdf6d41c7c17eac8f97eb3ca29d`،
  21 كلاس source18419 معرف، صفر تكرار.
- مراجع source18419 في smali: 316 موقع، صفر غير محلول.
- عطل بناء اتصلح: wrappers بأكتر من 15 ريجستر احتاجت move/from16
  (rejBtn)، اتصلح في patch128.py والشجرة.

## اللي اتنقل
- `InstapayView` (560 سطر Java): وحدة Instapay102 كلها —
  attach/invRow/addBeforeLast/isSeen/markSeen/onResult/processBitmap/
  rejBtn/rowBtn/scaleTo/showRejection/startPoll/tryCompress وباقيها،
  غلافات smali بس مكان الأجسام. تكافؤ سطر بسطر، صفر تغيير مرئي
  مقصود، بطاقة الدعم زي ما هي، الممنوعات والخريطة سليمة، بلا QR.

## CI
- كوميت 1b335815bcd0a7fab38cec1b46aee27582e07bd7، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53116809784
  أخضر بما فيه InstapayViewTest، artifact 18391454249.

## بوابة Revyl — الحساب الرئيسي
- build `18428-source-main`، Pixel 7/Android 14، جلسة اتقفلت ولا
  جلسات نشطة. لقطات محاكي سحابي مش جهاز طارق في
  ../revyl-18428-main-2027-01-01/: إقلاع/دخول/شيفت ToGo Test 0 من 2/
  مطوية/دعم/إنستاباي (بطاقة حساب+نسخ+إرسال معطل بلا صورة+رجوع)/
  تأجيل/بطاقة تأكيد/رجوع/استراحة. لا قرار اتنفذ.
- اللوج المحفوظ 23,800 سطر (أمر logs timeout عند 45 ثانية فالفحص
  على الجزئي لحد بطاقة الاستراحة): صفر FATAL/VerifyError/
  NoSuchMethodError/ClassCastException/AndroidRuntime.

## قياس النسبة
- smali dev/togo: 912 ملف، 391,763 سطر (نزل 1,809 عن 18427؛
  تراكمي 7,624 عن 18422)، 6,444 method.
- سورس Java المستهلك ~3,710 سطر (~0.95% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين حتت أكبر. لا نشر، القناة 18419.
