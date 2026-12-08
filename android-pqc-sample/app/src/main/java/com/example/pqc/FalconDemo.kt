package com.example.pqc

import org.bouncycastle.crypto.params.ParametersWithRandom
import org.bouncycastle.pqc.crypto.falcon.FalconKeyGenerationParameters
import org.bouncycastle.pqc.crypto.falcon.FalconKeyPairGenerator
import org.bouncycastle.pqc.crypto.falcon.FalconParameters
import org.bouncycastle.pqc.crypto.falcon.FalconSigner
import java.security.SecureRandom

// Falcon-512 signatures using the Bouncy Castle low-level API.
// Falcon is a NIST selection on track to be standardized as FN-DSA.
object FalconDemo {

    fun signAndVerify(message: ByteArray): Boolean {
        val generator = FalconKeyPairGenerator()
        generator.init(FalconKeyGenerationParameters(SecureRandom(), FalconParameters.falcon_512))
        val pair = generator.generateKeyPair()

        val signer = FalconSigner()
        signer.init(true, ParametersWithRandom(pair.private, SecureRandom()))
        val signature = signer.generateSignature(message)

        val verifier = FalconSigner()
        verifier.init(false, pair.public)
        return verifier.verifySignature(message, signature)
    }
}
