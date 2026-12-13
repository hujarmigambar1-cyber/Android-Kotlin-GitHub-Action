# Android Kotlin GitHub Action

Aplikasi Android native sederhana menggunakan Kotlin, Jetpack Compose, dan Material 3. Halaman utama menampilkan informasi versi aplikasi dan informasi perangkat.

## Build dari command line

Build membutuhkan JDK 17 atau lebih baru dan Android SDK Platform 35. Android Studio maupun emulator tidak diperlukan.

```bash
./gradlew assembleDebug
```

APK debug tersedia di `app/build/outputs/apk/debug/app-debug.apk`.

Workflow GitHub Actions membangun APK pada setiap push dan pull request, serta dapat dijalankan secara manual. APK diunggah sebagai artifact `android-debug-apk`.
