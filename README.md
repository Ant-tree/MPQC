# PQC Mobile Samples

Post-quantum cryptography samples for mobile, using standardized algorithms.

## Contents
- `android-pqc-sample/` — a runnable Android app and JVM unit tests using
  Bouncy Castle 1.80:
  - ML-KEM-768 (FIPS 203) key encapsulation
  - ML-DSA-44 (FIPS 204) signatures
  - Falcon-512 signatures
- `iMPQC/` — a Swift source pack (C bridge + Swift wrappers) for liboqs-based
  ML-KEM-768 and ML-DSA-44. Intended to be dropped into an iOS app target; see
  `ios-pqc-sample`.
- `ios-pqc-sample/` — notes on integrating the Swift/C sources with a prebuilt
  `liboqs.xcframework` inside an iOS app.

## Android: build and test
The crypto demos have no Android dependencies, so they run as plain JVM tests
without a device or emulator:

```bash
cd android-pqc-sample
./gradlew test
```

Requires JDK 17 or newer (Android Studio bundles one) to run the Android Gradle
Plugin, plus an Android SDK for the app build.

## Note
`iMPQC/` is a source pack: it does not build standalone because it is not wired
to a liboqs binary. For a ready-to-build iOS framework, see the separate iMPQC
Xcode project.
