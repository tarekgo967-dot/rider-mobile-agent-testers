# 18436 — نقل DataApiClient وPostgrestClient وSession وUpdateParts كاملة إلى سورس Java مترجم — 2027-01-01

لا نشر نهائيًا بلا كلمة طارق، ولا نشر قبل 100% إلا بكلمته. القناة لسه 18419.
لا ادعاء 100%. فوق 18435 (tree135) في tree136، patch136.py.

## النسخة
- versionCode 18436، BuildConfig 0x4804 متطابق، توقيع v2+v3 نفس
  المفتاح، HarnessOrders.enabled()=false.
- الحجم 79,941,657 بايت، sha256
  `108f1b6733d8cb533b9d92efa330b99495aa74b629c7343b9a903c8f0d256370`.
- classes5.dex من CI (artifact 18398955331 اتنزّل عبر gh.py download
  واتفك محليًا): 217,700 بايت، sha256
  `7a0817281bfcc9cf7e6ebc961e133fcb7b9f81cb18221039ce8b132cc4c6d347`،
  98 كلاس source18419 معرف (منهم DataApiSource وPostgrestSource و
  SessionSource وUpdatePartsSource الجداد)، صفر تكرار عبر كل
  الـdex، وبصمته جوه الـAPK مطابقة.
- مراجع source18419 في smali: 363 موقع، صفر غير محلول.

## اللي اتنقل
- `DataApiSource` (365 سطر Java): وحدة DataApiClient كلها —
  constructor (مهل 15/20 ثانية) وisoFromMillis وisoNow وnumText
  (stripTrailingZeros مع صفر خاص) وclaimSupport (gps لات/لنج/دقة
  أو NULL وHome104.wrap وriderPost) وcourierState (فلتر
  courier_id وtable بحد 1 وGATEWAY_REJECTED وNO_ROW) و
  dayOpenIfNeeded (يوم القاهرة وrider-diag/day-open وmutateRpc
  rider_day_open) وdeliver (rider_report وgps بأربعة عناصر و
  collection_minor نصًا) وrpc وsetWorking وshiftAck وshiftEnd و
  shiftStart (لوج RiderOverlay قبل فحص null زي الأصل) وstate
  (لوج orders-fetch) وstopArrive وwarehouseReceive بالنصين
  العربيين بنفس الحروف. DataApiClient في smali بقت غلافًا رفيعًا
  (69 سطرًا، من 2,765) يرث DataApiSource وبيحتفظ بـCompanion و
  clinit وcourierState$default وrpc$default الأصلية حرفيًا، و
  DATA_URL/ORIGIN/PROFILE موروثة بنفس القيم. Companion وOutcome
  باقيتين smali زي ما هما.
- `PostgrestSource` (323 سطر Java): وحدة PostgrestClient كلها —
  call (HttpURLConnection مهل 15/20 ثانية وBearer وGET/POST و
  خطأ كود+نص) وfail (أول 3 حروف من الرسالة أو POSTGREST_ERROR)
  وfetchProgressDone (كاش 10 ثوانٍ وعدّ delivered اليوم بالقاهرة)
  وfetchZones (كاش 300/60 ثانية وSpeedModel.applyState) و
  isTodayCairo وok (تغليف rows وPARSE) وreadAll وleaderActionWrite
  وmutateRpc وriderPost وrpc وsetWorking وshiftEnd وstate
  (work_permission وorders وzones وprogress_done وZoneColor) و
  table، بسلوكها الأصلي حرفيًا كما هو في smali: setWorking بتبعت
  `{"p":{}}` وتهمل باراميتراتها، وtable تهمل rows/limit/order،
  وleaderActionWrite وmutateRpc يهملوا الباراميتر الأخير، من غير
  أي «تصليح» من عندنا. PostgrestClient في smali بقت غلافًا رفيعًا
  (25 سطرًا، من 1,365) يرث PostgrestSource وبيحتفظ بـ
  table$default الأصلية حرفيًا، وDATA_URL موروثة بنفس القيمة.
