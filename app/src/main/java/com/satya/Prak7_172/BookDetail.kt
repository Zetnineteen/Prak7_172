package com.satya.Prak7_172

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.satya.Prak7_172.databinding.BookDetailBinding

class BookDetail : AppCompatActivity() {

    private lateinit var binding: BookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = BookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val book = intent.getSerializableExtra("book") as Book

        Glide.with(this)
            .load(book.cover)
            .fitCenter()
            .into(binding.imgCoverDetail)

        binding.txtTitleDetail.text = book.title
        binding.txtOriginalDetail.text = book.originalTitle
        binding.txtReleaseDetail.text = book.releaseDate
        binding.txtDescDetail.text = book.description
        binding.txtPagesDetail.text = "Pages: ${book.pages}"
    }
}
