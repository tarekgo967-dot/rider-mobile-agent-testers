# 18422 — توصيل قواعد سورس classes5 المكافئة فقط — 2027-01-01

لا نشر بلا كلمة طارق. القناة لسه 18419 (ما اتنشرش ولا اترفع حاجة لقناة
التحديث من هنا). لا ادعاء 100% — تجربة طارق على جهازه تقفل.
الشغل فوق 18421 (tree121) في tree122، والباتش في patch122.py.
الملفات اللي اتغيرت عن tree121 ستة بس: apktool.yml وBuildConfig و
MapSheet وSupportSheet وSupportPage وInstapay102.

## النسخة
- versionCode 18422 في apktool.yml، وBuildConfig.VERSION_CODE بقى
  0x47f6=18422 (كان 0x47f4=18420 في tree121، اتصحح).
- بناء apktool 2.12.1، توقيع v2+v3 متحقق (uber-apk-signer، نفس مفتاح
  18421)، HarnessOrders.enabled=false (const/4 v0, 0x0).
- الحجم 79,929,369 بايت، sha256
  `d9da530c9b411bc92426c289a3ccbaca11c6a7ea4f70dd3c70e34fc186bdb5cf`
  (`rider-18422-signed.apk` في المجلد ده).
- classes5.dex نفسه بتاع 18420/18421 بلا تغيير (sha256 e4cc752e…)؛
  الجديد نداءات/قراءات smali له.
- فحص المراجع: 22 موقع نداء/قراءة لـsource18419 (8 قديمة من
  18420/18421 + 14 جديدة هنا)، وكل الأسماء الـ14 معرّفة في
  classes5.dex (اتفحصت من جداول field/method في الـdex نفسه، وقيم
  الثوابت من static_values: DET_CAP_FRACTION=0.92، INVOICE_WEIGHT=1.3،
  PREVIEW_MAX_HEIGHT_DP=170، PREVIEW_ADJUST_VIEW_BOUNDS=true)،
  صفر مرجع ميت.

## اللي اتوصل من السورس وحذف smali المقابل (تكافؤ مثبت من الكود)
1. `FoldedCardRules.paymentTitle` مرتين في MapSheet (صف الدفع في
   factSwap498 وبناء المطوية): اتحذفت 3 literals «الدفع» (العنوان
   ومفتاح التبديل بقى نفس قيمة النداء). النص ثابت «الدفع» في السورس
   والـsmali، تكافؤ حرفي.
2. `FoldedCardRules.detHeight` مرتين بدل Math.min:
   - `setDetCap`: الحارس `measured>0` باقي، فـmin(cap,measured) =
     min(cap,max(0,measured)) بالضبط.
   - `applyNavCap`: القيمة التانية >= dp(80) > 0 ببنائها (Math.max)،
     فـmin(cap92,v) = min(cap92,max(0,v)) بالضبط.
3. `FoldedCardRules.DET_CAP_FRACTION` (sget) مرتين بدل const 0.92f
   (applyNavCap وonMeasure).
4. `FoldedCardRules.INVOICE_WEIGHT` (sget) مرتين بدل const 1.3f
   (factSwap498 وبناء المطوية).
5. `SupportInstapayRules.PREVIEW_MAX_HEIGHT_DP` و
   `PREVIEW_ADJUST_VIEW_BOUNDS` (sget) في Instapay102 بدل 170/true.
6. `SupportInstapayRules.instapaySendEnabled` مرتين: false عند بناء زر
   الإرسال (لا صورة بعد) وtrue في processBitmap بعد تحميل الصورة.
   الدالة هوية (return imageLoaded) فالتكافؤ تام.
7. `DecideRules.CUSTODY_TEXT` (sget-object) في خانتي العهدة
   (SupportSheet وSupportPage) بدل literal مطابق حرفيًا.
8. `DecideRules.CONFIRM_FOOTER` (sget-object) في بطاقة تأكيد القرار
   بدل literal الفوتر؛ الناتج «\n»+الفوتر زي ما كان بالضبط.

## بوابة Revyl الكاملة — الحساب الرئيسي
- tarek.abdeljalil94@gmail.com، build `18422-source-main`
  (6463f593-b0fb-4f34-b3a7-63589fa7960e)، Pixel 7 / Android 14،
  جلسة `925db52b-a888-4f1b-a56d-7d2e9fa68b93` واتقفلت بعد التجربة
  (device list: لا جلسات نشطة). دقائق الحساب بعد الجلسة ما اتقاستش.
