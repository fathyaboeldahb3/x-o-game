# 🔧 دليل حل المشاكل - Tic Tac Toe

## حل جميع الأخطاء التي قد تواجهك يا فتحي

---

## ❌ الخطأ: ClassNotFoundException

```
Error: Could not find or load main class
Caused by: java.lang.ClassNotFoundException
```

### 🎯 الأسباب:
1. ملفات الـ Kotlin غير مترجمة
2. مشاكل في Gradle
3. مشاكل في الإعدادات

### ✅ الحل:

#### الطريقة 1: Clean and Rebuild
```bash
# في Terminal من جذر المشروع
./gradlew clean
./gradlew build
```

#### الطريقة 2: Invalidate Caches
```
في Android Studio:
File → Invalidate Caches → Invalidate and Restart
```

#### الطريقة 3: حذف مجلدات Gradle
```bash
# حذف المجلدات المؤقتة
rm -rf .gradle
rm -rf app/build

# إعادة المزامنة
./gradlew sync
```

#### الطريقة 4: تحديث Gradle Wrapper
```bash
./gradlew wrapper --gradle-version=8.1.2
```

---

## ❌ الخطأ: Failed to resolve dependency

```
Failed to resolve: androidx.compose.ui:ui:1.5.3
```

### 🎯 الأسباب:
1. عدم وجود انترنت
2. مستودعات Maven غير مضافة
3. مشاكل في التخزين المؤقت

### ✅ الحل:

#### الطريقة 1: تحديث المستودعات
```gradle
// في build.gradle الجذر
repositories {
    google()
    mavenCentral()
    jcenter()  // إذا لزم الأمر
}
```

#### الطريقة 2: مسح التخزين المؤقت
```bash
rm -rf ~/.gradle/caches
./gradlew clean
./gradlew build
```

#### الطريقة 3: استخدام Gradle Offline
```
في Android Studio:
File → Settings → Build → Gradle → Offline mode
```

#### الطريقة 4: استخدم VPN
إذا كان الإنترنت في منطقتك محدود

---

## ❌ الخطأ: Kotlin Compiler Error

```
e: Unsupported class-file format
```

### 🎯 الأسباب:
1. عدم توافق إصدار Java
2. عدم توافق إصدار Kotlin

### ✅ الحل:

#### تحقق من إصدار Java:
```bash
java -version
```

يجب أن يكون **Java 11+**

#### إذا كان أقل من 11:
```bash
# في build.gradle.kts (app)
compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

kotlinOptions {
    jvmTarget = "11"
}
```

#### تحديث Kotlin:
```gradle
// في build.gradle الجذر
id("org.jetbrains.kotlin.android") version "1.9.10" apply false
```

---

## ❌ الخطأ: API not found

```
Cannot resolve symbol 'MainActivity'
Cannot resolve symbol 'Cell'
```

### 🎯 الأسباب:
1. ملفات Kotlin في مكان خاطئ
2. Package name غير صحيح
3. Imports ناقصة

### ✅ الحل:

#### تحقق من الـ Package:
```
يجب أن يكون: com.game.tictactoe
```

#### أضف Imports:
```kotlin
package com.game.tictactoe

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
// ... etc
```

#### تأكد من مسار الملفات:
```
app/src/main/java/com/game/tictactoe/
├── MainActivity.kt
├── GameModel.kt
├── GameViewModel.kt
└── GameScreenUI.kt
```

---

## ❌ الخطأ: Gradle Sync Failed

```
Gradle project sync failed
```

### 🎯 الأسباب:
1. مشاكل في build.gradle
2. نسخة Gradle قديمة
3. مشاكل في الـ SDK

### ✅ الحل:

#### الطريقة 1: File → Sync Now
```
في Android Studio:
File → Sync Now
```

#### الطريقة 2: تحديث Gradle
```gradle
// في gradle/wrapper/gradle-wrapper.properties
distributionUrl=https://services.gradle.org/distributions/gradle-8.1.2-all.zip
```

#### الطريقة 3: تحقق من build.gradle.kts
```
تأكد من:
✓ جميع الأقواس مغلقة
✓ لا توجد أخطاء تركيبية
✓ جميع الاعتماديات موجودة
```

#### الطريقة 4: حل شامل
```bash
./gradlew clean
./gradlew --stop
rm -rf .gradle
rm -rf app/build
./gradlew sync
./gradlew build
```

---

## ❌ الخطأ: Compose not working

```
Cannot resolve symbol 'Composable'
Cannot resolve symbol 'setContent'
```

### 🎯 الأسباب:
1. Compose غير مفعّل
2. اعتماديات ناقصة
3. إصدار Kotlin قديم

### ✅ الحل:

