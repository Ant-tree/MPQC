# iOS PQC integration notes

The iOS wrappers and C bridge for liboqs (ML-KEM-768, ML-DSA-44) are published
as a standalone Swift Package:

- https://github.com/Ant-tree/iMPQC

## Steps
1. In Xcode: File > Add Package Dependencies.
2. Enter `https://github.com/Ant-tree/iMPQC` and pick a version (from `1.0.0`).
3. Add the `iMPQC` library to your app target.
4. `import iMPQC` and call `MLKEM768` / `MLDSA44`.

liboqs is bundled as a prebuilt `binaryTarget`, so nothing is built by hand.

## Notes
- Run PQ operations on a background queue.
- Store secrets in the Keychain and derive session keys from KEM shared secrets
  with HKDF.
