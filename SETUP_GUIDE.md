# 🚀 دليل الإعداد الكامل - لعبة Tic Tac Toe

## هذا الدليل سيساعدك على إنشاء المشروع من الصفر فتحي!

---

## 📋 المتطلبات الأساسية

قبل البدء، تأكد من وجود:

```
✅ Android Studio (آخر إصدار)
✅ JDK 11 أو أحدث
✅ Android SDK (API 34)
✅ Gradle 8.1 أو أحدث
```

---

## 🎯 الخطوة 1: إنشاء المشروع

### في Android Studio:

1. افتح **File → New → New Project**
2. اختر **Empty Activity** (Kotlin)
3. أدخل البيانات التالية:
   ```
   Name:              TicTacToe
   Package:           com.game.tictactoe
   Save location:     E:\YourPath\TicTacToe
   Language:          Kotlin
   Minimum SDK:       API 24 (Android 7.0)
   ```
4. انقر **Finish**

---

## 📁 الخطوة 2: هيكل المشروع

```
TicTacToe/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/game/tictactoe/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── GameModel.kt
│   │   │   │   ├── GameViewModel.kt
│   │   │   │   └── GameScreenUI.kt
│   │   │   ├── res/
│   │   │   │   ├── values/
│   │   │   │   │   └── strings.xml
│   │   │   │   └── ... (الصور والموارد الأخرى)
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── gradle/
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

---

## 📝 الخطوة 3: نسخ الملفات

### A. ملفات Kotlin (في `app/src/main/java/com/game/tictactoe/`)

انسخ هذه الملفات:

```
1. GameModel.kt
2. GameViewModel.kt
3. MainActivity.kt (استخدم النسخة المحدثة)
4. GameScreenUI.kt
```

**طريقة النسخ:**
1. انقر يميناً على مجلد `tictactoe` في Android Studio
2. Select **New → Kotlin Class**
3. أدخل الاسم واختر **File**
4. انسخ محتوى الملف

### B. ملفات الإعدادات

#### 1. `build.gradle.kts` (ملف الجذر الرئيسي)

```gradle
plugins {
    id("com.android.application") version "8.1.2" apply false
    id("com.android.library") version "8.1.2" apply false
    id("org.jetbrains.kotlin.android") version "1.9.10" apply false
}
```

#### 2. `app/build.gradle.kts`

استخدم الملف المرفق كاملاً - وهو يحتوي على جميع الاعتماديات المطلوبة

#### 3. `settings.gradle.kts`

```gradle
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TicTacToe"
include(":app")
```

#### 4. `gradle.properties`

```properties
org.gradle.jvmargs=-Xmx2048m -XX:MaxPermSize=512m
org.gradle.parallel=true
org.gradle.caching=true

kotlin.code.style=official
kotlin.incremental=true

android.useAndroidX=true
android.enableJetifier=true
android.defaultBuildToolsVersion=34.0.0
```

### C. ملفات الموارد

#### 1. `app/src/main/AndroidManifest.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="com.game.tictactoe">

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:theme="@style/Theme.AppCompat.Dark.NoActionBar">
        
        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:theme="@android:style/Theme.NoTitleBar.Fullscreen">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

#### 2. `app/src/main/res/values/strings.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="app_name">Tic Tac Toe Advanced</string>
    <string name="game_title">TIC TAC TOE</string>
    <string name="subtitle">Advanced Edition</string>
    <string name="current_player">Current Player</string>
    <string name="x_wins">X WINS!</string>
    <string name="o_wins">O WINS!</string>
    <string name="draw">IT\'S A DRAW!</string>
    <string name="remove_element">Remove Random Element</string>
    <string name="swap_positions">Swap Random Positions</string>
    <string name="new_game">NEW GAME</string>
    <string name="moves">Moves</string>
</resources>
```

#### 3. `app/proguard-rules.pro`

```
-keep class com.game.tictactoe.** { *; }
-keep class androidx.** { *; }
-keep class kotlinx.** { *; }

-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

