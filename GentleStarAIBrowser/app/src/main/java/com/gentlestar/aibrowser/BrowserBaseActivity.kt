package com.gentlestar.aibrowser

import android.app.Activity
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.*

abstract class BrowserBaseActivity : Activity() {
            private val h = Handler(Looper.getMainLooper())
                private var interval = 60000L
                    private var active = false
                        private lateinit var browser: WebView
                            private lateinit var status: TextView
                                private lateinit var address: EditText
                                    private lateinit var autoTapTarget: EditText
                                        private lateinit var autoTapToggle: CheckBox

                                            private val task = object : Runnable {
                                                        override fun run() {
                                                                            if (active) {
                                                                                                if (autoTapToggle.isChecked) {
                                                                                                                            autoTap()
                                                                                                }
                                                                                                                browser.reload()
                                                                                                                                h.postDelayed(this, interval)
                                                                            }
                                                        }
                                            }

                                                override fun onCreate(savedInstanceState: Bundle?) {
                                                                super.onCreate(savedInstanceState)
                                                                        val suffix = if (android.os.Build.VERSION.SDK_INT >= 28) "profile_${titleText()}" else null
                                                                                if (suffix != null) WebView.setDataDirectorySuffix(suffix)
                                                                                        build()
                                                }

                                                    private fun dp(value: Int): Int {
                                                                return (value * resources.displayMetrics.density).toInt()
                                                    }
                                                                                                }
                                                                            }
                                                        }
                                            }
}private fun build() {
            val root = LinearLayout(this).apply {
                        orientation = LinearLayout.VERTICAL
                                setBackgroundColor(Color.parseColor("#121212"))
                                        setPadding(dp(16), dp(32), dp(16), dp(16))
            }

                val title = TextView(this).apply {
                                text = titleText()
                                        setTextColor(Color.parseColor("#00FFCC"))
                                                textSize = 24f
                                                        gravity = Gravity.CENTER
                                                                setPadding(0, 0, 0, dp(16))
                }
                    root.addView(title)

                        val urlRow = LinearLayout(this).apply {
                                        orientation = LinearLayout.HORIZONTAL
                        }
                            
                                address = EditText(this).apply {
                                                hint = "Enter website URL"
                                                        setTextColor(Color.WHITE)
                                                                setHintTextColor(Color.GRAY)
                                                                        inputType = InputType.TYPE_TEXT_VARIATION_URI
                                                                                setSingleLine()
                                                                                        layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
                                                                                                background = GradientDrawable().apply {
                                                                                                                    setColor(Color.parseColor("#2A2A2A"))
                                                                                                                                cornerRadius = dp(8).toFloat()
                                                                                                                                            setPadding(dp(12), dp(12), dp(12), dp(12))
                                                                                                }
                                }
                                    urlRow.addView(address)

                                        val goBtn = Button(this).apply {
                                                        text = "GO"
                                                                setTextColor(Color.BLACK)
                                                                        background = GradientDrawable().apply {
                                                                                            setColor(Color.parseColor("#00FFCC"))
                                                                                                        cornerRadius = dp(8).toFloat()
                                                                        }
                                                                                setOnClickListener { openSite() }
                                        }
                                            urlRow.addView(goBtn)
                                                root.addView(urlRow)
                                                                                                }
            }
}    val controlRow = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                        setPadding(0, dp(16), 0, dp(16))
}

    val spinner = Spinner(this).apply {
                adapter = ArrayAdapter(this@BrowserBaseActivity, android.R.layout.simple_spinner_dropdown_item, arrayOf("15 seconds", "30 seconds", "1 minute", "5 minutes"))
                        setSelection(2)
                                onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                                                    override fun onNothingSelected(parent: AdapterView<*>?) {}
                                                                override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                                                                                        interval = when(position) {
                                                                                                                    0 -> 15000L
                                                                                                                                        1 -> 30000L
                                                                                                                                                            2 -> 60000L
                                                                                                                                                                                else -> 300000L
                                                                                        }
                                                                                                        if (active) { restart() }
                                                                }
                                }
                                        layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
    }
        controlRow.addView(spinner)

            val startBtn = Button(this).apply {
                        text = "START"
                                setTextColor(Color.WHITE)
                                        background = GradientDrawable().apply { setColor(Color.parseColor("#4CAF50")); cornerRadius = dp(8).toFloat() }
                                                setOnClickListener { startRefresh() }
            }
                controlRow.addView(startBtn)

                    val stopBtn = Button(this).apply {
                                text = "STOP"
                                        setTextColor(Color.WHITE)
                                                background = GradientDrawable().apply { setColor(Color.parseColor("#F44336")); cornerRadius = dp(8).toFloat() }
                                                        setOnClickListener { stopRefresh() }
                    }
                        controlRow.addView(stopBtn)
                            root.addView(controlRow)

                                val autoTapRow = LinearLayout(this).apply {
                                                orientation = LinearLayout.HORIZONTAL
                                                        gravity = Gravity.CENTER_VERTICAL
                                                                setPadding(0, 0, 0, dp(16))
                                }

                                    autoTapToggle = CheckBox(this).apply {
                                                text = "Auto-Tap:"
                                                        setTextColor(Color.WHITE)
                                    }
                                        autoTapRow.addView(autoTapToggle)

                                            autoTapTarget = EditText(this).apply {
                                                        hint = "Word to click (e.g. Claim)"
                                                                setTextColor(Color.WHITE)
                                                                        setHintTextColor(Color.GRAY)
                                                                                setSingleLine()
                                                                                        layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
                                                                                                background = GradientDrawable().apply {
                                                                                                                    setColor(Color.parseColor("#2A2A2A"))
                                                                                                                                cornerRadius = dp(8).toFloat()
                                                                                                                                            setPadding(dp(12), dp(8), dp(12), dp(8))
                                                                                                }
                                            }
                                                autoTapRow.addView(autoTapTarget)
                                                    root.addView(autoTapRow)

                                                        status = TextView(this).apply {
                                                                        text = "Status: Idle"
                                                                                setTextColor(Color.GRAY)
                                                                                        setPadding(0, 0, 0, dp(8))
                                                        }
                                                            root.addView(status)

                                                                browser = WebView(this).apply {
                                                                                settings.javaScriptEnabled = true
                                                                                        webViewClient = WebViewClient()
                                                                                                layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f)
                                                                                                        background = GradientDrawable().apply {
                                                                                                                            setColor(Color.WHITE)
                                                                                                                                        cornerRadius = dp(8).toFloat()
                                                                                                        }
                                                                }
                                                                    root.addView(browser)

                                                                        setContentView(root)
                                                                        }
                                                                                        }
                                                                }
                                }
}    private fun autoTap() {
                val targetWord = autoTapTarget.text.toString().trim()
                        if (targetWord.isEmpty()) return
                                
                                        val js = """
                                                    var elements = document.querySelectorAll('button, a, input, div, span');
                                                                for (var i = 0; i < elements.length; i++) {
                                                                                        var el = elements[i];
                                                                                                        if ((el.innerText && el.innerText.includes('$targetWord')) || (el.value && el.value.includes('$targetWord'))) {
                                                                                                                                    el.click();
                                                                                                                                                        break;
                                                                                                        }
                                                                }
                                                                        """.trimIndent()
                                                                                browser.evaluateJavascript(js, null)
}

    private fun openSite() {
                var url = address.text.toString().trim()
                        if (!url.startsWith("http")) url = "https://$url"
                                browser.loadUrl(url)
                                        status.text = "Status: Loaded $url"
    }

        private fun startRefresh() {
                        active = true
                                status.text = "Status: Auto-refresh ON"
                                        h.postDelayed(task, interval)
        }

            private fun restart() {
                        h.removeCallbacks(task)
                                if (active) h.postDelayed(task, interval)
            }

                private fun stopRefresh() {
                                active = false
                                        status.text = "Status: Auto-refresh OFF"
                                                h.removeCallbacks(task)
                }

                    override fun onDestroy() {
                                stopRefresh()
                                        super.onDestroy()
                    }

                        abstract fun titleText(): String
                        }
                                                                                                        }
                                                                }
} 
