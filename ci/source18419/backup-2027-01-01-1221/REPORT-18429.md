# 18429 — نقل AboutPage وAssignments كاملتين إلى سورس Java مترجم — 2027-01-01

لا نشر بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18428 (tree128) في tree129، patch129.py.

## النسخة
- versionCode 18429، BuildConfig 0x47fd متطابق، توقيع v2+v3 نفس
  المفتاح، HarnessOrders=false.
- الحجم 79,949,849 بايت، sha256
  `10f01bcdfa1afdb46d7b88f5f7170735344f88e02623e562cb95d2e3a027c762`.
- classes5.dex من CI: 78,120 بايت، sha256
  `00bdef0c308051eeda13b94de54dab9923eb9cb6cc2cb63c2096d2cc7a20d20d`،
  28 كلاس source18419 معرف، صفر تكرار.
- مراجع source18419 في smali: 333 موقع، صفر غير محلول.

## اللي اتنقل
- `AboutView` (366 سطر Java): وحدة AboutPage كلها — constructor/
  build/header/updateRow/tourRow/shareRow/shareApp/section/credits/
  appInfo/applyInsetsNow/open/close/setVersion/setUpdateStatus
  والـgetters/setters. AboutPage في smali بقت غلافًا رفيعًا (13 سطرًا)
  يرث AboutView، واتحذفت ملفات AboutPage$$ExternalSyntheticLambda0-4
  الخمسة (180 سطرًا) لأن مرجعها الوحيد كان جسم AboutPage القديم.
- `AssignmentsView` (325 سطر Java): وحدة Assignments كلها —
  parse/parseDetailed/parseAdmin/stateOf/minorUnits/minorValue/
  courierFeeOf/part498/shortRef/deliveryDateOf/invoiceNoOf/
  applyDeliveryDate/applyInvoiceNo/applyAdminNote91/pushInvoice،
  أجسام smali غلافات بس (2,037 -> 162 سطرًا) والحقول الستاتيك
  pending* وINSTANCE وResult في smali زي ما هي.
- تكافؤ سطر بسطر، صفر تغيير مرئي مقصود. الممنوعات (قائمة التنقل/
  الكبسولة/الإشعارات/الرفريش) والخريطة وبطاقة الدعم لم تُلمس،
  وSupportSheet وAccountPage اتسابوا لنسخة تالية. لا توصيل لأي
  factTextSp/noteOrDefault/orderRef/confirmCardText.

## CI
- كوميت 9ee3d2f9852d79db2cf51ea41456cccdbbda2b73، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53118183354
  أخضر بما فيه Units18429Test (20 حالة: shortRef بفروعها وتوقيعات
  AssignmentsView وواجهة AboutView)، artifact 18391639876.

## بوابة Revyl — الحساب الرئيسي
- build `18429-source-main`، Pixel 7/Android 14، جلسة اتقفلت ولا
  جلسات نشطة. لقطات محاكي حقيقية في ../revyl-18429-main-2027-01-01/:
  إقلاع/دخول/شيفت ToGo Test 0 من 2 (تحميل الأوردرات عبر Assignments
  المنقولة)/مطوية/دعم/إنستاباي (بطاقة حساب+نسخ+إرسال معطل بلا صورة+
  رجوع)/إلغاء بلا تنفيذ/تأجيل/بطاقة تأكيد/رجوع/استراحة بلا بدء.
  لا قرار اتنفذ.
- اللوج المحفوظ 31,800 سطر (أمر logs timeout عند 45 ثانية فالفحص
  على الجزئي): صفر FATAL/VerifyError/NoSuchMethodError/
  ClassCastException/AndroidRuntime.
- حد صريح: صفحة «عن التطبيق» لم تُفتح في البوابة (مسارها من قائمة
  التنقل الممنوعة والبوابة زي 18428)؛ فتحها بصريًا مطلوب قبل أي نشر.

## قياس النسبة
- smali dev/togo: 907 ملفات، 387,389 سطرًا (نزل 4,374 عن 18428؛
  تراكمي 11,998 عن 18422)، 6,399 method.
- سورس Java المستهلك ~4,400 سطر (~1.1% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين حتت أكبر. لا نشر، القناة 18419.
