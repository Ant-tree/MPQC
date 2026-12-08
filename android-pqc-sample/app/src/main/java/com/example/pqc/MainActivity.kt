package com.example.pqc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.concurrent.Executors

class MainActivity : AppCompatActivity() {

    private val executor = Executors.newSingleThreadExecutor()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val status = findViewById<TextView>(R.id.statusText)
        val runButton = findViewById<Button>(R.id.runButton)

        runButton.setOnClickListener {
            runButton.isEnabled = false
            status.text = getString(R.string.running)
            executor.execute {
                val report = buildReport()
                runOnUiThread {
                    status.text = report
                    runButton.isEnabled = true
                }
            }
        }
    }

    private fun buildReport(): String {
        val message = "hello pqc".toByteArray()
        return buildString {
            append("ML-DSA-44 verify: ")
                .append(MlDsaDemo.signAndVerify(message)).append('\n')

            append("Falcon-512 verify: ")
                .append(FalconDemo.signAndVerify(message)).append('\n')

            val keyPair = MlKemDemo.generateKeyPair()
            val encapsulation = MlKemDemo.encapsulate(keyPair.publicKey)
            val received = MlKemDemo.decapsulate(keyPair.privateKey, encapsulation.ciphertext)
            append("ML-KEM-768 shared secret equal: ")
                .append(encapsulation.sharedSecret.contentEquals(received)).append('\n')
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        executor.shutdown()
    }
}
