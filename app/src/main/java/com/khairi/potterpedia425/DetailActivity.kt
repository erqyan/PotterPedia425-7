package com.example.potterpedia425

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.potterpedia425.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val pages = intent.getIntExtra("pages", 0)
        val cover = intent.getStringExtra("cover")

        binding.tvDetailTitle.text = title
        binding.tvDetailOriginalTitle.text = "Original title: $originalTitle"
        binding.tvDetailDate.text = "Release: $releaseDate"
        binding.tvDetailPages.text = if (pages > 0) "$pages pages" else ""
        binding.tvDetailDesc.text = description

        Glide.with(this)
            .load(cover)
            .centerCrop()
            .into(binding.imgDetailCover)
    }
}
