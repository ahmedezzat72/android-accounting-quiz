# محاسب شاطر — Accounting Quiz

تطبيق Android تعليمي وترفيهي محاسبي بالعربية (RTL)، من أحمد عزت أحمد. تطبيق مستقل تمامًا عن Pocket Money.

An Arabic RTL Android accounting learning/entertainment app by Ahmed Ezzat Ahmed. Completely separate from Pocket Money.

## المزايا / Features

- **الشاشة الرئيسية** مع النقاط والسلسلة الحالية وأفضل سلسلة (محفوظة على الجهاز).
- **اختبار المصطلحات**: سؤال بالعربي واختيارات بالمصطلح الإنجليزي (P&L, Revenue Reconciliation, Prime Cost, AR Aging...) مع شرح عربي بعد الإجابة — 12 سؤالًا.
- **لعبة القيد اليومي**: سيناريو محاسبي، واختار الحساب المدين (Debit) والحساب الدائن (Credit) مع تفسير — 8 سيناريوهات.
- **حاسبات سريعة**:
  - نسبة تكلفة الأكل Food Cost % = تكلفة الأكل ÷ مبيعات الأكل × 100
  - نسبة التكلفة الأساسية Prime Cost % = (تكلفة الأكل + العمالة) ÷ المبيعات × 100
  - مبيعات نقطة التعادل = التكاليف الثابتة ÷ (1 − نسبة التكلفة المتغيرة)
- **النقاط والسلسلة**: 10 نقاط للإجابة الصحيحة + مكافأة سلسلة حتى +10.

كل المحتوى تعليمي وببيانات افتراضية (SAMPLE). لا توجد بيانات شركات أو عملاء حقيقية، ولا تسجيل دخول، ولا إعلانات، ولا مدفوعات.

## Screenshots

<!-- Placeholder: add device screenshots here after first run, e.g. screenshots/home.png, screenshots/quiz.png, screenshots/journal.png, screenshots/calculators.png -->

| الرئيسية | اختبار المصطلحات | القيد اليومي | الحاسبات |
|---|---|---|---|
| _قريبًا_ | _قريبًا_ | _قريبًا_ | _قريبًا_ |

## التقنية / Tech

- Kotlin + Jetpack Compose (Material 3)، واجهة عربية RTL.
- minSdk 24، targetSdk 34، compileSdk 34.
- منطق الحسابات منفصل في `logic/Calculators.kt` وقابل للاختبار.

## البناء / Build instructions

1. افتح مجلد المشروع في Android Studio (Hedgehog أو أحدث) وانتظر مزامنة Gradle.
   Open the project folder in Android Studio and let Gradle sync.
2. من الطرفية (مع وجود JDK 17 وAndroid SDK):
   ```bash
   ./gradlew assembleDebug
   ```
   ملاحظة: ملفات الـGradle Wrapper التنفيذية (`gradlew` و`gradlew.bat` و`gradle/wrapper/gradle-wrapper.jar`) غير مضمّنة في هذه النسخة، فأمر `./gradlew` لن يعمل قبل توليدها. افتح المشروع في Android Studio ودعه يزامن/يولّد الـWrapper، أو شغّل `gradle wrapper` مرة واحدة لو Gradle مثبّت عندك، ثم ارفع الملفات المولّدة للمستودع.
   Note: the Gradle Wrapper executables (`gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.jar`) are not included in this copy, so `./gradlew` will not run until they are generated. Open the project in Android Studio and let it sync/generate the wrapper, or run `gradle wrapper` once if Gradle is installed, then commit the generated files.
3. الـAPK التجريبي يظهر في `app/build/outputs/apk/debug/app-debug.apk`.

## ملاحظة صادقة / Honest note

هذا تطبيق بورتفوليو وتعلّم (portfolio/learning app) لعرض أفكار تعليم محاسبي تفاعلي، وليس نظامًا محاسبيًا للإنتاج ولا بديلًا عن مراجعة محاسب. الأسئلة والحاسبات مبسطة للتعليم.

الحالة الحالية: كود المصدر مكتمل (واجهة + أسئلة + حاسبات + اختبارات وحدة لمنطق الحسابات)، لكن لم يُبنَ APK ولم يُشغَّل التطبيق على جهاز بعد؛ أول بناء وتشغيل ولقطات شاشة ما زالت خطوة قادمة في Android Studio.
Current status: the source code is complete (UI + questions + calculators + unit tests for the calculation logic), but no APK has been built and the app has not been run on a device yet; first build, run, and screenshots are still upcoming in Android Studio.

- Portfolio: https://ahmedezzat72.github.io/
- LinkedIn: https://www.linkedin.com/in/ahmedezzat72/
