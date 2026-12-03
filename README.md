<div align="center">

<img src="docs/icon.png" width="96" alt="">

# Qawam: Home Workouts | قوام: تمارين البيت

An eight-week, equipment-free home workout program.

<div dir="rtl">برنامج تمارين منزلية لمدة تمان أسابيع، بدون أي أدوات.</div>

[![Download](https://img.shields.io/badge/Download-Android-3ddc84?style=for-the-badge)](https://github.com/abochaomer/body-workout/releases/latest/download/Qawam.apk)
[![Details](https://img.shields.io/badge/App_page-omer--osman.web.app-1d2433?style=for-the-badge)](https://omer-osman.web.app/#app=body-workout)

![Version](https://img.shields.io/badge/version-1.0.0-blue) ![License](https://img.shields.io/badge/license-MIT-green) ![Ads](https://img.shields.io/badge/ads-none-brightgreen) ![Size](https://img.shields.io/badge/size-19_MB-lightgrey)

</div>

## Screenshots | صور من التطبيق

<img src="docs/screenshots/ar-1.webp" width="200" alt="">
<img src="docs/screenshots/ar-2.webp" width="200" alt="">
<img src="docs/screenshots/ar-3.webp" width="200" alt="">
<img src="docs/screenshots/ar-4.webp" width="200" alt="">
<img src="docs/screenshots/ar-5.webp" width="200" alt="">
<img src="docs/screenshots/ar-6.webp" width="200" alt="">
<img src="docs/screenshots/ar-7.webp" width="200" alt="">

---

<div dir="rtl">

## عن التطبيق

برنامج تمارين منزلية لمدة تمان أسابيع، بدون أي أدوات. بيبدأ باستبيان قصير، وبعدها بيعمل ليك خطة بتتدرج حسب تقييمك لكل جلسة. كل تمرين معاهو رسم متحرك بيوريك الحركة الصاح والغلط الشائع، والتطبيق بيشتغل كامل بدون إنترنت.

### المميزات

- ٢٦ تمرين: بطن ومركز، أرجل ومؤخرة، ولياقة قلبية
- رسوم متحركة لكل تمرين، مع إبطاء الحركة ومقارنة الصاح بالغلط
- لكل تمرين خطوات، وأخطاء شائعة، ونسخة أسهل وأصعب، وبديل بدون قفز
- برنامج تمان أسابيع مع إحماء وإطالة وأسابيع تخفيف
- تدرج تلقائي حسب تقييمك: سهل، مناسب، أو صعب
- مشغّل جلسة بعد تنازلي ونغمات واهتزاز
- تذكير يومي، وسجل الجلسات، وأيام متتالية، وشارات إنجاز
- قياسات اختيارية للوزن ومحيط الخصر

### الخصوصية

ما بيطلب الإنترنت، وكل بياناتك محفوظة في جوالك بس.

### التثبيت

نزّل ملف التثبيت وافتحو في جوالك. لو الجوال طلب السماح بالتثبيت من مصادر غير معروفة، وافق، ده طبيعي لأي تطبيق من خارج المتجر.

**يحتاج:** أندرويد ٨ أو أحدث

</div>

---

## About

An eight-week, equipment-free home workout program. A short questionnaire sets you up, then the plan adapts to how each session felt. Every exercise has an animation showing the right form and the common mistake, and the app works fully offline.

### Features

- 26 exercises: core, legs and glutes, and cardio
- Animated exercises with slow-motion and right-vs-wrong comparison
- Steps, common mistakes, easier and harder versions, and a no-jump option
- 8-week program with warm-ups, stretches and deload weeks
- Automatic progression from your rating: easy, right, or hard
- Session player with countdown, sounds and vibration
- Daily reminder, session history, streaks and badges
- Optional weight and waist tracking

### Privacy

No internet permission; all your data stays on your phone.

### Install

Download the APK and open it on your phone. If Android asks to allow installs from unknown sources, allow it; that is normal for apps outside the store.

**Requires:** Android 8 or newer

---

## For developers

تطبيق أندرويد أصلي بالكامل بلغة **Kotlin** و**Jetpack Compose**، مصمّم باللغة العربية الكاملة (من اليمين لليسار)، ويعمل **١٠٠٪ بدون إنترنت** لحفظ خصوصية المستخدم.

---

### المميزات الرئيسية
- **تقنية أصلية بالكامل:** Kotlin + Jetpack Compose + Material 3، بدون WebView أو أطر هجينة.
- **إصدارات Google Play الحديثة:** `compileSdk = 36`، `targetSdk = 36`، `minSdk = 26`.
- **خصوصية كاملة بدون إنترنت:** لا يطلب إذن `INTERNET` ولا `SCHEDULE_EXACT_ALARM`، وجميع البيانات محفوظة محليًا عبر Room وPreferences DataStore.
- **مكتبة ٢٦ تمرينًا منزليًا:** ١٠ تمارين للبطن والمركز، ١٠ تمارين للمؤخرة والأرجل، و٦ تمارين للياقة القلبية — كل منها يتضمن الخطوات، الأخطاء الشائعة، نسخة أسهل وأصعب، تنبيه سلامة، وبديلًا منخفض الصدمات بدون قفز لكل تمرين يحتوي على قفز.
- **بطاقات زجاجية متحركة:** رسوم شخصية متصلة بالمفاصل مرسومة بالكود داخل Compose `Canvas` بإطارات مفتاحية، مع إضاءة العضلة المستهدفة، وأسهم توجيهية، وزر لإبطاء الحركة (`0.5x`)، وزر لمقارنة الأداء الصحيح (`✓`) مقابل الخطأ الشائع (`✗`).
- **برنامج ٨ أسابيع ذكي:** استبيان أولي، إحماء وإطالة في كل جلسة، أيام راحة نشطة، أسبوع تخفيف كل ٣ أسابيع (الأسبوعان ٤ و٨)، وتدرج تلقائي حسب تقييم الجلسة (سهل / مناسب / صعب) بحد أقصى لا يتجاوز ١٠٪ أسبوعيًا.
- **مشغّل جلسة متكامل:** عدّ تنازلي، نغمات صوتية واهتزاز، فترات راحة، تخطي، وإبقاء الشاشة مضيئة.
- **تذكير يومي موفّر للبطارية:** عبر `WorkManager`، ويطلب إذن الإشعارات `POST_NOTIFICATIONS` فقط عند تفعيل التذكير.
- **تتبع وتحفيز:** سجل الجلسات، عداد الأيام المتتالية، رسم بياني أسبوعي، شارات إنجاز، وقياسات اختيارية للوزن ومحيط الخصر.
- **تفعيل R8 في نسخة الإصدار:** `isMinifyEnabled = true` و`isShrinkResources = true`.

---

### متطلبات التشغيل والبناء
- **JDK 17** أو **JDK 21**
- **Android SDK** مع `platforms;android-36` و`build-tools;36.0.0`

---

### ١. بناء نسخة التجربة (Debug APK)
من مجلد المشروع في PowerShell:

```powershell
.\gradlew.bat testDebugUnitTest assembleDebug
```

ستجد ملف الـ APK الجاهز للتثبيت على الجوال في:
- `app/build/outputs/apk/debug/app-debug.apk`
- ونسخة جاهزة في: `deliverables/qawam-debug.apk`

---

### ٢. إنشاء مفتاح التوقيع (خارج مجلد المشروع)
**تنبيه أمان:** لا تحفظ ملف مفتاح التوقيع ولا كلمات سره داخل مجلد المشروع أبدًا.

شغّل السكربت المرفق لإنشاء المفتاح خارج المشروع (افتراضيًا في `%USERPROFILE%\qawam-keystore\qawam-release.jks`):

```powershell
.\scripts\create-keystore.ps1
```

---

### ٣. بناء نسخة المتجر الموقّعة (Release AAB)
شغّل سكربت البناء الموقّع؛ سيطلب منك مسار المفتاح وكلمات السر وقت التشغيل فقط دون حفظها في أي ملف:

```powershell
.\scripts\build-release-aab.ps1
```

ينتج الملف الموقّع والمضغوط بواسطة R8 في:
- `app/build/outputs/bundle/release/app-release.aab`

---

### ٤. ملفات النشر في Google Play Console
ستجد جميع أصول وإجابات المتجر الجاهزة داخل مجلد `play_store/`:
- `icon-512x512.png`: أيقونة المتجر بدقة ٥١٢×٥١٢.
- `feature-graphic-1024x500.png`: صورة الغلاف بدقة ١٠٢٤×٥٠٠.
- `short-description-ar.txt`: الوصف القصير بالعربي.
- `full-description-ar.txt`: الوصف الكامل بالعربي (متوافق تمامًا بدون ادعاءات طبية أو وعود غير واقعية).
- `privacy-policy.html`: صفحة سياسة الخصوصية الجاهزة للرفع على أي استضافة ثابتة.
- `play-console-data-safety-ar.md`: إجابات استبيان سلامة البيانات (Data Safety).
- `play-console-health-declaration-ar.md`: إجابات إقرار تطبيقات الصحة (Health Apps).

---

<div align="center">

Made by **Omer Osman** · [omer-osman.web.app](https://omer-osman.web.app) · MIT License

</div>
