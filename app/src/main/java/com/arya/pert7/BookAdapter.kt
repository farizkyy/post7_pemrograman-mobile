package com.arya.pert7

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.arya.pert7.databinding.ItemBookBinding

class BookAdapter(private val data: MutableList<Book>) :
    RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    fun updateData(newData: List<Book>) {
        data.clear()
        data.addAll(newData)
        notifyDataSetChanged()
    }

    inner class ViewHolder(val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(book: Book) {
            binding.tvTitle.text = book.title
            binding.tvDate.text = book.release_date
            Glide.with(binding.root).load(book.cover).into(binding.ivCover)

            binding.cardBook.setOnClickListener {
                val intent = Intent(binding.root.context, BookDetailActivity::class.java)
                intent.putExtra("book", book)
                binding.root.context.startActivity(intent)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(data[position])

    override fun getItemCount() = data.size
}