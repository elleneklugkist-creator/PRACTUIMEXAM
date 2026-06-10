package com.example.practuimexam

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {

    private val TAG = "MainActivity2"

    private lateinit var txtTotalItems: TextView
    private lateinit var etItemName: EditText
    private lateinit var radioGroupCategory: RadioGroup
    private lateinit var txtCategoryError: TextView
    private lateinit var etQuantity: EditText
    private lateinit var etComments: EditText
    private lateinit var btnSaveItem: Button
    private lateinit var btnViewList: Button

    // Parallel arrays to store all gear data
    companion object {
        val itemNames  = mutableListOf("Tent⛺", "Marshmallows🤩", "Flashlight🔦🔦🔦")
        val categories = mutableListOf("Shelter🛖👌", "Food🍔🍟🍕🤤", "Safety😇😌")
        val quantities = mutableListOf(1, 3, 2)
        val comments   = mutableListOf("4-person waterproof", "For S'mores (Mega size)", "Check batteries (AA)")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        Log.d(TAG, "Main screen loaded")


        txtTotalItems      = findViewById(R.id.txtTotalItems)
        etItemName         = findViewById(R.id.etItemName)
        radioGroupCategory = findViewById(R.id.radioGroupCategory)
        txtCategoryError   = findViewById(R.id.txtCategoryError)
        etQuantity         = findViewById(R.id.etQuantity)
        etComments         = findViewById(R.id.etComments)
        btnSaveItem        = findViewById(R.id.btnSaveItem)
        btnViewList        = findViewById(R.id.btnViewList)

        // Show total on launch
        showTotal()

        // Save item when user taps Save
        btnSaveItem.setOnClickListener {
            Log.d(TAG, "Save button clicked")
            saveItem()
        }


    }

    // Refresh the total whenever the user returns to this screen
    override fun onResume() {
        super.onResume()
        showTotal()
    }

    // Uses a loop to add up all quantities and display the total
    private fun showTotal() {
        var total = 0
        for (i in quantities.indices) {
            total += quantities[i]
        }
        txtTotalItems.text = "Total Items Packed: $total"
        Log.d(TAG, "Total items packed: $total")
    }

    // Reads, validates, then saves inputs into the parallel arrays
    private fun saveItem() {
        val name    = etItemName.text.toString().trim()
        val qtyText = etQuantity.text.toString().trim()
        val comment = etComments.text.toString().trim()

        // Error handling — item name
        if (name.isEmpty()) {
            etItemName.error = "Please enter an item name"
            Log.d(TAG, "Validation failed: name is empty")
            return
        }

        // Error handling — category (RadioGroup returns -1 if nothing is selected)
        val selectedId = radioGroupCategory.checkedRadioButtonId
        if (selectedId == -1) {
            txtCategoryError.text = "Please select a category"
            Log.d(TAG, "Validation failed: no category selected")
            return
        }
        txtCategoryError.text = ""

        // Read the text of whichever RadioButton the user selected
        val category = findViewById<RadioButton>(selectedId).text.toString()

        // Error handling — quantity
        if (qtyText.isEmpty()) {
            etQuantity.error = "Please enter a quantity"
            Log.d(TAG, "Validation failed: quantity is empty")
            return
        }

        val qty = qtyText.toIntOrNull()
        if (qty == null || qty <= 0) {
            etQuantity.error = "Quantity must be a number greater than 0"
            Log.d(TAG, "Validation failed: invalid quantity")
            return
        }

        // Add the new item to all four parallel arrays at the same index
        itemNames.add(name)
        categories.add(category)
        quantities.add(qty)
        comments.add(comment)

        Log.d(TAG, "Item saved: $name | $category | $qty | $comment")
        Toast.makeText(this, "$name added to your pack!", Toast.LENGTH_SHORT).show()

        // Clear all fields and reset the RadioGroup ready for the next entry
        etItemName.text.clear()
        radioGroupCategory.clearCheck()
        etQuantity.text.clear()
        etComments.text.clear()

        // Update the total after saving
        showTotal()

        // Navigate to the gear list screen
        btnViewList.setOnClickListener {
            Log.d(TAG, "View List button clicked")
            val intent = Intent(this, MainActivity3::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}