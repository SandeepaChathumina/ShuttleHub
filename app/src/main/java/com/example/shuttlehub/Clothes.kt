package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Clothes : AppCompatActivity() {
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

        val racketImage = findViewById<ImageView>(R.id.rackets_image)

        racketImage.setOnClickListener {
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
            Product("Yonex Men Round Neck T-shirt RM-H036-2839 EASY3S", "Rs 5,450.00", R.drawable.shirt1),
            Product("Yonex Tournament Polo Shirt 20750EX", "Rs 8,200.00", R.drawable.shirt2),
            Product("Yonex Team Crew Neck Shirt 16548", "Rs 7,800.00", R.drawable.shirt3),
            Product("Yonex Women Round Neck T-shirt 20694EX", "Rs 6,200.00", R.drawable.shirt4),
            Product("Yonex Men Sleeveless Training Shirt 16575", "Rs 4,800.00", R.drawable.shirt5),
            Product("Yonex Men Performance Polo 10445EX", "Rs 9,200.00", R.drawable.shirt6),
            Product("Yonex Team Dry-Fit T-shirt 20727", "Rs 6,900.00", R.drawable.shirt1),
            Product("Yonex Women Game Skirt 26048", "Rs 6,500.00", R.drawable.skirts),
            Product("Yonex Sports Cap AC-350", "Rs 3,200.00", R.drawable.cap)

        )

        recyclerView.adapter = ProductAdapter(productList)
    }
}
