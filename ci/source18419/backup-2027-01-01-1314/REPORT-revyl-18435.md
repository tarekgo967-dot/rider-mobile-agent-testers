# بوابة Revyl — 18435 — الحساب الرئيسي — 2027-01-01

لقطات محاكي Revyl السحابي الحقيقي (Pixel 7 / Android 14)، مش جهاز طارق
ومش harness. حساب Revyl الرئيسي tarek.abdeljalil94@gmail.com بمجلد
الاعتماد revyl-main-auth. شيفت ToGo Test فقط وأوردرات تجربة فقط
(عميل تجربة 18420-1/18420-2)، لا شركة حقيقية، لا نشر،
ولا قرار تأجيل/إلغاء اتنفذ، ولا بدء استراحة اتنفذ.

- APK: rider-18435-signed.apk — 79,941,657 بايت — sha256
  `bbf3603b74d86fd8b40096a51ee84a3ac66dad628b67dd187349023d83ecaa73`
  (متحقق محليًا قبل الرفع، توقيع v2+v3 نفس المفتاح).
- build `18435-source-main-b`
  (`3e657f7e-31f7-467b-a2a3-1a0b4774895b`)، جلسة
  `38fdbaf1-c46e-4d93-9c67-c2388dba840b` اتقفلت بـ stop --wait،
  و`device list` بعدها: No active device sessions.
- المسار كامل بلقطات 01–18: إقلاع، صفحة دخول، دخول بحساب اختبار
  الرايدر المحفوظ (كلمة السر لم تُعرض) — وده بيمرّن AuthSource
  المنقولة: signIn بالهاتف، محاولة legacy اترفضت ثم phone-plain
  نجحت (signin-ok في اللوج)، وحفظ الكوكي وJWT من get-session —
  ثم شيفت تجريبي وأوردرات تجربة محمّلة (عميل تجربة 18420-2،
  180 ج.م) وده بيمرّن GatewaySource المنقولة (state/post)، مطوية
  مفتوحة، بطاقة دعم بشكلها الأصلي، إنستاباي (بطاقة حساب+نسخ+
  «إرسال إلى الدعم» بلا صورة+رجوع)، إلغاء بلا تنفيذ، تأجيل اتملى
  وبطاقة تأكيد ورجوع بنفس القيم (زر تأكيد القرار لم يُضغط)،
  استراحة بلا بدء، قائمة تنقل بلا أي تغيير في شكلها، الملف
  الشخصي اتفتح بصريًا مرتين ورجوع بسهم › كل مرة.
- اللوج المحفوظ 63,123 سطر (جزئي، logs timeout): صفر FATAL
  EXCEPTION، صفر VerifyError، صفر NoSuchMethodError، صفر
  ClassCastException، صفر AndroidRuntime. سطور المنقول في اللوج:
  signin-ok وsignin-jwt source=get-session وauth-get-session
  http=200 وsession-identity status=session.
- حدود: المنقول وحدتين شبكة/دخول بلا واجهة؛ اللي اتمرّن حيًا
  signIn/attempt/jwtFromSession/sessionAnswer/readIdentity و
  state/post وتحميل الأوردرات. mutate/mutateRpc/rpc/table/
  setProfile/setWorking/shiftEnd/leaderActionWrite/riderPost و
  updateUser/rebuildCookie ما اتنفذتش في البوابة (لا قرار ولا
  كتابة)، تكافؤها من قراءة smali سطر بسطر واختبار واجهة CI بس.
  لا تجربة ملاحة/تسليم/مشاركة/إرسال إنستاباي بصورة/تنفيذ قرار/
  بدء استراحة، ولا مقارنة بصرية بجهاز طارق أو 498.
