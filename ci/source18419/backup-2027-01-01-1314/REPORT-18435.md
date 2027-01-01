# 18435 — نقل GatewayClient وAuthClient كاملتين إلى سورس Java مترجم — 2027-01-01

لا نشر نهائيًا بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18434 (tree134) في tree135، patch135.py.

## النسخة
- versionCode 18435، BuildConfig 0x4803 متطابق، توقيع v2+v3 نفس
  المفتاح، HarnessOrders.enabled()=false.
- الحجم 79,941,657 بايت، sha256
  `bbf3603b74d86fd8b40096a51ee84a3ac66dad628b67dd187349023d83ecaa73`.
- classes5.dex من CI (artifact 18396569718 اتنزّل عبر gh.py download
  واتفك محليًا): 196,168 بايت، sha256
  `a27da48d80109d83970b2a6bf74f41407bd5806bdc0ec2923adbfa353dbd1c1e`،
  93 كلاس source18419 معرف (منهم GatewaySource وAuthSource
  الجداد)، صفر تكرار، وبصمته جوه الـAPK مطابقة.
- مراجع source18419 في smali: 363 موقع، صفر غير محلول.

## اللي اتنقل
- `GatewaySource` (571 سطر Java): وحدة GatewayClient كلها —
  constructor (مهل 10/30/45 ثانية ومجموعات READS و
  LEADER_READ_KINDS وWRITES بنفس القيم) وisoUtc وpost (حد
  RESPONSE_LIMIT وPT413 وINVALID_RESPONSE وOFFLINE ورسائل
  اللوج) وleaderActionWrite وmutate وmutateRpc (رفض read-kind
  على الكتابة وRPC_DENIED) وriderPost وrpc (رفض not-a-read
  وتغليف rows ولوج gateway-rpc-ok) وsetProfile وsetWorking و
  shiftEnd وstate (manifest وsnapshot inline وأقسام value وrows
  بصفحات 100 وSTATE_* كلها ونسخ المفاتيح inline وحارس role)
  وtable. GatewayClient في smali بقت غلافًا رفيعًا (88 سطرًا،
  من 4,175) يرث GatewaySource وبيحتفظ بـCompanion وclinit و
  rpc$default وtable$default الأصلية حرفيًا، وBASE/ORIGIN
  موروثة بنفس القيم. Companion وAnswer باقيتين smali زي ما هما.
- `AuthSource` (468 سطر Java): وحدة AuthClient كلها —
  constructor (مهل 15/20 ثانية) وattempt (sign-in/email وحفظ
  الاسم/الصورة والجلسة والكوكي وJWT من set-auth-jwt ثم
  get-session ثم token endpoint) وidentityFromSession و
  jwtFromCookie وjwtFromSession وsessionAnswer (401/403 =
  __refused__) وreadIdentity (missing/stored/refused/session
  وحفظ الاسم/الهاتف/الصورة) وrebuildCookie وrefreshIdentity و
  refreshJwt وsignIn (هاتف/إيميل وlegacySuffix ثم إعادة
  phone-plain عند INVALID_EMAIL_OR_PASSWORD) وupdateUser
  بسلوكها الأصلي حرفيًا كما هو في smali (بتكمل بس لو الكوكي
  موجودة وفاضية) من غير أي «تصليح» من عندنا. AuthClient في
  smali بقت غلافًا رفيعًا (30 سطرًا، من 3,208) يرث AuthSource
  وبيحتفظ بـCompanion وclinit، وAUTH_URL موروثة بنفس القيمة.
  Companion وResult وIdentity باقية smali زي ما هي.
- تكافؤ سطر بسطر، صفر تغيير مرئي مقصود، وكل نصوص const-string
  في الوحدتين الأصليتين موجودة في السورس (عدا ما اتجمع
  باللزق AUTH_URL+/... ورسائل لوج متجمعة، والنصوص العربية
  بنفس الحروف). runCatching بقى try/catch بنفس النتيجة، و
  joinToString للمفاتيح بقى تجميع يدوي بنفس الفاصلة.
  الممنوعات (قائمة التنقل/الكبسولة/الإشعارات/الرفريش) والخريطة
  وبطاقة الدعم لم تُلمس (القائمة اتفتحت في البوابة بس للوصول
  للملف الشخصي، و⟳ ما اتضغطش). SupportPage وغيرها اتسابوا
  لنسخ تالية.

## CI
- كوميت 24ba0d22b0e4633364e110800f2e7602c20d8928، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53129400228
  أخضر بما فيه Units18435Test (واجهة GatewaySource وAuthSource
  كاملة وقيم BASE/ORIGIN/AUTH_URL).

## بوابة Revyl — الحساب الرئيسي
- build `18435-source-main-b`، Pixel 7/Android 14، جلسة واحدة
  اتقفلت ولا جلسات نشطة. لقطات محاكي حقيقية في
  ../revyl-18435-main-2027-01-01/: إقلاع/دخول (AuthSource:
  محاولة legacy اترفضت وphone-plain نجحت)/شيفت ToGo Test
  وأوردرات محمّلة (GatewaySource state)/مطوية/دعم/إنستاباي
  (نسخ+إرسال معطل بلا صورة+رجوع)/إلغاء بلا تنفيذ/تأجيل/بطاقة
  تأكيد/رجوع/استراحة بلا بدء/قائمة تنقل/الملف الشخصي مفتوح
  بصريًا مرتين ورجوع بسهم › كل مرة. لا قرار اتنفذ.
- اللوج المحفوظ 63,123 سطر (جزئي، logs timeout): صفر FATAL/
  VerifyError/NoSuchMethodError/ClassCastException/AndroidRuntime.
- حد صريح: كتابات Gateway (mutate/rpc/table/setProfile/
  setWorking/shiftEnd) وupdateUser ما اتنفذتش في البوابة؛
  تكافؤها قراءة smali واختبار واجهة CI بس.

## قياس النسبة
- smali dev/togo: 848 ملفًا، 348,151 سطر (نزل 7,265 عن 18434؛
  تراكمي 51,236 عن 18422)، 5,910 method (نزل 23).
- سورس Java المستهلك 9,906 سطر (~2.8% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين حتت أكبر. لا نشر، القناة 18419.
