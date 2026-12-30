package com.awaji.microg

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val targetPackages = listOf(
        "com.huawei.appmarket",
        "org.microg.gms.core",
        "org.microg.gms.droidguard",
        "com.gbox.android"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val statusText = findViewById<TextView>(R.id.statusText)
        val openAccessibilityBtn = findViewById<Button>(R.id.openAccessibilityBtn)

        val installed = targetPackages.filter { pkg ->
            try {
                packageManager.getPackageInfo(pkg, 0)
                true
            } catch (_: Exception) {
                false
            }
        }

        statusText.text = buildString {
            appendLine("microg awaji — Ahmed Awaji")
            appendLine("Installed targets (${installed.size}/${targetPackages.size}):")
            targetPackages.forEach { pkg ->
                val mark = if (pkg in installed) "OK" else "MISSING"
                appendLine("• $pkg [$mark]")
            }
        }

        openAccessibilityBtn.setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }
    }
}
