package com.heripoah.pertemuan7

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.heripoah.pertemuan7.databinding.ItemBookBinding

class BookAdapter(
	private var list: List<Book>,
	private val onClick: (Book) -> Unit   // ← tambahkan klik listener
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
		val binding = ItemBookBinding.inflate(
			LayoutInflater.from(parent.context),
			parent,
			false
		)
		return ViewHolder(binding)
	}

	override fun onBindViewHolder(holder: ViewHolder, position: Int) {
		holder.bind(list[position])
	}

	override fun getItemCount(): Int = list.size

	inner class ViewHolder(private val binding: ItemBookBinding)
		: RecyclerView.ViewHolder(binding.root) {

		fun bind(book: Book) {
			binding.txtTitle.text = book.title
			binding.txtRelease.text = book.releaseDate

			Glide.with(binding.root.context)
				.load(book.cover)
				.into(binding.imgCover)

			// ⬅ klik item
			binding.root.setOnClickListener {
				onClick(book)
			}
		}
	}
}
