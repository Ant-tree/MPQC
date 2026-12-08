# iOS PQC Source Pack (Swift + C bridge)

This pack includes Swift wrappers and C bridge files for using liboqs
(Dilithium/ML-DSA, Kyber/ML-KEM) inside an iOS app.

## Steps
1) Build `liboqs.xcframework` for iOS/Simulator (see commands in the earlier message, or liboqs docs).
2) In Xcode, create a new iOS App project (Swift, UIKit/SwiftUI).
3) Add `liboqs.xcframework` to the project (Embed & Sign).
4) Add the files in `Sources/` to your project.
5) Add a bridging header and include `OQSBridge.h` in it.
6) Call `runPQC()` from your ViewModel/Controller to test.

Notes:
- All PQ operations should run on a background queue.
- Use Keychain to store/wrap secrets; run HKDF on KEM shared secrets.
