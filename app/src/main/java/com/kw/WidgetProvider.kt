package com.kw

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.View
import android.widget.RemoteViews

class WidgetProvider : AppWidgetProvider() {
    override fun onUpdate(ctx: Context, mgr: AppWidgetManager, ids: IntArray) {
        for (id in ids) update(ctx, mgr, id)
    }
    override fun onReceive(ctx: Context, intent: Intent) {
        super.onReceive(ctx, intent)
        if (intent.action != "com.kw.TAP") return
        val w = intent.getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, -1)
        if (w == -1) return
        val p = Prefs(ctx)
        val now = System.currentTimeMillis()
        if (now - p.getTapTime(w) < 400L) {
            p.setTapTime(w, 0)
            ctx.startActivity(Intent(ctx, TapActivity::class.java).apply {
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, w)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            })
        } else {
            p.setTapTime(w, now)
            launch(ctx, p.getSc(w))
        }
    }
    override fun onDeleted(ctx: Context, ids: IntArray) { val p = Prefs(ctx); for (id in ids) p.del(id) }

    private fun launch(ctx: Context, sc: SC) {
        if (sc == SC.NONE) return
        val pm = ctx.packageManager
        val i: Intent? = when(sc) {
            SC.PHONE -> Intent(Intent.ACTION_DIAL).apply { flags = Intent.FLAG_ACTIVITY_NEW_TASK }
            SC.CAMERA -> Intent("android.media.action.STILL_IMAGE_CAMERA").apply { flags = Intent.FLAG_ACTIVITY_NEW_TASK }
            SC.SETTINGS -> Intent(android.provider.Settings.ACTION_SETTINGS).apply { flags = Intent.FLAG_ACTIVITY_NEW_TASK }
            SC.INSTAGRAM -> pm.getLaunchIntentForPackage("com.instagram.android")
            SC.TIKTOK -> pm.getLaunchIntentForPackage("com.zhiliaoapp.musically")
            SC.WHATSAPP -> pm.getLaunchIntentForPackage("com.whatsapp")
            SC.YOUTUBE -> pm.getLaunchIntentForPackage("com.google.android.youtube")
            SC.SPOTIFY -> pm.getLaunchIntentForPackage("com.spotify.music")
            SC.MESSAGES -> pm.getLaunchIntentForPackage("com.google.android.apps.messaging") ?: pm.getLaunchIntentForPackage("com.android.mms")
            SC.TWITTER -> pm.getLaunchIntentForPackage("com.twitter.android")
            SC.SNAPCHAT -> pm.getLaunchIntentForPackage("com.snapchat.android")
            SC.TELEGRAM -> pm.getLaunchIntentForPackage("org.telegram.messenger")
            SC.MAPS -> pm.getLaunchIntentForPackage("com.google.android.apps.maps")
            SC.CLOCK -> pm.getLaunchIntentForPackage("com.google.android.deskclock") ?: pm.getLaunchIntentForPackage("com.android.deskclock")
            SC.CALCULATOR -> pm.getLaunchIntentForPackage("com.google.android.calculator") ?: pm.getLaunchIntentForPackage("com.android.calculator2")
            else -> null
        }
        i?.let { it.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); try { ctx.startActivity(it) } catch(_:Exception){} }
    }

    companion object {
        fun update(ctx: Context, mgr: AppWidgetManager, w: Int) {
            val p = Prefs(ctx)
            val ch = Data.all.getOrElse(p.getChar(w)) { Data.all[0] }
            val v = RemoteViews(ctx.packageName, R.layout.widget_layout)
            try { v.setInt(R.id.root, "setBackgroundColor", android.graphics.Color.parseColor(ch.bg)) } catch(_:Exception){}
            val uri = p.getUri(w)
            if (uri != null) try { v.setImageViewUri(R.id.wimg, Uri.parse(uri)) } catch(_:Exception){ v.setImageViewResource(R.id.wimg, ch.res) }
            else v.setImageViewResource(R.id.wimg, ch.res)
            v.setViewVisibility(R.id.wclock, if (p.getClock(w)) View.VISIBLE else View.GONE)
            v.setViewVisibility(R.id.wmsg, if (p.getShowMsg(w)) View.VISIBLE else View.GONE)
            v.setTextViewText(R.id.wmsg, p.getMsg(w))
            val pi = PendingIntent.getBroadcast(ctx, w,
                Intent(ctx, WidgetProvider::class.java).apply { action="com.kw.TAP"; putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,w) },
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            v.setOnClickPendingIntent(R.id.root, pi)
            mgr.updateAppWidget(w, v)
        }
    }
}
