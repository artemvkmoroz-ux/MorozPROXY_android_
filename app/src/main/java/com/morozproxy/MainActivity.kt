package com.morozproxy

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btn = findViewById<Button>(R.id.btnTest)
        val tv = findViewById<TextView>(R.id.tvResult)

        btn.setOnClickListener {
            lifecycleScope.launch {
                tv.text = "测试中..."
                val configJson = buildDemoConfig()
                val delay = DelayTester.measure(configJson)
                tv.text = if (delay > 0) "${delay} ms" else "失败"
            }
        }
    }

    private fun buildDemoConfig(): String {
        return """
        {
          "outbounds": [{
            "protocol": "vless",
            "settings": {
              "vnext": [{
                "address": "example.com",
                "port": 443,
                "users": [{"id": "your-uuid", "encryption": "none"}]
              }]
            },
            "streamSettings": {
              "network": "ws",
              "security": "tls",
              "wsSettings": {"path": "/ws"}
            }
          }]
        }
        """.trimIndent()
    }
}