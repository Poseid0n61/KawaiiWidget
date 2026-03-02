package com.kw

import android.content.Context

class Prefs(ctx: Context) {
    private val p = ctx.getSharedPreferences("kw", Context.MODE_PRIVATE)
    fun setChar(w:Int,v:Int) = p.edit().putInt("c$w",v).apply()
    fun getChar(w:Int) = p.getInt("c$w",0)
    fun setUri(w:Int,v:String?) = p.edit().putString("u$w",v).apply()
    fun getUri(w:Int) = p.getString("u$w",null)
    fun setMsg(w:Int,v:String) = p.edit().putString("m$w",v).apply()
    fun getMsg(w:Int) = p.getString("m$w", Data.all.getOrNull(getChar(w))?.msg ?: "Hello!") ?: "Hello!"
    fun setSc(w:Int,v:SC) = p.edit().putString("s$w",v.name).apply()
    fun getSc(w:Int) = try { SC.valueOf(p.getString("s$w",SC.INSTAGRAM.name)!!) } catch(e:Exception){SC.INSTAGRAM}
    fun setClock(w:Int,v:Boolean) = p.edit().putBoolean("cl$w",v).apply()
    fun getClock(w:Int) = p.getBoolean("cl$w",true)
    fun setShowMsg(w:Int,v:Boolean) = p.edit().putBoolean("sm$w",v).apply()
    fun getShowMsg(w:Int) = p.getBoolean("sm$w",true)
    fun getTapTime(w:Int) = p.getLong("tt$w",0L)
    fun setTapTime(w:Int,v:Long) = p.edit().putLong("tt$w",v).apply()
    fun del(w:Int) = p.edit().remove("c$w").remove("u$w").remove("m$w").remove("s$w").remove("cl$w").remove("sm$w").remove("tt$w").apply()
}