-keep @androidx.compose.** class * { *; }
```

---

## ⚙️ الخطوة 4: الإعدادات النهائية

### A. تحديث `local.properties`

تأكد من وجود هذا الملف في جذر المشروع:

```properties
sdk.dir=C:\\Users\\hp\\AppData\\Local\\Android\\Sdk
```

**ملاحظة:** غيّر المسار حسب موقع Android SDK على جهازك

### B. مزامنة Gradle

```bash
# في Terminal من جذر المشروع
./gradlew clean
./gradlew sync
```

### C. بناء المشروع

```bash
./gradlew build
```

---

## 🎮 الخطوة 5: التشغيل على محاكي أو جهاز

### الخيار 1: محاكي (Emulator)

1. **Create Virtual Device:**
   - في Android Studio: **Tools → Device Manager**
   - اضغط **Create device**
   - اختر **Pixel 6** (أو أي جهاز)
   - اختر **API 34**
   - اضغط **Finish**

2. **شغّل المحاكي:**
   - انقر على زر التشغيل بجانب الجهاز
   - انتظر حتى يحمل بالكامل

### الخيار 2: جهاز حقيقي

1. **فعّل وضع المطور:**
   - اذهب إلى Settings
   - عن بحث "Developer Options"
   - فعّل "USB Debugging"
   - وصّل الجهاز بـ USB

2. **شغّل التطبيق:**
   - في Android Studio: **Run → Run 'app'**
   - اختر جهازك
   - اضغط **OK**

### التشغيل السريع:

```bash
# من Terminal
./gradlew installDebug
./gradlew run
```

---

## ✅ التحقق من التثبيت

عند التشغيل الناجح يجب أن تري:

```
✓ شاشة بخلفية زرقاء داكنة
✓ عنوان "TIC TAC TOE" بالأزرق
✓ "Advanced Edition" تحته
✓ لوحة 3x3 بها نقاط
✓ زر "NEW GAME" في الأسفل
```

---

## 🐛 استكشاف الأخطاء

### المشكلة: `ClassNotFoundException`

**الحل:**
```bash
./gradlew clean
./gradlew build
```

### المشكلة: `Failed to resolve dependency`

**الحل:**
1. تأكد من الإنترنت
2. جرب: **File → Invalidate Caches → Invalidate and Restart**

### المشكلة: `Gradle version mismatch`

**الحل:**
```gradle
// في build.gradle الجذر
classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.10")
```

### المشكلة: `Android SDK not found`

**الحل:**
```
في local.properties:
sdk.dir=C:\\Users\\hp\\AppData\\Local\\Android\\Sdk
```

### المشكلة: `Build fails with Compose errors`

**الحل:**
1. تحقق من إصدار Kotlin: `1.9.10` أو أحدث
2. تحقق من `kotlinCompilerExtensionVersion = "1.5.3"`

---

## 📱 متطلبات الجهاز للتشغيل

```
Minimum SDK:  API 24 (Android 7.0)
Target SDK:   API 34
Compile SDK:  API 34

الذاكرة المطلوبة:
- التطبيق نفسه: ~20 MB
- المحاكي: ~2-4 GB
- جهاز حقيقي: ~50 MB مساحة خالية
```

---

## 🎉 تم! المشروع جاهز الآن

### اختبر اللعبة:
1. ابدأ بلاعب X
2. انقر على خانات مختلفة
3. جرّب الفوز والتعادل
4. اختبر الأزرار الخاصة

---

## 💡 نصائح مهمة

1. **استخدم أحدث إصدار من Android Studio**
2. **حدّث Android SDK بانتظام**
3. **احتفظ بـ cache نظيفاً بـ Invalidate Caches**
4. **استخدم محاكي بـ API 34+ للأداء الأفضل**

---

## 📞 الدعم

إذا واجهت مشاكل:

1. تحقق من **Build → Clean Project**
2. جرّب **Invalidate Caches and Restart**
3. احذف مجلد `.gradle` و أعد البناء
4. استخدم إصدار جديدة من Android Studio

---

**بالتوفيق فتحي! 🚀✨**
