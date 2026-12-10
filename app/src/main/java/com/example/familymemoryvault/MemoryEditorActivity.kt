package com.example.familymemoryvault
import android.os.Bundle
import android.content.Intent
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
class MemoryEditorActivity : AppCompatActivity() {
    private lateinit var db: MemoryDatabaseHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_memory_editor)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        db = MemoryDatabaseHelper(this)
        val id = intent.getLongExtra(EXTRA_MEMORY_ID,0L)
        val title = findViewById<EditText>(R.id.etMemoryTitle)
        val date = findViewById<EditText>(R.id.etMemoryDate)
        val member = findViewById<EditText>(R.id.etFamilyMember)
        val story = findViewById<EditText>(R.id.etMemoryStory)
        date.isFocusable = false
        date.hint = "YYYY-MM-DD (tap to select)"
        if (id != 0L) {
            val m = db.get(id)
            if (m == null) { finish(); return }
            findViewById<TextView>(R.id.editorHeading).text = "Edit memory"
            if (savedInstanceState == null) {
                title.setText(m.title); date.setText(m.date); member.setText(m.member); story.setText(m.story)
            }
        }
        date.setOnClickListener {
            val cal = java.util.Calendar.getInstance()
            val parts = date.text.toString().split("-").mapNotNull { it.toIntOrNull() }
            if(parts.size == 3) cal.set(parts[0],parts[1]-1,parts[2])
            android.app.DatePickerDialog(this, { _, y, month, day ->
                date.setText(String.format(java.util.Locale.US,"%04d-%02d-%02d",y,month+1,day))
                date.error = null
            },cal.get(java.util.Calendar.YEAR),cal.get(java.util.Calendar.MONTH),cal.get(java.util.Calendar.DAY_OF_MONTH)).show()
        }
        findViewById<android.view.View>(R.id.btnSaveMemory).setOnClickListener {
            val fields = listOf(title,date,member,story)
            val missing = fields.filter { it.text.toString().isBlank() }
            if(missing.isNotEmpty()) {
                missing.forEach { it.error = "Required" }
                Toast.makeText(this,"Complete all fields",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            try {
                if(db.save(Memory(id,title.text.toString().trim(),member.text.toString().trim(),date.text.toString(),story.text.toString().trim()))) {
                    Toast.makeText(this,"Memory saved",Toast.LENGTH_SHORT).show(); finish()
                } else Toast.makeText(this,"Memory no longer exists",Toast.LENGTH_LONG).show()
            } catch(e: android.database.SQLException) { Toast.makeText(this,"Unable to save memory",Toast.LENGTH_LONG).show() }
        }

    }

    override fun onDestroy() { db.close(); super.onDestroy() }
}