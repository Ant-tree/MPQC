# PQC Mobile Samples

Post-quantum cryptography samples for mobile, using standardized algorithms.

## Android
`android-pqc-sample/` — a runnable Android app and JVM unit tests using
Bouncy Castle 1.80:
- ML-KEM-768 (FIPS 203) key encapsulation
- ML-DSA-44 (FIPS 204) signatures
- Falcon-512 signatures

Build and test (the crypto demos have no Android dependencies, so they run as
plain JVM tests without a device or emulator):

```bash
cd android-pqc-sample
./gradlew test
```

Requires JDK 17 or newer (Android Studio bundles one) to run the Android Gradle
Plugin, plus an Android SDK for the app build.

## iOS
The iOS implementation lives in its own Swift Package:

- https://github.com/Ant-tree/iMPQC — ML-KEM-768 and ML-DSA-44 over liboqs.

Add it with Swift Package Manager (`.package(url: "https://github.com/Ant-tree/iMPQC", from: "1.0.0")`),
`import iMPQC`, and use `MLKEM768` / `MLDSA44`. liboqs ships prebuilt, so there
is nothing to build by hand. See `ios-pqc-sample/` for integration notes.