- اللقطات حقيقية من محاكي Revyl السحابي، مش جهاز طارق، وبيانات
  تجربة فقط، في `../revyl-18422-main-2027-01-01/`:
  1. إقلاع وتنزيل خريطة ثم واجهة دخول (01-boot، 02-login).
  2. دخول بحساب اختبار الرايدر، شيفت ToGo Test القائم لسه مفتوح
     0 من 2 بأوردرات TEST-18420-1/2، GPS على أكتوبر (03-after-login).
  3. المطوية مفتوحة: عميل تجربة 18420-2، 15 دقيقة · 4.9 كم، فاتورة
     TEST-18420-2 كاملة أعرض من خانة الدفع، عنوان «الدفع» والدفع
     180 ج.م، مشاركة ودعم، قبل التسليم الافتراضية بلا null
     (04-folded-open) — مسارات paymentTitle/INVOICE_WEIGHT/
     DET_CAP_FRACTION/detHeight الجديدة.
  4. بطاقة الدعم بشكلها الأصلي (05-support)، ثم إنستاباي: اسم الحساب
     الاحتياطي ظاهر، خانة معاينة الصورة بحجمها الطبيعي، وزر الإرسال
     معطل بلا صورة (06-instapay) — مسارات PREVIEW/instapaySendEnabled.
  5. نموذج تأجيل: نص العهدة ظاهر (07-postpone-form)، سبب صالح +
     عهدة مؤكدة + تاريخ 2027-01-02 فعّل المراجعة (08-postpone-filled)
     — مسار CUSTODY_TEXT.
  6. بطاقة «تأكيد قرارك» بتفاصيل الأوردر كاملة وبلا null وبسطر الفوتر
     «تغيير القرار بعد حفظه من الإدارة فقط.» (09-confirm-card)
     — مسار CONFIRM_FOOTER. ورجوع رجّع النموذج مملي (10-back-form).
     القرار نفسه ما اتنفذش، الأوردرات لسه على الشيفت.
  7. اللوج (51,196 سطر؛ أمر اللوج فضل يتدفق فاتوقف بعد جمعها):
     صفر FATAL EXCEPTION/VerifyError/NoSuchMethodError/
     ClassCastException/AndroidRuntime.

## حدود صريحة — إيه لسه smali وليه
- رسم الواجهات كلها لسه smali؛ المنقول المستهلك قواعد/ثوابت بنداءات.
- `FoldedCardRules.factTextSp` ما اتوصلتش (ممنوع كما هي): درجاتها
  مختلفة عن MapSheet.fact الحالية، توصيلها تغيير مرئي غير معتمد.
- `FoldedCardRules.noteOrDefault` ما اتوصلتش: المطوية readyBox
  ببوليتس وكاش شرطي مختلف عن نصها، توصيلها تغيير شكل.
- `DecideRules.orderRef` ما اتوصلتش لعدم التكافؤ على الحواف: الـsmali
  في MainActivity$startMap$7 بيقبل فاتورة/مرجع غير فاضي و!= "null"
  بحساسية حالة وبلا trim، والسورس clean (trim + "null" بأي حالة)،
  ففاتورة مسافات أو "NULL" أو " INV-1 " هتطلع مختلفة مرئيًا.
  محتاجة اعتماد طارق لسلوك clean هنا أو تعديل السورس يطابق الـsmali.
- `DecideRules.confirmCardText` ما اتوصلتش لعدم التكافؤ: البطاقة
  الحالية مبنية من orderDetails118 جاهزة (فيها مبنى/شقة ملزوقين في
  العنوان، ورقم العميل بيتحذف لو فاضي، والتاريخ بيظهر حتى في
  الإلغاء لو موجود)، والسورس بيبني من حقول منفصلة (شرطة بدل حذف
  الرقم، تاريخ للتأجيل بس، بلا مبنى/شقة). توصيلها تغيير محتوى.
- مواقع ما اتوصلتش عمدًا لاختلاف المعنى: تعطيل زر إنستاباي أثناء
  الإرسال وإعادة تفعيله بعد فشل (الصورة محملة في الحالتين، مش
  instapaySendEnabled)، ووزن 1.0f في rowWeight91 (عام لكل الخانات
  مش PAYMENT_WEIGHT بس)، وفوتر Home103.confirm (تأكيد تسليم جزئي
  مش قرار تأجيل/إلغاء)، وliterals «الدفع» في OrderCard/MainActivity
  (مش عنوان مطوية)، وsnapToLineBoundary في onMeasure (مش detHeight).
- تنفيذ قرار التأجيل نفسه ما اتعملش؛ المثبت بوابة النموذج وبطاقة
  التأكيد والرجوع.
- لا نشر حصل، والقناة لسه 18419.
