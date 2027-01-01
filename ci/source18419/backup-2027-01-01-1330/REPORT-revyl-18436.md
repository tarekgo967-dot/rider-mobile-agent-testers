# بوابة Revyl — 18436 — الحساب الرئيسي — 2027-01-01

لقطات محاكي Revyl السحابي الحقيقي (Pixel 7 / Android 14)، مش جهاز طارق
ومش harness. حساب Revyl الرئيسي tarek.abdeljalil94@gmail.com بمجلد
الاعتماد revyl-main-auth. شيفت ToGo Test فقط وأوردرات تجربة فقط
(عميل تجربة 18420-2)، لا شركة حقيقية، لا نشر،
ولا قرار تأجيل/إلغاء اتنفذ، ولا بدء استراحة اتنفذ.

- APK: rider-18436-signed.apk — 79,941,657 بايت — sha256
  `108f1b6733d8cb533b9d92efa330b99495aa74b629c7343b9a903c8f0d256370`
  (متحقق محليًا قبل الرفع، توقيع v2+v3 نفس المفتاح).
- build `18436-source-main-b`
  (`9df03227-6bec-460e-b10d-b98ef34145e2`)، جلسة
  `1d300ddb-1e9e-4981-8f1a-c25e50c810f0` اتقفلت بـ stop --wait،
  و`device list` بعدها: No active device sessions.
- المسار كامل بلقطات 01–18: إقلاع، صفحة دخول، دخول بحساب اختبار
  الرايدر المحفوظ (كلمة السر لم تُعرض) — وده بيمرّن SessionSource
  المنقولة (حفظ/قراءة الجلسة والكوكي وJWT) — ثم شيفت تجريبي
  وأوردرات تجربة محمّلة (عميل تجربة 18420-2، 180 ج.م) وده بيمرّن
  DataApiSource وPostgrestSource المنقولتين (state/call/fetchZones/
  fetchProgressDone)، مطوية مفتوحة، بطاقة دعم بشكلها الأصلي،
  إنستاباي (بطاقة حساب+نسخ+«إرسال إلى الدعم» بلا صورة+رجوع)،
  إلغاء بلا تنفيذ، تأجيل اتملى وبطاقة تأكيد ورجوع بنفس القيم
  (زر تأكيد القرار لم يُضغط)، استراحة بلا بدء، قائمة تنقل بلا أي
  تغيير في شكلها، الملف الشخصي اتفتح بصريًا مرتين ورجوع بسهم ›
  كل مرة.
- اللوج المحفوظ 58,000 سطر (جزئي، logs timeout): صفر FATAL
  EXCEPTION، صفر VerifyError، صفر NoSuchMethodError، صفر
  ClassCastException، صفر AndroidRuntime. سطور المنقول في اللوج:
  orders-fetch state ok=true code=OK bytes=16930 (DataApiSource.state)
  وprogress done=0 source=leader_v2_state
  (PostgrestSource.fetchProgressDone) وsession-identity
  status=session بعد signin-ok (SessionSource).
- حدود: المنقول أربع وحدات شبكة/جلسة/تحديث بلا واجهة؛ اللي اتمرّن
  حيًا Session save/read وDataApi.state وPostgrest state/call/
  fetchZones/fetchProgressDone وتحميل الأوردرات. كتابات DataApi
  (claimSupport/deliver/setWorking/shiftAck/shiftEnd/shiftStart/
  stopArrive/warehouseReceive/dayOpenIfNeeded/courierState/rpc)
  وكتابات Postgrest (leaderActionWrite/mutateRpc/riderPost/rpc/
  setWorking/shiftEnd/table) وUpdateParts كلها
  (download/fetch/assemble) ما اتنفذتش في البوابة (لا قرار ولا
  كتابة ولا تحديث)، تكافؤها من قراءة smali سطر بسطر واختبار
  واجهة/مساعدات CI بس. لا تجربة ملاحة/تسليم/مشاركة/إرسال
  إنستاباي بصورة/تنفيذ قرار/بدء استراحة، ولا مقارنة بصرية بجهاز
  طارق أو 498.
