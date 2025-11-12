package com.example.exam

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MyCartActivity : AppCompatActivity() {
    private var pricePerUnit: Int = 0
    private var quantity: Int = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_my_cart)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvProductPrice = findViewById<TextView>(R.id.tvProductPrice)
        val ivMinus = findViewById<ImageView>(R.id.ivMinus)
        val ivPlus = findViewById<ImageView>(R.id.ivPlus)
        val tvQuantity = findViewById<TextView>(R.id.tvQuantity)
        val tvTotalAmount = findViewById<TextView>(R.id.tvTotalAmount)
        val tvSubtotal = findViewById<TextView>(R.id.tvSubtotal)
        val ivPlaceOrder = findViewById<AppCompatButton>(R.id.ivPlaceOrder)
        val ivGoBack = findViewById<ImageButton>(R.id.ivGoBack)

        pricePerUnit = intent?.getIntExtra("extraPrice", 0) ?: 0
        if (pricePerUnit <= 0) {
            pricePerUnit = 120
        }

        tvProductPrice.text = "$pricePerUnit$"
        tvQuantity.text = quantity.toString()
        tvSubtotal.text = "Subtotal ($quantity item)"
        updateTotal(tvTotalAmount)

        ivPlus.setOnClickListener {
            quantity += 1
            tvQuantity.text = quantity.toString()
            tvSubtotal.text = "Subtotal ($quantity item)"
            updateTotal(tvTotalAmount)
        }

        ivMinus.setOnClickListener {
            if (quantity > 1) {
                quantity -= 1
                tvQuantity.text = quantity.toString()
                tvSubtotal.text = "Subtotal ($quantity item)"
                updateTotal(tvTotalAmount)
            }
        }

        ivPlaceOrder.setOnClickListener {
            val intent = Intent(this, SuccessfulActivity::class.java)
            intent.putExtra("EXTRA_ORDER_TOTAL", pricePerUnit * quantity)
            startActivity(intent)
            finish()
        }

        ivGoBack.setOnClickListener {
            this.finish()
        }
    }

    private fun updateTotal(textViewTotal: TextView) {
        val total = pricePerUnit * quantity
        textViewTotal.text = "$total$"
    }
}