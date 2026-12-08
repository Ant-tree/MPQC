package com.example.pqc

import org.bouncycastle.pqc.crypto.mlkem.MLKEMExtractor
import org.bouncycastle.pqc.crypto.mlkem.MLKEMGenerator
import org.bouncycastle.pqc.crypto.mlkem.MLKEMKeyGenerationParameters
import org.bouncycastle.pqc.crypto.mlkem.MLKEMKeyPairGenerator
import org.bouncycastle.pqc.crypto.mlkem.MLKEMParameters
import org.bouncycastle.pqc.crypto.mlkem.MLKEMPrivateKeyParameters
import org.bouncycastle.pqc.crypto.mlkem.MLKEMPublicKeyParameters
import java.security.SecureRandom

// ML-KEM-768 (FIPS 203) key encapsulation using the Bouncy Castle low-level API.
object MlKemDemo {

    data class KeyPair(
        val publicKey: MLKEMPublicKeyParameters,
        val privateKey: MLKEMPrivateKeyParameters
    )

    data class Encapsulation(
        val sharedSecret: ByteArray,
        val ciphertext: ByteArray
    )

    fun generateKeyPair(): KeyPair {
        val generator = MLKEMKeyPairGenerator()
        generator.init(MLKEMKeyGenerationParameters(SecureRandom(), MLKEMParameters.ml_kem_768))
        val pair = generator.generateKeyPair()
        return KeyPair(
            pair.public as MLKEMPublicKeyParameters,
            pair.private as MLKEMPrivateKeyParameters
        )
    }

    fun encapsulate(publicKey: MLKEMPublicKeyParameters): Encapsulation {
        val generator = MLKEMGenerator(SecureRandom())
        val result = generator.generateEncapsulated(publicKey)
        val encapsulation = Encapsulation(
            sharedSecret = result.secret.copyOf(),
            ciphertext = result.encapsulation.copyOf()
        )
        result.destroy()
        return encapsulation
    }

    fun decapsulate(
        privateKey: MLKEMPrivateKeyParameters,
        ciphertext: ByteArray
    ): ByteArray {
        val extractor = MLKEMExtractor(privateKey)
        return extractor.extractSecret(ciphertext)
    }
}
