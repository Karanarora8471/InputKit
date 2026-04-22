# 🚀 InputKit - Android Input Validation Library

InputKit is a lightweight Android library that helps you easily validate user inputs like Email, Password, and more using Kotlin extensions.

---

## 🔥 Features

- ✅ Email Validation
- ✅ Password Validation
- ✅ Character Counter
- ✅ Easy to use (Kotlin Extensions)
- ✅ Lightweight & Clean Code

---

## 📦 Installation

### Step 1: Add JitPack

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}


implementation("com.github.Karanarora8471:InputKit:v1.0.0")

Usuage :
editText.enableEmailValidation()
