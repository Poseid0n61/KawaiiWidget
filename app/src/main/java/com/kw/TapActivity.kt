package com.kw

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.appwidget.AppWidgetManager
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.abs
import kotlin.random.Random

class TapActivity : AppCompatActivity() {
    private lateinit var root: FrameLayout
    private lateinit var img: ImageView
    private val h = Handler(Looper.getMainLooper())

    override fun onCreate(s: Bundle?) {
        super.onCreate(s)
        window.setBackgroundDrawableResource(android.R.color.transparent)
        val w = intent.getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, -1)
        val p = Prefs(this)
        val ch = Data.all.getOrElse(p.getChar(w)) { Data.all[0] }

        root = FrameLayout(this)
        root.setBackgroundColor(Color.parseColor("#88000000"))
        img = ImageView(this).apply { scaleType = ImageView.ScaleType.FIT_CENTER }
        val uri = p.getUri(w)
        if (uri != null) try { img.setImageURI(Uri.parse(uri)) } catch(_:Exception){ img.setImageResource(ch.res) }
        else img.setImageResource(ch.res)
        val dp = resources.displayMetrics.density
        val sz = (dp*180).toInt()
        root.addView(img, FrameLayout.LayoutParams(sz, sz).also { it.gravity = Gravity.CENTER })

        val tv = TextView(this).apply {
            text = ch.wake; textSize = 16f; setTextColor(Color.WHITE)
            setPadding(32,16,32,16); setBackgroundColor(Color.parseColor("#BB000000"))
        }
        root.addView(tv, FrameLayout.LayoutParams(FrameLayout.LayoutParams.WRAP_CONTENT, FrameLayout.LayoutParams.WRAP_CONTENT).also {
            it.gravity = Gravity.CENTER_HORIZONTAL or Gravity.BOTTOM
            it.bottomMargin = (dp*80).toInt()
        })
        root.setOnClickListener { finish() }
        setContentView(root)

        img.scaleX=0f; img.scaleY=0f
        img.animate().scaleX(1f).scaleY(1f).setDuration(250).withEndAction { play(ch) }.start()
        h.postDelayed({ finish() }, 3000)
    }

    private fun play(ch: Char) {
        when(ch.anim) {
            Anim.WAKE_UP -> { AnimatorSet().apply { playSequentially(
                ObjectAnimator.ofFloat(img,"rotation",0f,-15f).setDuration(200),
                ObjectAnimator.ofFloat(img,"rotation",-15f,15f).setDuration(300),
                ObjectAnimator.ofFloat(img,"rotation",15f,0f).setDuration(200)) }.start(); spawn("💤😪",3) }
            Anim.SUPER_HAPPY -> { ValueAnimator.ofFloat(0f,-80f,0f,-50f,0f).apply { duration=1000; addUpdateListener { img.translationY=it.animatedValue as Float } }.start(); spawn("⭐💗✨",7) }
            Anim.DIZZY -> { ObjectAnimator.ofFloat(img,"rotation",0f,720f).setDuration(1200).start(); spawn("💫🌀",5) }
            Anim.BOUNCE -> { ValueAnimator.ofFloat(0f,1f).apply { duration=1200; repeatCount=1; addUpdateListener { v -> val t=v.animatedValue as Float; img.translationY=-40f*abs(Math.sin(t*Math.PI*4)).toFloat(); img.rotation=15f*Math.sin(t*Math.PI*4).toFloat() } }.start(); spawn("🎵🎶",5) }
            Anim.SPIN_JUMP -> { AnimatorSet().apply { playSequentially(AnimatorSet().also { s -> s.playTogether(ObjectAnimator.ofFloat(img,"rotation",0f,360f).setDuration(500),ObjectAnimator.ofFloat(img,"translationY",0f,-100f).setDuration(500)) },ObjectAnimator.ofFloat(img,"translationY",-100f,0f).setDuration(300)) }.start(); spawn("🌸✨",5) }
            Anim.SHY -> { ObjectAnimator.ofFloat(img,"translationX",0f,30f,20f,35f,30f).setDuration(800).start(); spawn("😳💕",4) }
            Anim.ANGRY -> { ObjectAnimator.ofFloat(img,"translationX",0f,-25f,25f,-20f,20f,0f).setDuration(800).start(); spawn("💢🔥",5) }
            Anim.FLOAT_UP -> { ObjectAnimator.ofFloat(img,"translationY",0f,-100f).setDuration(1200).start(); spawn("✨⭐",6) }
            Anim.LOVE -> { AnimatorSet().apply { playTogether(ObjectAnimator.ofFloat(img,"scaleX",1f,1.3f,1f).setDuration(700),ObjectAnimator.ofFloat(img,"scaleY",1f,1.3f,1f).setDuration(700)) }.start(); spawn("💗💖💕",9) }
            Anim.SHAKE_FALL -> { AnimatorSet().apply { playSequentially(ObjectAnimator.ofFloat(img,"translationX",0f,-30f,30f,-20f,20f,0f).setDuration(700),AnimatorSet().also { s -> s.playTogether(ObjectAnimator.ofFloat(img,"translationY",0f,280f).setDuration(400),ObjectAnimator.ofFloat(img,"alpha",1f,0f).setDuration(350)) }) }.start(); spawn("😵💫",4); h.postDelayed({img.translationY=0f;img.alpha=1f},1800) }
        }
    }

    private fun spawn(emojis: String, count: Int) {
        val list = emojis.filter { !it.isWhitespace() }.map { it.toString() }
        val dm = resources.displayMetrics
        repeat(count) { i ->
            h.postDelayed({
                val tv = TextView(this).apply { text=list[i%list.size]; textSize=22f; x=dm.widthPixels/2f+Random.nextFloat()*160-80; y=dm.heightPixels/2f+Random.nextFloat()*80-40 }
                root.addView(tv)
                tv.animate().translationYBy(-180f-Random.nextFloat()*80).translationXBy(Random.nextFloat()*80-40).alpha(0f).setDuration(900).withEndAction{root.removeView(tv)}.start()
            }, i*100L)
        }
    }

    override fun finish() { super.finish(); overridePendingTransition(0,0) }
}
