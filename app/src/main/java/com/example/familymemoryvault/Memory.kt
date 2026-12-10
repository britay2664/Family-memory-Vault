package com.example.familymemoryvault
data class Memory(val id: Long, val title: String, val member: String, val date: String, val story: String)
const val EXTRA_MEMORY_ID = "memory_id"