package com.example.pqc

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PqcDemoTest {

    private val message = "hello pqc".toByteArray()

    @Test
    fun mlKemRoundTripProducesEqualSecret() {
        val keyPair = MlKemDemo.generateKeyPair()
        val encapsulation = MlKemDemo.encapsulate(keyPair.publicKey)
        val received = MlKemDemo.decapsulate(keyPair.privateKey, encapsulation.ciphertext)
        assertTrue(encapsulation.sharedSecret.contentEquals(received))
    }

    @Test
    fun mlDsaSignAndVerifySucceeds() {
        assertTrue(MlDsaDemo.signAndVerify(message))
    }

    @Test
    fun mlDsaRejectsTamperedMessage() {
        val keyPair = MlDsaDemo.generateKeyPair()
        val signature = MlDsaDemo.sign(keyPair.privateKey, message)
        assertFalse(MlDsaDemo.verify(keyPair.publicKey, "goodbye pqc".toByteArray(), signature))
    }

    @Test
    fun falconSignAndVerifySucceeds() {
        assertTrue(FalconDemo.signAndVerify(message))
    }
}
