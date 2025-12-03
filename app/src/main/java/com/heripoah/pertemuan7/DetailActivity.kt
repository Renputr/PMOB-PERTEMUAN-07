package com.post158.postest7

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.android.material.appbar.MaterialToolbar
import com.heripoah.pertemuan7.R

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Toolbar
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarDetail)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        // Ambil data dari intent
        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val release = intent.getStringExtra("releaseDate")
        val cover = intent.getStringExtra("cover")
        val description = intent.getStringExtra("description")
        val pages = intent.getStringExtra("pages")
        val subtitle = intent.getStringExtra("subtitle")

        // Set ke TextView
        findViewById<TextView>(R.id.txtTitleDetail).text = title
        findViewById<TextView>(R.id.txtReleaseDetail).text = release
        findViewById<TextView>(R.id.txtOriginalTitleDetail).text = originalTitle
        findViewById<TextView>(R.id.txtDescriptionDetail).text = description
        findViewById<TextView>(R.id.txtPagesDetail).text = "Pages: $pages"

        // Load gambar
        Glide.with(this)
            .load(cover)
            .into(findViewById<ImageView>(R.id.imgDetailCover))
    }
}
