package com.example.familymemoryvault
import android.os.Bundle
import android.content.Intent
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
class MemoryDetailActivity : AppCompatActivity() {
    private lateinit var db: MemoryDatabaseHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_memory_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        db = MemoryDatabaseHelper(this)
        val id = intent.getLongExtra(EXTRA_MEMORY_ID,0L)
        findViewById<android.view.View>(R.id.btnEditMemory).setOnClickListener {
            startActivity(Intent(this,MemoryEditorActivity::class.java).putExtra(EXTRA_MEMORY_ID,id))
        }
        findViewById<android.view.View>(R.id.btnDeleteMemory).setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(this).setTitle("Delete memory?")
                .setMessage("This memory will be permanently deleted.")
                .setNegativeButton("Cancel",null).setPositiveButton("Delete") { _, _ ->
                    if(db.delete(id)) { Toast.makeText(this,"Memory deleted",Toast.LENGTH_SHORT).show(); finish() }
                    else Toast.makeText(this,"Memory no longer exists",Toast.LENGTH_SHORT).show()
                }.show()
        }

    }
    override fun onResume() {
        super.onResume()
        val m = db.get(intent.getLongExtra(EXTRA_MEMORY_ID,0L))
        if(m == null) { finish(); return }
        findViewById<TextView>(R.id.tvMemoryTitle).text=m.title
        findViewById<TextView>(R.id.tvMemoryDate).text=m.date
        findViewById<TextView>(R.id.tvFamilyMember).text="Family member: ${m.member}"
        findViewById<TextView>(R.id.tvMemoryStory).text=m.story
    }

    override fun onDestroy() { db.close(); super.onDestroy() }
}