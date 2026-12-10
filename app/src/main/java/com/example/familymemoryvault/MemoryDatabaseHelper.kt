package com.example.familymemoryvault
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class MemoryDatabaseHelper(context: Context) : SQLiteOpenHelper(context, "family_memory_vault.db", null, 1) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE memories (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, family_member TEXT NOT NULL, memory_date TEXT NOT NULL, description TEXT NOT NULL, created_at TEXT DEFAULT CURRENT_TIMESTAMP, updated_at TEXT DEFAULT CURRENT_TIMESTAMP)")
    }
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        error("No migration defined")
    }
    private fun values(m: Memory) = ContentValues().apply {
        put("title", m.title); put("family_member", m.member)
        put("memory_date", m.date); put("description", m.story)
    }
    fun save(m: Memory): Boolean = if (m.id == 0L) {
        writableDatabase.insertOrThrow("memories", null, values(m)) > 0
    } else {
        val v = values(m).apply { put("updated_at", java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.US).apply { timeZone = java.util.TimeZone.getTimeZone("UTC") }.format(java.util.Date())) }
        writableDatabase.update("memories", v, "id=?", arrayOf(m.id.toString())) == 1
    }
    fun all(): List<Memory> = readableDatabase.rawQuery("SELECT id,title,family_member,memory_date,description FROM memories ORDER BY memory_date DESC,id DESC", null).use { c ->
        buildList { while(c.moveToNext()) add(Memory(c.getLong(0),c.getString(1),c.getString(2),c.getString(3),c.getString(4))) }
    }
    fun get(id: Long): Memory? = readableDatabase.rawQuery("SELECT id,title,family_member,memory_date,description FROM memories WHERE id=?", arrayOf(id.toString())).use { c ->
        if(c.moveToFirst()) Memory(c.getLong(0),c.getString(1),c.getString(2),c.getString(3),c.getString(4)) else null
    }
    fun delete(id: Long) = writableDatabase.delete("memories", "id=?", arrayOf(id.toString())) == 1
}