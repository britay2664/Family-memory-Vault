package com.example.familymemoryvault
import android.os.Bundle
import android.content.Intent
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged

// Brian Taylor 12/06/2026
class MainActivity : AppCompatActivity() {
    private lateinit var db: MemoryDatabaseHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        db = MemoryDatabaseHelper(this)
        findViewById<android.view.View>(R.id.btnAddMemory).setOnClickListener {
            startActivity(Intent(this, MemoryEditorActivity::class.java))
        }
        findViewById<EditText>(R.id.etSearchMemories).doAfterTextChanged { render() }

    }
    override fun onResume() { super.onResume(); render() }
    private fun dp(n: Int) = (n * resources.displayMetrics.density + .5f).toInt()
    private fun render() {
        val list = findViewById<LinearLayout>(R.id.memoryList)
        val query = findViewById<EditText>(R.id.etSearchMemories).text.toString().trim()
        list.removeAllViews()
        val memories = db.all().filter { m -> listOf(m.title,m.member,m.story).any { it.contains(query,true) } }
        if (memories.isEmpty()) list.addView(TextView(this).apply {
            text = if(query.isEmpty()) "No memories yet. Add your first memory!" else "No matching memories."
            setTextColor(getColor(R.color.ink)); textSize = 16f
        })
        for (m in memories) {
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setBackgroundResource(R.drawable.vault_card)
                setPadding(dp(12),dp(12),dp(12),dp(12))
                layoutParams = LinearLayout.LayoutParams(-1,-2).apply { bottomMargin = dp(14) }
                isFocusable = true
                setOnClickListener { startActivity(Intent(this@MainActivity, MemoryDetailActivity::class.java).putExtra(EXTRA_MEMORY_ID,m.id)) }
            }
            card.addView(TextView(this).apply { text=m.title; textSize=18f; setTextColor(getColor(R.color.ink)); setTypeface(null,android.graphics.Typeface.BOLD) })
            card.addView(TextView(this).apply { text="${m.date} \u2022 ${m.member}"; textSize=16f; setTextColor(getColor(R.color.ink)); setPadding(0,dp(8),0,0) })
            list.addView(card)
        }
    }

    override fun onDestroy() { db.close(); super.onDestroy() }
}