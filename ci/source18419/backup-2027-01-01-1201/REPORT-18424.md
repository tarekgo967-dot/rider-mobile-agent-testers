# 18424 — نقل وحدة Ui102 كلها إلى سورس Java مترجم — 2027-01-01

لا نشر بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. الشغل فوق 18423 (tree123) في tree124، patch124.py.
المتغير عن tree123: apktool.yml وBuildConfig وUi102.smali وclasses5.dex.

## النسخة
- versionCode 18424 وBuildConfig.VERSION_CODE ‏0x47f8=18424 متطابقين.
- apktool 2.12.1، توقيع v2+v3 متحقق نفس المفتاح (845d656b…)،
  HarnessOrders.enabled=false.
- الحجم 79,933,465 بايت، sha256
  `049ecaf7fb375444805c4c1ba61e889fc9c024b59eadaf85d7828c5901989a5b`.
- classes5.dex من CI: 13,436 بايت، sha256
  `285fcb0136afd0e4cc70bff6ae718ce72fd334e1b6aa856155aed6e26aab283f`،
  فيه القواعد الثلاثة + UiButtonView + Ui102View(+Listener)،
  صفر تكرار مع classes3/classes4.
- مراجع source18419 في smali: 32 موقع، صفر غير محلول (فحص جداول dex).

## اللي اتنقل وإيه اتحذف
- كلاس سورس جديد `Ui102View` (~290 سطر Java) بيبني فعليًا:
  bg/bgStroke (GradientDrawable)، dp، lp، toast، tv (TextView بخط
  bold شرطي وجاذبية 0x800003)، وبطاقة sheet كاملة (Dialog بلا
  AlertDialog: جذر أبيض بزوايا علوية، عنوان، محتوى ScrollView،
  زرا تأكيد/إلغاء صفًا/عمودًا حسب الأعلام، تعتيم 0.67/0.8،
  انزلاق 500ms) ومستمع أزرارها (تأكيد «جاري التسجيل…»/إلغاء/قفل).
- Ui102.smali نزل من 955 إلى 224 سطر: أجسام bg(23) وbgStroke(15)
  وdp(25) وlp(9) وsheet(670) وtoast(13) وtv(30) وonCancel(14)
  وonClick(73) اتحذفت وبقت غلافات تمرير بنفس التواقيع؛ sheet/tv
  بيمرروا Typefaces.bold() وسيطًا أخيرًا زي 18423. الحقول والمنشئ
  وnoop فضلوا. تكافؤ سطر بسطر، صفر تغيير مرئي مقصود، بطاقة الدعم
  زي ما هي، الممنوعات والخريطة ما اتلمسوش.

## CI
- كوميت cb6ee613e48b6b827958ad6a0c2b738a42acf28c، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53112818755
  أخضر كله بما فيه Ui102ViewTest الجديد (أعلام sheet ومقاسات
  الوضع العادي/المضغوط وتواقيع الدوال)، artifact ‏18389954844.

## بوابة Revyl — الحساب الرئيسي
- build `18424-source-main` (22fd3e04-a5d6-46e2-a6c5-d7ebbf1c146f)،
  Pixel 7/Android 14، جلسة 598a2ee9-6526-4d6f-a51a-b2d1e60289b3
  اتقفلت (لا جلسات نشطة). لقطات محاكي سحابي مش جهاز طارق، بيانات
  تجربة فقط، في ../revyl-18424-main-2027-01-01/ (REPORT.md):
  إقلاع/دخول/شيفت ToGo Test ‏0 من 2/مطوية/دعم/إنستاباي/تأجيل/
  بطاقة تأكيد/رجوع، وبطاقة «بدء استراحة» (sheet المنقولة) ظهرت
  بعنوانها وزرها وإلغائها بلا بدء استراحة فعلي. القرار ما اتنفذش.
- اللوج 21,600 سطر: صفر FATAL/VerifyError/NoSuchMethodError/
  ClassCastException/AndroidRuntime.

## قياس النسبة
- smali dev/togo: 912 ملف، 398,632 سطر (نزل 731 عن 18423)،
  6,444 method. سورس Java المستهلك ~1,325 سطر (~0.33% من أسطر
  smali). النسبة الكاملة لسه بعيدة جدًا؛ مكملين وحدات كاملة.
- لسه smali: الشاشات والمنطق تقريبًا كلهم. لا نشر، القناة 18419.
