# 18425 — نقل Partial102+Copy113+Home104+Stations106 كاملة — 2027-01-01

لا نشر بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18424 (tree124) في tree125، patch125.py.

## النسخة
- versionCode 18425 وBuildConfig ‏0x47f9=18425، توقيع v2+v3 نفس
  المفتاح، HarnessOrders.enabled()=false.
- الحجم 79,937,561 بايت، sha256
  `d03d62fac62fa7471a0a5483001280a321d6aa11ebcc8ecb7ec088fd05c45200`.
- classes5.dex من CI: 20,924 بايت، sha256
  `6dcc077b380afb0eec4c6802b433a2f0a048948f3c061ce3811db76872bfec26`،
  كلاساته المعرفة source18419 فقط (9)، صفر تكرار، ومراجع
  offlinemap فيه إشارات للكلاسات الحقيقية لا تعريفات.
- مراجع source18419 في smali: 49 موقع، صفر غير محلول.

## اللي اتنقل وإيه اتحذف
- `PartialView` (~230 سطر Java): وحدة Partial102 كلها — fields
  (بناء خانات جزئي/كامل)، calc، validate، enrich، setTerms،
  parseMinor/money/plain/textOf/input/label/shipText وTextWatcher.
  الحقول الستاتيك فضلت في كلاس smali (مستدعون خارجيون) والسورس
  بيقراها/يكتبها بنفس الأسماء عبر stub تجميع فقط لا يدخل dex.
  Partial102.smali: 1,114 ← 190 سطر (حقول وغلافات).
- `SmallUnitsView`: Copy113.onClick (نسخ حساب+toast)، Home104
  clean/wrap، Stations106.confirm (بطاقة نعم/إلغاء).
  ملفاتهم: 33←27 و56←35 و33←35 (غلافات؛ Stations كبر سطرين
  لتمرير Typefaces.bold()).
- تكافؤ سطر بسطر، صفر تغيير مرئي مقصود، الممنوعات والخريطة سليمة.

## CI
- كوميت 4d280aa98abd8928a8d15af72b1308c5a3c46a16، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53113819427
  أخضر كله بما فيه PartialSmallTest (parseMinor/money/plain/clean)،
  artifact ‏18390493421.

## بوابة Revyl — الحساب الرئيسي
- build `18425-source-main` (4860dc50-dccf-4384-a419-d746a7740d48)،
  Pixel 7/Android 14، جلسة e78a47a6-e221-4830-b6fc-6b8142c81a30
  اتقفلت، لا جلسات نشطة. لقطات محاكي سحابي مش جهاز طارق في
  ../revyl-18425-main-2027-01-01/: إقلاع/دخول/شيفت ToGo Test
  0 من 2/مطوية/دعم/إنستاباي + ضغطة «نسخ» (Copy113) بلا كراش/
  نموذج إلغاء (Partial.fields بمسار الرجوع المبكر)/استراحة.
- حد صريح: إحداثي «رجوع» في نموذج الإلغاء أخطأ ببكسلات فخطوة
  بطاقة تأكيد التأجيل ما اتعادتش في البوابة دي (عدت في 18423
  و18424)؛ ومسار مرتجع جزئي/كامل الكامل (fields/calc/validate/
  enrich) ما اتفتحش حيًا — تغطيته اختبارات CI وفحص مراجع وقراءة
  سطر بسطر، لا تجربة حية. القرارات ما اتنفذتش.
- اللوج 35,883 سطر: صفر FATAL/VerifyError/NoSuchMethodError/
  ClassCastException/AndroidRuntime.

## قياس النسبة
- smali dev/togo: 912 ملف، 397,670 سطر (نزل 962 عن 18424؛
  تراكمي 1,717 عن 18422)، 6,444 method.
- سورس Java المستهلك ~1,640 سطر (~0.41% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين وحدات كاملة. لا نشر، القناة 18419.
