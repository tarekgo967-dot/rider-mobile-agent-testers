# 18426 — نقل Offline102+Boot102+First102+Delete102 كاملة — 2027-01-01

لا نشر بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18425 (tree125) في tree126، patch126.py.

## النسخة
- versionCode 18426 وBuildConfig ‏0x47fa=18426، توقيع v2+v3 نفس
  المفتاح، HarnessOrders.enabled()=false.
- الحجم 79,941,657 بايت، sha256
  `29672b5fd242562eb4158c5a290d534065c18398175a0ee64b8ed38c58e2d981`.
- classes5.dex من CI: 34,516 بايت، sha256
  `c4077ae1ad8924b846d17b483229151eb843ea8f553805c6a0e1fbb3122dadd0`،
  13 كلاس source18419 معرف، صفر تكرار.
- مراجع source18419 في smali: 110 موقع، صفر غير محلول.

## اللي اتنقل وإيه اتحذف
- `OfflineView`: كاش الطلبات (clearCache/guard/isStale/makeOrder/
  onFail/onFresh/putStr/restoreInto/str/run). ‏897←143 سطر.
- `BootView`: فحص الإقلاع وشاشة الحجز وقائمتها. ‏617←115.
- `FirstView`: طلب البداية (applyFirst/maybeButton/onState/onClick).
  ‏503←123.
- `DeleteView`: حذف الحساب (open/section/onClick×2/run). ‏486←230
  (غلافات نسخ حقول). الحقول الستاتيك فضلت في smali والسورس
  بيقراها/يكتبها عبر stubs تجميع فقط. تكافؤ سطر بسطر، صفر تغيير
  مرئي مقصود، الممنوعات والخريطة سليمة، بطاقة الدعم زي ما هي.

## CI
- كوميت 9d8d3b1d39e07bcecc83528f42631b4b307b3bc3، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53114802473
  أخضر كله بما فيه Units18426Test (applyFirst/isStale/تواقيع)،
  artifact ‏18390909413.

## بوابة Revyl — الحساب الرئيسي
- build `18426-source-main` (d21f8c0a-4f23-4a42-949e-ff69a27284ad)،
  Pixel 7/Android 14، جلسة a40f4502-8a42-4be2-a69e-032997ad25d0
  اتقفلت، لا جلسات نشطة. لقطات محاكي سحابي مش جهاز طارق في
  ../revyl-18426-main-2027-01-01/: مسار كامل إقلاع/دخول/شيفت
  ToGo Test 0 من 2/مطوية/دعم/إنستاباي+نسخ/إلغاء/تأجيل مملي/
  بطاقة تأكيد كاملة/رجوع/استراحة. لا قرار اتنفذ، لا حذف حساب.
- حدود صريحة: شاشة حجز Boot وقسم حذف الحساب وزر طلب البداية
  واستعادة الكاش دون اتصال ما اتفتحوش حيًا (مسارات شرطية)؛
  تغطيتهم CI ومراجع وقراءة سطر بسطر. onFresh/restoreInto/
  checkReason اشتغلوا ضمن الإقلاع والدخول بلا كراش.
- اللوج 33,200 سطر: صفر FATAL/VerifyError/NoSuchMethodError/
  ClassCastException/AndroidRuntime.

## قياس النسبة
- smali dev/togo: 912 ملف، 395,778 سطر (نزل 1,892 عن 18425؛
  تراكمي 3,609 عن 18422)، 6,444 method.
- سورس Java المستهلك ~2,330 سطر (~0.59% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين. لا نشر، القناة 18419.
