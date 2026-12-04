package com.gentlestar.aibrowser
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState)
  val l=LinearLayout(this).apply { orientation=1; gravity=Gravity.CENTER; setPadding(24,30,24,30); setBackgroundColor(Color.rgb(4,18,11)) }
  l.addView(TextView(this).apply { text="✦ GENTLE STAR AI BROWSER ✦"; textSize=25f; gravity=Gravity.CENTER; setTextColor(Color.rgb(0,230,118)); setPadding(0,20,0,25) })
  l.addView(btn("OPEN ACCOUNT 1") { startActivity(Intent(this,AccountOneActivity::class.java)) })
  l.addView(btn("OPEN ACCOUNT 2") { startActivity(Intent(this,AccountTwoActivity::class.java)) })
  l.addView(TextView(this).apply { text="Two isolated sessions • Auto-refresh • Safe assistant\n\nNever sends, replies to, or posts messages.\nBackground refresh is experimental and device-dependent."; gravity=Gravity.CENTER; setTextColor(Color.LTGRAY); setPadding(8,24,8,8) })
  setContentView(l)
 }
 private fun btn(s:String, f:()->Unit)=Button(this).apply { text=s; setOnClickListener { f() } }
}
