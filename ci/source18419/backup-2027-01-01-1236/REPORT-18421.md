# 18421 — توصيل باقي وحدات سورس classes5 بنداءات حقيقية — 2027-01-01

لا نشر بلا كلمة طارق. القناة لسه 18419. لا ادعاء 100% — تجربة طارق على جهازه تقفل.
الشغل فوق 18420 (tree120) في tree121، والباتش في patch121.py.

## النسخة
- versionCode 18421، بناء apktool 2.12.1، توقيع v2+v3 متحقق (uber-apk-signer)،
  HarnessOrders.enabled=false.
- الحجم 79,929,369 بايت، sha256
  `8a4183892dcacfdf9936f456022e4ed080904d17bc0eef02b821816432dbe33a`
  (`rider-18421-signed.apk` في المجلد ده).
- classes5.dex نفسه بتاع 18420 (sha256 e4cc752e…) بلا تغيير؛ الجديد نداءات smali له.
- فحص المراجع: كل نداء جديد اسمه موجود في classes5.dex (reasonValid/canReview/
  postponeDateValid/accountName/clean)، صفر مرجع لطريقة مش موجودة.

## اللي اتوصل من السورس وحذف smali المقابل (اتجاه واحد)
1. `SupportInstapayRules.reasonValid` في TextWatcher نموذج السبب
   (`SupportSheet$showReason$1.afterTextChanged`): اتحذف trim + length>=5.
2. `SupportInstapayRules.reasonValid` في حارس الإرسال
   (`SupportSheet$showReason$send$1.invoke`): اتحذف مقارنة length<5.
3. `DecideRules.canReview(reason, custody)` في نفس invoke: اتحذف فرع العهدة لوحدها؛
   القرار ما يعديش بلا سبب صالح وعهدة مؤكدة معًا.
4. `DecideRules.postponeDateValid` في نفس invoke: اتحذف regex الصيغة بس؛
   التاريخ لازم صالح فعليًا في التقويم (2027-02-31 مرفوض).
5. `SupportInstapayRules.accountName` في `Home103.show` (إنستاباي): اتحذف احتياطي
   null بس؛ الفاضي/«null» بقى يطلع الاحتياطي من السورس بدل خانة فاضية.
6. `FoldedCardRules.clean` في `MapSheet.blank498` (فحص ملاحظة الإدارة في المطوية):
   اتحذف trim + equalsIgnoreCase("null")؛ الملاحظة الفاضية/«null» تروح للافتراضية.
   (ده فوق نداء clean بتاع 18420 في بطاقة تأكيد القرار، لسه موجود.)

## بوابة Revyl الكاملة — الحساب الرئيسي
- tarek.abdeljalil94@gmail.com (942 دقيقة أندرويد متبقية قبل الجلسة)،
  build `18421-source-main`، Pixel 7 / Android 14،
  جلسة `54e2e5f2-f7de-4b71-b87b-92a5757dea97` واتقفلت بعد التجربة.
- اللقطات حقيقية من محاكي Revyl السحابي، مش جهاز طارق، وبيانات تجربة فقط،
  في `../revyl-18421-main-2027-01-01/`:
  1. إقلاع وتنزيل خريطة ثم واجهة دخول (01-boot، 02-login).
  2. دخول بحساب اختبار الرايدر، شيفت ToGo Test القائم من بوابة 18420 لسه مفتوح
     0 من 2 بأوردرات TEST-18420-1/2، GPS على أكتوبر (03-after-login).
  3. المطوية مفتوحة: عميل تجربة 18420-2، 8 دقائق · 2.6 كم، فاتورة كاملة،
     الدفع 180 ج.م، مشاركة ودعم، قبل التسليم الافتراضية بلا null (04-folded-open)
     — مسار clean/blank498 الجديد.
  4. بطاقة الدعم بشكلها الأصلي (05-support)، ثم إنستاباي: اسم الحساب ظاهر
     «حساب بنكي باسم طارق عبد الجليل» من احتياطي السورس (06-instapay)
     — مسار accountName الجديد، والإرسال معطل بلا صورة.
  5. نموذج تأجيل: سبب قصير «abc» زر المراجعة معطل (08-reason-short)،
     سبب صالح فعّله (09-reason-valid) — reasonValid في المسارين.
  6. سبب صالح بلا تأكيد عهدة: المراجعة ما عدّتش وفضل النموذج (10-custody-toast؛
     التوست نفسه ما اتلقطش في اللقطة لتوقيته، الثابت بقاء النموذج) — canReview.
  7. عهدة مؤكدة + تاريخ 2027-02-31: اترفض وفضل النموذج (11-bad-date)
     — postponeDateValid، والregex القديم كان هيعديه.
  8. تاريخ صالح 2027-01-02: بطاقة «تأكيد قرارك» في قالبنا الخاص بتفاصيل
     الأوردر كاملة وبلا null (12-confirm-card)، ورجوع رجّع النموذج مملي
     (13-back-form). القرار نفسه ما اتنفذش، الأوردرات لسه على الشيفت.
  9. اللوج الكامل (67,269 سطر): صفر FATAL/VerifyError/NoSuchMethodError/
     ClassCastException/AndroidRuntime.

## حدود صريحة — إيه لسه smali
- رسم الواجهات كلها لسه smali (MapSheet/SupportSheet/Home103/Instapay102)؛
  المنقول المستهلك فعليًا قواعد منطقية بنداءات، لا شاشات.
- `FoldedCardRules.factTextSp` ما اتوصلتش عمدًا: درجاتها في السورس
  (12sp لحد 12 حرف، 10.5 لحد 15) مختلفة عن smali الحالي في MapSheet.fact
  (12sp لحد 15، 10.5 لحد 18)، وتوصيلها هيصغّر خط الفاتورة الطويلة تغييرًا
  مرئيًا غير معتمد. لازم السورس يتصلح يطابق smali الأول أو طارق يعتمد الدرجات.
- `FoldedCardRules.noteOrDefault/paymentTitle/detHeight` و
  `SupportInstapayRules.instapaySendEnabled/PREVIEW` و
  `DecideRules.orderRef/confirmCardText` لسه غير موصلة؛ المطوية بتستخدم
  readyBox ببوليتس وكاش شرطي مختلف عن نص noteOrDefault، فتوصيلها تغيير شكل.
- اسم حساب إنستاباي الاحتياطي من السورس («حساب بنكي باسم…») مختلف عن نص
  smali القديم («الحساب باسم…») اللي كان بيظهر عند null بس؛ عند اسم فاضي
  القديم كان بيطلع خانة فاضية. ده تغيير مرئي مقصود من قاعدة السورس،
  وطارق يحسمه في تجربته.
- تنفيذ قرار التأجيل نفسه ما اتعملش (اتثبت في 18419)؛ المثبت هنا بوابات
  السبب/العهدة/التاريخ وبطاقة التأكيد.
- لا نشر حصل، والقناة لسه 18419.
