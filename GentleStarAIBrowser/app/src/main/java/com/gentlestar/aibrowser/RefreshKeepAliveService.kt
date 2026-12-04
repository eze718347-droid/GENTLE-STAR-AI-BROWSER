package com.gentlestar.aibrowser
import android.app.*
import android.content.Intent
import android.os.IBinder
import android.os.Build
class RefreshKeepAliveService:Service() {
 override fun onCreate() { super.onCreate()
  val id="gs_refresh"
  if(Build.VERSION.SDK_INT>=26) getSystemService(NotificationManager::class.java).createNotificationChannel(NotificationChannel(id,"Refresh status",NotificationManager.IMPORTANCE_LOW))
  val n=Notification.Builder(this,id).setContentTitle("GENTLE STAR AI BROWSER").setContentText("Refresh service active; Android may still throttle background WebView activity.").setSmallIcon(android.R.drawable.ic_popup_sync).setOngoing(true).build()
  startForeground(1,n)
 }
 override fun onStartCommand(i:Intent?,f:Int,s:Int)=START_STICKY
 override fun onBind(i:Intent?):IBinder?=null
}
