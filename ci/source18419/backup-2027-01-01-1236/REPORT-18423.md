# 18423 — نقل رسم زر Ui102.button إلى سورس Java مترجم — 2027-01-01

لا نشر بلا كلمة طارق. القناة لسه 18419. لا ادعاء 100% — تجربة طارق
على جهازه تقفل، والنسبة الكاملة لسه بعيدة (قياس تحت).
الشغل فوق 18422 (tree122) في tree123، والباتش في patch123.py.
الملفات المتغيرة عن tree122 أربعة بس: apktool.yml وBuildConfig و
Ui102.smali وunknown/classes5.dex (غير مخرجات build/).

## النسخة
- versionCode 18423 في apktool.yml، وBuildConfig.VERSION_CODE
  0x47f7=18423، متطابقين.
- بناء apktool 2.12.1، توقيع v2+v3 متحقق (uber-apk-signer، نفس مفتاح
  18422، بصمة 845d656b…)، HarnessOrders.enabled=false.
- الحجم 79,929,369 بايت، sha256
  `8a53c10fdcd5d6d4e042a8430ba96de8d3392d3ba85ce5ca26594797c82dc53b`
  (`rider-18423-signed.apk` في المجلد ده).
- classes5.dex جديد من CI: 7,788 بايت، sha256
  `c5c242a4c91c3a5fae73b431decf807b79d4fa501dcee9dbedb31dca82ebcae1`،
  فيه FoldedCardRules/SupportInstapayRules/DecideRules(+Decision)/
  UiButtonView بس، صفر تكرار مع classes3/classes4.
- فحص المراجع من جداول field/method في الـdex نفسه: 23 موقع
  نداء/قراءة لـsource18419 (22 قديمة + نداء UiButtonView.button
  الجديد)، صفر مرجع غير محلول/ميت.

## اللي اتنقل بالضبط وإيه اتحذف من smali
- كلاس سورس جديد `dev.togo.rider.source18419.UiButtonView` في
  `../source-transfer-18419-2027-01-01/src/dev/togo/rider/source18419/`
  بيبني الزر فعليًا بـAndroid APIs: إنشاء TextView، setText،
  setTextSize(sp)، setTextColor، setTypeface(bold)، setGravity(0x11)،
  خلفية GradientDrawable (shape 0، لون، زاوية dp(cornerDp))،
  setMinHeight(dp(minHeightDp))، حشوة dp(16)/0/dp(16)/0،
  setClickable(true)، setFocusable(true). وحساب dp نفسه
  `(int)(value*density+0.5f)` منقول معاه.
- اتحذف جسم `Ui102.button` في smali كله (55 سطر رسم) وبقى غلاف
  31 سطر: نفس التوقيع اللي 15 موقع نداء بيستخدموه (دعم/إنستاباي/
  بطاقة تأكيد/استراحة/حذف/إقلاع)، بيجيب `Typefaces.INSTANCE.bold()`
  زي ما الجسم القديم كان بيجيبه بالضبط ويمرره وسيطًا أخيرًا لأن
  Typefaces كلاس تطبيق مش في android.jar، ويمرر باقي الوسائط بلا
  أي تغيير ترتيب أو قيمة. تكافؤ سطر بسطر، صفر تغيير مرئي مقصود؛
  بطاقة الدعم زي ما هي، والممنوعات والخريطة ما اتلمسوش.
- حدود 18422 الصريحة لسه قائمة: factTextSp وnoteOrDefault وorderRef
  وconfirmCardText ما اتوصلوش كما هم (تغيير مرئي/محتوى).

## CI
- كوميت `581ff4f3bd94daa864f10325f4a3e99a593bbe9d` على
  tarekgo967-dot/rider-mobile-agent-testers (عام، بلا أسرار).
- تشغيل https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53111674671
  أخضر كله: javac ضد android.jar، Source18419Test، ShareHelperTest،
  BreakHelperTest، UiButtonViewTest الجديد (ثوابت 0x11/dp16/shape0،
  حساب dpPx بكثافات منها Pixel 7 ‏2.625، توقيع button بالانعكاس)،
  d8، رفع artifact ‏18389743739 اللي جه منه classes5.dex.

## بوابة Revyl الكاملة — الحساب الرئيسي
- tarek.abdeljalil94@gmail.com، build `18423-source-main`
  (f7862cd7-8b7c-4001-8617-15c1baa124d0)، Pixel 7 / Android 14،
  جلسة `5be71f24-2093-4fa0-aa48-17fba14020db` واتقفلت بعد التجربة
  (device list: لا جلسات نشطة).
- اللقطات حقيقية من محاكي Revyl السحابي، مش جهاز طارق، وبيانات
  تجربة فقط، في `../revyl-18423-main-2027-01-01/` (تقريرها REPORT.md):
  إقلاع وتنزيل خريطة ودخول، شيفت ToGo Test القائم 0 من 2 بأوردرات
  TEST-18420-1/2 وGPS أكتوبر، مطوية مفتوحة كاملة، بطاقة دعم بأزرارها
  الخمسة، إنستاباي (زرا تصوير/تحميل، إرسال معطل بلا صورة، رجوع)،
  نموذج تأجيل مملي، بطاقة «تأكيد قرارك» كاملة بلا null، رجوع رجّع
  النموذج مملي. القرار ما اتنفذش. أزرار الدعم وإنستاباي والتأكيد
  كلها مبنية من UiButtonView المنقول ومرسومة بنفس الشكل.
- اللوج 32,419 سطر (أمر اللوج فضل يتدفق فاتوقف بعد جمعها):
  صفر FATAL EXCEPTION/VerifyError/NoSuchMethodError/
  ClassCastException/AndroidRuntime.

## قياس نسبة السورس بالدليل
- smali التطبيق (dev/togo بس): 912 ملف، 399,363 سطر، 6,444 method
  في tree123 (كانت 399,387 سطر في 18422؛ صافي حذف 24 سطر هنا).
- سورس Java المترجم المستهلك فعليًا: 1,035 سطر في 8 ملفات
  (helper ‏788: Share/Break/Eta، وsource18419 ‏247: القواعد الثلاثة
  + UiButtonView ‏64). بالنسبة لأسطر smali دي ~0.26% بس؛ وبأي قياس
  النسبة الكاملة لسه بعيدة جدًا، فلا ادعاء قرب 100%.
- لسه smali: كل الشاشات والمنطق تقريبًا (MapSheet/SupportSheet/
  MainActivity/HomeOverlay/Instapay102/Home103/Ui102.sheet وtv وbg
  وباقي Ui102). الخطوة التالية 18424+ بأكبر حتت آمنة مكافئة.
- لا نشر حصل، والقناة لسه 18419.
