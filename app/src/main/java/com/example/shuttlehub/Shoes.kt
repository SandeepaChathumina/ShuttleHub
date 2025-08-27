package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Shoes : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_racket1)

        val cartIcon = findViewById<ImageView>(R.id.cart_icon)

        cartIcon.setOnClickListener {
            val intent = Intent(this, Cart::class.java)
            startActivity(intent)
            finish()
        }

        val logo = findViewById<ImageView>(R.id.logo)

        logo.setOnClickListener {
            val intent = Intent(this, AboutUs::class.java)
            startActivity(intent)
            finish()
        }

        val profileIcon = findViewById<ImageView>(R.id.profile_icon)

        profileIcon.setOnClickListener {
            val intent = Intent(this, Userprofile::class.java)
            startActivity(intent)
            finish()
        }

        val homeIcon = findViewById<ImageView>(R.id.home_icon)

        homeIcon.setOnClickListener {
            val intent = Intent(this, Home::class.java)
            startActivity(intent)
            finish()
        }

        val racketsImage = findViewById<ImageView>(R.id.rackets_image)

        racketsImage.setOnClickListener {
            val intent = Intent(this, Racket1::class.java)
            startActivity(intent)
            finish()
        }

        val clothesImage = findViewById<ImageView>(R.id.clothes_image)

        clothesImage.setOnClickListener {
            val intent = Intent(this, Clothes::class.java)
            startActivity(intent)
            finish()
        }

        val shoesImage = findViewById<ImageView>(R.id.shoes_image)

        shoesImage.setOnClickListener {
            val intent = Intent(this, Shoes::class.java)
            startActivity(intent)
            finish()
        }


        val recyclerView = findViewById<RecyclerView>(R.id.product_recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val productList = listOf(
            Product("Yonex Power Cusion 6523", "Rs 16,450.00", R.drawable.shoe1),
            Product("Yonex Power Cushion 65 Z3 Men", "Rs 28,500.00", R.drawable.shoe2),
            Product("Yonex Power Cushion Aerus Z Men", "Rs 32,900.00", R.drawable.shoe3),
            Product("Yonex Power Cushion Comfort Z3 Men", "Rs 30,500.00", R.drawable.shoe4),
            Product("Yonex Power Cushion Eclipsion Z Women", "Rs 27,800.00", R.drawable.shoe5),
            Product("Yonex Power Cushion Cascade Drive", "Rs 24,900.00", R.drawable.shoe6),
            Product("Yonex Power Cushion 65X3 Wide", "Rs 26,500.00", R.drawable.shoe7),
            Product("Yonex Power Cushion Aerus Z Women", "Rs 29,800.00", R.drawable.shoe1),
            Product("Yonex Power Cushion SHB 65R3", "Rs 22,500.00", R.drawable.shoe4),
            Product("Yonex Power Cushion Infinity", "Rs 34,900.00", R.drawable.shoe7)


        )

        recyclerView.adapter = ProductAdapter(productList)

    }
}