- `SessionSource` (223 سطر Java): وحدة Session كلها — clear و
  cookie وexpiryOf (exp×1000 أو صفر) وjwt وjwtArrival و
  jwtMillisLeft وlife (jwt_ttl/session_expires_in) وrefreshToken
  وrenew (exp_minus_iat/exp_minus_arrival/no-exp-10min بمهلة
  600,000 مللي) وsave وsaveCookie وsaveJwt (انتهاء+وصول) و
  saveRefresh وsaveSessionExpiry وsaveSubject وsessionExpiry و
  subject وtoken، كلها على rider-session بنفس المفاتيح. Session
  في smali بقت غلافًا رفيعًا (28 سطرًا، من 1,205) يرث
  SessionSource وبيحتفظ بـINSTANCE وclinit. Renew باقية smali.
- `UpdatePartsSource` (261 سطر Java): وحدة UpdateParts كلها —
  assemble (update.apk.tmp وSHA-256 وتقدم كل ~5MB وrename ولوج
  ok/failed وحذف الأجزاء) وfetch (OkHttp ولوج http/error ويرجع
  صفر عند أي فشل) وdownload (KEEP أو 3 محاولات وفحص حجم+sha
  وrename وonProgress/onPartFailed وPartPlan.complete) وlogLine
  وpartFile (part%02d.bin) وsha256 (%02x). UpdateParts في smali
  بقت غلافًا رفيعًا (28 سطرًا، من 2,080) يرث UpdatePartsSource
  وبيحتفظ بـINSTANCE وclinit، وTAG موروثة بنفس القيمة. PartPlan
  وUpdateLog باقيتين smali زي ما هما.
- تكافؤ سطر بسطر، صفر تغيير مرئي مقصود، وكل نصوص const-string
  في الوحدات الأربع الأصلية موجودة في السورس (عدا ما اتجمع
  باللزق في لوجات status= و{"rows":} و<get-values>(...) و
  toString(...) checks، وworking,full_name,phone,rate في
  courierState$default الباقية smali، والنصوص العربية بنفس
  الحروف). الممنوعات (قائمة التنقل/الكبسولة/الإشعارات/الرفريش)
  والخريطة وبطاقة الدعم لم تُلمس (القائمة اتفتحت في البوابة بس
  للوصول للملف الشخصي، و⟳ ما اتضغطش). SupportPage وغيرها
  اتسابوا لنسخ تالية.

## CI
- كوميت 7df2652c6532bbc210fe36d0cbcef643038748af، تشغيل
  https://github.com/tarekgo967-dot/rider-mobile-agent-testers/actions/runs/53131145918
  أخضر بما فيه Units18436Test (واجهات الوحدات الأربع كاملة وقيم
  DATA_URL/ORIGIN/PROFILE/TAG وlogLine وpartFile وsha256 فعليًا
  وlife/expiryOf بلا payload).

## بوابة Revyl — الحساب الرئيسي
- build `18436-source-main-b`، Pixel 7/Android 14، جلسة واحدة
  اتقفلت ولا جلسات نشطة. لقطات محاكي حقيقية في
  ../revyl-18436-main-2027-01-01/: إقلاع/دخول (SessionSource:
  حفظ/قراءة الجلسة)/شيفت ToGo Test وأوردرات محمّلة
  (DataApiSource.state وPostgrestSource state/fetchZones/
  fetchProgressDone، لوج orders-fetch ok=true وprogress done=0)/
  مطوية/دعم/إنستاباي (نسخ+إرسال معطل بلا صورة+رجوع)/إلغاء بلا
  تنفيذ/تأجيل/بطاقة تأكيد/رجوع/استراحة بلا بدء/قائمة تنقل/
  الملف الشخصي مفتوح بصريًا مرتين ورجوع بسهم › كل مرة. لا قرار
  اتنفذ.
- اللوج المحفوظ 58,000 سطر (جزئي، logs timeout): صفر FATAL/
  VerifyError/NoSuchMethodError/ClassCastException/AndroidRuntime.
- حد صريح: كتابات DataApi وPostgrest وUpdateParts كلها ما
  اتنفذتش في البوابة؛ تكافؤها قراءة smali واختبار واجهة CI بس.

## قياس النسبة
- smali dev/togo: 848 ملفًا، 340,886 سطر (نزل 7,265 عن 18435؛
  تراكمي 58,501 عن 18422)، 5,856 method (نزل 54).
- سورس Java المستهلك 11,078 سطر (~3.2% من أسطر smali).
  لسه بعيد جدًا عن 100%؛ مكملين حتت أكبر. لا نشر، القناة 18419.
