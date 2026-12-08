package com.example.pqc

import org.bouncycastle.crypto.params.ParametersWithRandom
import org.bouncycastle.pqc.crypto.mldsa.MLDSAKeyGenerationParameters
import org.bouncycastle.pqc.crypto.mldsa.MLDSAKeyPairGenerator
import org.bouncycastle.pqc.crypto.mldsa.MLDSAParameters
import org.bouncycastle.pqc.crypto.mldsa.MLDSAPrivateKeyParameters
import org.bouncycastle.pqc.crypto.mldsa.MLDSAPublicKeyParameters
import org.bouncycastle.pqc.crypto.mldsa.MLDSASigner
import java.security.SecureRandom

// ML-DSA-44 (FIPS 204) signatures using the Bouncy Castle low-level API.
object MlDsaDemo {

    data class KeyPair(
        val publicKey: MLDSAPublicKeyParameters,
        val privateKey: MLDSAPrivateKeyParameters
    )

    fun generateKeyPair(): KeyPair {
        val generator = MLDSAKeyPairGenerator()
        generator.init(MLDSAKeyGenerationParameters(SecureRandom(), MLDSAParameters.ml_dsa_44))
        val pair = generator.generateKeyPair()
        return KeyPair(
            pair.public as MLDSAPublicKeyParameters,
            pair.private as MLDSAPrivateKeyParameters
        )
    }

    fun sign(privateKey: MLDSAPrivateKeyParameters, message: ByteArray): ByteArray {
        val signer = MLDSASigner()
        signer.init(true, ParametersWithRandom(privateKey, SecureRandom()))
        signer.update(message, 0, message.size)
        return signer.generateSignature()
    }

    fun verify(
        publicKey: MLDSAPublicKeyParameters,
        message: ByteArray,
        signature: ByteArray
    ): Boolean {
        val verifier = MLDSASigner()
        verifier.init(false, publicKey)
        verifier.update(message, 0, message.size)
        return verifier.verifySignature(signature)
    }

    fun signAndVerify(message: ByteArray): Boolean {
        val keyPair = generateKeyPair()
        val signature = sign(keyPair.privateKey, message)
        return verify(keyPair.publicKey, message, signature)
    }
}
