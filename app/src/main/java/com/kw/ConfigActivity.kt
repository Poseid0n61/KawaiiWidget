package com.kw

import android.appwidget.AppWidgetManager
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ConfigActivity : AppCompatActivity() {
    private var wId = -1
    private lateinit var p: Prefs
    private var selChar = 0; private var selUri: String? = null; private var selSc = SC.INSTAGRAM
    private lateinit var prevImg: ImageView; private lateinit var prevName: TextView
    private lateinit var prevCard: View; private lateinit var editMsg: EditText
    private lateinit var photoLbl: TextView; private lateinit var scSpin: Spinner
    private lateinit var swClock: Switch; private lateinit var swMsg: Switch

    private val pick = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            try { contentResolver.takePersistableUriPermission(it, Intent.FLAG_GRANT_READ_URI_PERMISSION) } catch(_:Exception){}
            selUri = it.toString(); prevImg.setImageURI(it)
            prevName.text = "Kendi fotografim"; photoLbl.text = "Fotograf secildi"
        }
    }

    override fun onCreate(s: Bundle?) {
        super.onCreate(s); setContentView(R.layout.activity_config)
        p = Prefs(this); setResult(RESULT_CANCELED)
        wId = intent?.extras?.getInt(AppWidgetManager.EXTRA_APPWIDGET_ID, -1) ?: -1
        prevImg = findViewById(R.id.prev_img); prevName = findViewById(R.id.prev_name)
        prevCard = findViewById(R.id.prev_card); editMsg = findViewById(R.id.edit_msg)
        photoLbl = findViewById(R.id.photo_lbl); scSpin = findViewById(R.id.sc_spin)
        swClock = findViewById(R.id.sw_clock); swMsg = findViewById(R.id.sw_msg)

        selChar = p.getChar(wId); selUri = p.getUri(wId); selSc = p.getSc(wId)
        editMsg.setText(p.getMsg(wId)); swClock.isChecked = p.getClock(wId); swMsg.isChecked = p.getShowMsg(wId)
        refresh()

        val rv = findViewById<RecyclerView>(R.id.char_rv)
        rv.layoutManager = GridLayoutManager(this, 3)
        rv.adapter = CharAdapter(Data.all, selChar) { c -> selChar=c.id; selUri=null; photoLbl.text=""; refresh() }

        val sce = Data.shortcuts.entries.toList()
        scSpin.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, sce.map{it.value})
        scSpin.setSelection(sce.indexOfFirst{it.key==selSc}.coerceAtLeast(0))
        scSpin.onItemSelectedListener = object: AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) { selSc=sce[pos].key }
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }
        findViewById<Button>(R.id.btn_photo).setOnClickListener { pick.launch("image/*") }
        findViewById<Button>(R.id.btn_save).setOnClickListener { save() }
    }

    private fun refresh() {
        val c = Data.all.getOrElse(selChar){Data.all[0]}
        if (selUri!=null) try{prevImg.setImageURI(Uri.parse(selUri))}catch(_:Exception){prevImg.setImageResource(c.res)}
        else { prevImg.setImageResource(c.res); prevName.text="${c.emoji} ${c.name}" }
        try { prevCard.setBackgroundColor(android.graphics.Color.parseColor(c.bg)) } catch(_:Exception){}
    }

    private fun save() {
        p.setChar(wId,selChar); p.setUri(wId,selUri); p.setSc(wId,selSc)
        p.setClock(wId,swClock.isChecked); p.setShowMsg(wId,swMsg.isChecked)
        p.setMsg(wId, editMsg.text.toString().ifBlank { Data.all.getOrNull(selChar)?.msg ?: "Hello!" })
        if (wId != -1) { WidgetProvider.update(this,AppWidgetManager.getInstance(this),wId); setResult(RESULT_OK,Intent().putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID,wId)) }
        Toast.makeText(this,"Kaydedildi!",Toast.LENGTH_SHORT).show(); finish()
    }
}

class CharAdapter(private val items:List<Char>, private var sel:Int, private val on:(Char)->Unit): RecyclerView.Adapter<CharAdapter.VH>() {
    inner class VH(v: View): RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.char_img)
        val name: TextView = v.findViewById(R.id.char_name)
        val cat: TextView = v.findViewById(R.id.char_cat)
        val card: View = v.findViewById(R.id.char_card)
    }
    override fun onCreateViewHolder(p: ViewGroup, t: Int) = VH(LayoutInflater.from(p.context).inflate(R.layout.item_char, p, false))
    override fun getItemCount() = items.size
    override fun onBindViewHolder(h: VH, pos: Int) {
        val c=items[pos]; h.img.setImageResource(c.res); h.name.text="${c.emoji} ${c.name}"; h.cat.text=c.cat
        h.card.isSelected=c.id==sel; h.card.alpha=if(c.id==sel)1f else 0.8f
        h.itemView.setOnClickListener { val old=sel; sel=c.id; notifyItemChanged(items.indexOfFirst{it.id==old}); notifyItemChanged(pos); on(c) }
    }
}