#### تفعيل Compose:
```gradle
// في app/build.gradle.kts
buildFeatures {
    compose = true
}

composeOptions {
    kotlinCompilerExtensionVersion = "1.5.3"
}
```

#### أضف الاعتماديات:
```gradle
implementation("androidx.activity:activity-compose:1.8.0")
implementation(platform("androidx.compose:compose-bom:2023.10.00"))
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3:1.1.1")
```

#### تحديث Kotlin:
```gradle
// في build.gradle الجذر
id("org.jetbrains.kotlin.android") version "1.9.10" apply false
```

---

## ❌ الخطأ: Cannot find module

```
Cannot find module named 'com.game.tictactoe'
```

### 🎯 الأسباب:
1. Package name غير صحيح
2. مجلد Java غير موجود
3. AndroidManifest.xml خاطئ

### ✅ الحل:

#### تحقق من مسار المشروع:
```
app/
└── src/
    └── main/
        └── java/
            └── com/
                └── game/
                    └── tictactoe/
                        ├── MainActivity.kt
                        ├── GameModel.kt
                        ├── GameViewModel.kt
                        └── GameScreenUI.kt
```

#### تحقق من AndroidManifest.xml:
```xml
<manifest package="com.game.tictactoe">
    <activity android:name=".MainActivity" />
</manifest>
```

#### أنشئ المجلدات يدويّاً:
```bash
mkdir -p app/src/main/java/com/game/tictactoe
```

---

## ❌ الخطأ: emulator not starting

```
Failed to launch emulator
```

### 🎯 الأسباب:
1. GPU غير مفعّلة
2. RAM غير كافية
3. مشاكل في التثبيت

### ✅ الحل:

#### الطريقة 1: تعطيل GPU
```
في Device Manager:
اختر الجهاز → Edit → Advanced Settings
Graphics: Software
```

#### الطريقة 2: زيادة RAM
```
في Device Manager:
اختر الجهاز → Edit → Memory
RAM: 4096 MB
```

#### الطريقة 3: استخدم جهاز حقيقي
```bash
# تفعيل USB Debugging على جهازك
# وصّل الجهاز بـ USB
./gradlew installDebug
```

---

## ❌ الخطأ: App crashes on startup

```
Fatal Exception: java.lang.RuntimeException
```

### 🎯 الأسباب:
1. مشاكل في MainActivity
2. مشاكل في GameViewModel
3. مشاكل في الموارد

### ✅ الحل:

#### تحقق من MainActivity:
```kotlin
class MainActivity : ComponentActivity() {
    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface {
                GameScreen(viewModel = viewModel)
            }
        }
    }
}
```

#### أضف الاعتماديات الناقصة:
```gradle
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2")
```

#### تحقق من الـ Logcat:
```
في Android Studio:
View → Tool Windows → Logcat
ابحث عن الخطأ الأحمر
```

---

## ❌ الخطأ: Kotlin version mismatch

```
The Kotlin Gradle plugin version is different
```

### 🎯 الحل:

#### تحديث جميع إصدارات Kotlin:
```gradle
// في build.gradle الجذر
id("org.jetbrains.kotlin.android") version "1.9.10" apply false

// في app/build.gradle.kts
kotlinOptions {
    jvmTarget = "11"
}
```

#### مسح التخزين المؤقت:
```bash
./gradlew clean
rm -rf .gradle
./gradlew sync
```

---

## ✅ قائمة التحقق قبل الاستشارة

إذا لم ينجح أي حل أعلاه:

- [ ] نسخة Android Studio محدثة؟
- [ ] Java 11+ مثبتة؟
- [ ] SDK API 34 مثبت؟
- [ ] Gradle 8.1.2 محدث؟
- [ ] Kotlin 1.9.10 محدث؟
- [ ] جميع الملفات في المسار الصحيح؟
- [ ] build.gradle.kts بدون أخطاء تركيبية؟
- [ ] لا توجد Spaces في مسار المشروع؟
- [ ] الإنترنت متصل؟

---

## 🚀 الحل الشامل الأخير

إذا فشل كل شيء:

```bash
# 1. حذف كل شيء وإعادة بناء
./gradlew clean
rm -rf .gradle
rm -rf app/build
rm -rf build

# 2. إعادة تحميل Gradle
./gradlew sync

# 3. بناء المشروع
./gradlew build

# 4. تثبيت على جهاز
./gradlew installDebug

# 5. تشغيل التطبيق
./gradlew run
```

---

## 📞 معلومات مهمة

**إذا ظهر خطأ تتكرره:**

```
1. اكتب رقم الخطأ (مثل E-001)
2. انسخ رسالة الخطأ كاملة
3. فتح Issue على GitHub
4. أرسل Logcat كاملة
```

---

**بالتوفيق فتحي! سأساعدك في أي مشكلة! 💪✨**
