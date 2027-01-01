# 18427 — نقل Support102+Home103+Fetch92+Safe114+ReturnFix108 — 2027-01-01

لا نشر بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18426 (tree126) في tree127، patch127.py.

## النسخة
- versionCode 18427 وBuildConfig ‏0x47fb=18427، توقيع v2+v3 نفس
  المفتاح، HarnessOrders.enabled()=false.
- الحجم 79,945,753 بايت، sha256
  `d858db1b0e5d19485a47cae848af9998c104f3a5a5add78116431be2592ca9b8`.
- classes5.dex من CI: 51,604 بايت، sha256
  `267cb3be70e4dcfaef5293f46d116b5f891cccca702482e89832a5a135be6202`،
  19 كلاس source18419 معرف، صفر تكرار.
- مراجع source18419 في smali: 239 موقع، صفر غير محلول.

## اللي اتنقل وإيه اتحذف
- `SupportChatView`: محادثة الدعم كاملة (entry/openChat/bubble/
  chip/http/onClick/onDismiss/run)؛ ENABLED فضل في smali (false).
  ‏1,451←491 سطر.
- `Home103View`: بطاقة حساب إنستاباي وتأكيد القرار والتشخيص
  (card/closeBtn/confirm/diag/diagLine/moneyFmt/moveChild/
  noopCtx/show/stash/onClick×2/run). ‏1,224←374.
- `SmallUnits18427View`: Fetch92 (cacheTime/onLoading/onNoSession/
  run) ‏132←67، Safe114.attach، ReturnFix108 (enrich108/iso/
  numText/Cb) ‏392←45.
- حد صريح: جسم Safe114$1.onApplyWindowInsets فضل smali كما هو
  (كلاس مستمع ميت بعد نقل attach للسورس؛ حذفه يحتاج حذف الكلاس).
- تكافؤ سطر بسطر، صفر تغيير مرئي مقصود، بطاقة الدعم زي ما هي،
  الممنوعات والخريطة سليمة.

## CI
- كوميت 1bf82dd3bafdac18ae77fa1adc5c271c5ceace09، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53115656799
  أخضر كله بما فيه Units18427Test (moneyFmt/numText/iso)،
  artifact ‏18392117126.

## بوابة Revyl — الحساب الرئيسي
- build `18427-source-main` (49d76daa-07c2-4beb-acf5-d1a07542fcda)،
  Pixel 7/Android 14، جلسة 05ad179c-748e-4b63-8b86-7f65c18b194b
  اتقفلت، لا جلسات نشطة. لقطات محاكي سحابي مش جهاز طارق في
  ../revyl-18427-main-2027-01-01/: مسار كامل إقلاع/دخول/شيفت
  ToGo Test 0 من 2/مطوية/دعم/إنستاباي (بطاقة حساب Home103)/
  نسخ/إلغاء/تأجيل/بطاقة تأكيد/رجوع/استراحة. لا قرار اتنفذ.
- حدود: محادثة الدعم مقفولة بـENABLED=false فما اتفتحتش؛
  تشخيص إنستاباي وenrich108 ما اتفتحوش حيًا.
- اللوج 31,676 سطر: صفر FATAL/VerifyError/NoSuchMethodError/
  ClassCastException/AndroidRuntime.

## قياس النسبة
- smali dev/togo: 912 ملف، 393,572 سطر (نزل 2,206 عن 18426؛
  تراكمي 5,815 عن 18422)، 6,444 method.
- سورس Java المستهلك ~3,150 سطر (~0.80% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين. لا نشر، القناة 18419.
