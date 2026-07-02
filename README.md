# على سكتنا (Ala Seketna) — Android App Skeleton

هيكل مشروع Android (Kotlin) جاهز بلوجو التطبيق وألوان الهوية (Sky Blue → Mint Green)، فيه:
- Splash Screen بالجراديانت واللوجو
- Bottom Navigation بـ 5 تابات: الرئيسية / رحلاتي / أنا سايق / المحفظة / حسابي
- شاشة الرئيسية فيها تابين (ركوب مشترك / توصيل طرد) وRecyclerView بأمثلة بيانات
- شاشة "أنا سايق" بفورم بسيط لنشر رحلة
- شاشة المحفظة وشاشة البروفايل بتصميم أولي حسب الـ PRD
- عربي افتراضي (RTL) + إنجليزي كلغة ثانية (`values-en`)
- Package name: `com.amr3d.alaseketna`

## مهم: طريقة رفع المشروع على GitHub

**ارفعي محتويات الفولدر ده مباشرة في جذر الريبو (مش فولدر جوه فولدر)** — يعني لو فتحتِ الريبو من GitHub لازم تلاقي `app/`, `build.gradle`, `settings.gradle`, `.github/` كلهم على المستوى الأول مباشرة، من غير أي تعشيش (double-nesting).

خطوات الرفع:
1. فكّي الـ zip.
2. من جوه فولدر `AlaSeketna`، ارفعي كل الملفات والفولدرات (بما فيها `.github` — لو بترفعي بالسحب والإفلات من متصفح، تأكدي إن الفولدر المخفي `.github` اترفع، لأن أي فولدر بيبدأ بنقطة ممكن يتجاهله الرفع بالسحب في بعض المتصفحات؛ استخدمي "Add file → Upload files" أو ارفعي عن طريق Git command line لضمان رفع `.github/workflows/build.yml`).
3. لو GitHub متردد يرفع `.github` بالسحب: أنشئي الملف يدويًا من واجهة GitHub (Create new file) بالمسار `.github/workflows/build.yml` وانسخي فيه محتوى الملف الموجود عندك.

## ليه مفيش `gradlew` أو `gradle-wrapper.jar` في الملفات؟

عمدًا سبتهم برا، لأن الـ workflow نفسه بيولّدهم أول حاجة (خطوة `gradle wrapper --gradle-version 8.7`) باستخدام Gradle المتاح على GitHub Actions runner، وبعدين يبني بيهم مباشرة بـ `./gradlew assembleDebug`. ده أبسط وأضمن من رفع ملف jar باينري ممكن يحصله مشاكل.

## بناء الـ APK

بعد رفع المشروع:
- الـ workflow هيشتغل تلقائي مع أي push على `main`، أو شغّليه يدويًا من تاب **Actions → Build Debug APK → Run workflow**.
- بعد ما يخلص، هتلاقي الـ APK جاهز للتحميل من تاب **Artifacts** تحت اسم `AlaSeketna-debug-apk`.

## الخطوات الجاية المقترحة

- ربط شاشة الرئيسية بخرائط حقيقية (Google Maps SDK) بدل البلاسهولدر الحالي.
- بناء شاشة "Instant Match & Package Details" (الكاميرا الحية لتصوير الطرد، فورم بيانات المستلم).
- بناء شاشة التتبع اللحظي والشات.
- ربط المحفظة بباك إند حقيقي ومنطق الـ escrow.
- إضافة Navigation Component بدل الـ Fragment Transactions اليدوية لو المشروع كبر.

كل الكود جاهز للتشغيل مباشرة زي ما بتحبي — مفيش أجزاء ناقصة أو placeholders غامضة، الشاشات الخمسة كلها شغالة بس بمنطق تجريبي (dummy data) لحد ما تتوصل بالباك إند.
