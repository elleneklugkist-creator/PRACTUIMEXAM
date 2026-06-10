package com.example.practuimexam

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity3 : AppCompatActivity() {

    private val TAG = "MainActivity3"

    private lateinit var txtGearList: TextView
    private lateinit var btnBackToBase: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.d(TAG, "Gear list screen loaded")

        // Bind views
        txtGearList   = findViewById(R.id.txtGearList)
        btnBackToBase = findViewById(R.id.btnBackToBase)

        // Build and display the full gear checklist
        showGearList()

        // Back to Base button returns to the Main Screen
        btnBackToBase.setOnClickListener {
            Log.d(TAG, "Back to Base clicked")
            finish()
        }
    }

    // Loops through all parallel arrays and builds the gear checklist text
    private fun showGearList() {
        val listBuilder = StringBuilder()

        // Use a loop to display each item from the parallel arrays
        for (i in MainActivity2.itemNames.indices) {
            listBuilder.append("Item ${i + 1}\n")
            listBuilder.append("Name     : ${MainActivity2.itemNames[i]}\n")
            listBuilder.append("Category : ${MainActivity2.categories[i]}\n")
            listBuilder.append("Quantity : ${MainActivity2.quantities[i]}\n")
            listBuilder.append("Notes    : ${MainActivity2.comments[i]}\n")
            listBuilder.append("-----------------------------\n")
        }

        // Show a message if no items have been added yet
        if (MainActivity2.itemNames.isEmpty()) {
            listBuilder.append("No items added yet.\nGo back and add some gear!")
        }

        txtGearList.text = listBuilder.toString()
        Log.d(TAG, "Displayed ${MainActivity2.itemNames.size} items")
    }
}