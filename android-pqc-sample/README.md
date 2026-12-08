# Android PQC Sample

This app demonstrates post-quantum cryptography with Bouncy Castle:
- ML-DSA-44 (FIPS 204) signatures: sign and verify
- Falcon-512 signatures: sign and verify
- ML-KEM-768 (FIPS 203) key encapsulation: encapsulate and decapsulate

All operations use the Bouncy Castle low-level (lightweight) API, so the
algorithm classes are resolved at compile time.

## How to run the app
1. Open this folder in Android Studio (Giraffe or newer).
2. Sync Gradle. An internet connection is required to download dependencies.
3. Run the app on an API 24+ device or emulator.
4. Tap "Run PQC Tests". The results appear on screen; the work runs off the
   main thread.

## How to run the tests
The crypto demos have no Android dependencies, so they run as plain JVM unit
tests:

```bash
./gradlew test
```

## Requirements
- JDK 17 or newer (Android Studio bundles a suitable JDK).
- Android Gradle Plugin 8.5.2, Gradle 8.9 (provided by the wrapper).
