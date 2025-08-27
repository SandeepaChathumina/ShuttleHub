package com.example.shuttlehub

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Racket1 : AppCompatActivity() {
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
            Product("Yonex Astrox 99 Pro", "Rs 49,900.00", R.drawable.bracket),
            Product("Yonex Nanoflare 1000Z", "Rs 47,500.00", R.drawable.bracket),
            Product("Yonex Voltric Z Force II", "Rs 42,000.00", R.drawable.bracket),
            Product("Yonex Arcsaber 11 Pro", "Rs 39,800.00", R.drawable.bracket),
            Product("Yonex Duora Z Strike", "Rs 37,500.00", R.drawable.bracket),
            Product("Yonex Astrox 88D Pro", "Rs 45,000.00", R.drawable.bracket),
            Product("Yonex Astrox Smash", "Rs 14,900.00", R.drawable.bracket),
            Product("Yonex Muscle Power 29 Lite", "Rs 9,800.00", R.drawable.bracket),
            Product("Astrox 88D", "Rs 19,800.00", R.drawable.bracket),
            Product("Yonex Nanoray Light 18i", "Rs 7,500.00", R.drawable.bracket)


        )

        recyclerView.adapter = ProductAdapter(productList)
    }
}
