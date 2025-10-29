package com.example.tugas2

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class PengunjungAdapter(
    private val context: Context,
    private val listPengunjung: List<Pengunjung>
) : RecyclerView.Adapter<PengunjungAdapter.ViewHolder>() {

    private val inflater: LayoutInflater = LayoutInflater.from(context)

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView), View.OnClickListener {

        val foto: ImageView = itemView.findViewById(R.id.iv_foto)
        val username: TextView = itemView.findViewById(R.id.tv_name)
        val jabatan: TextView = itemView.findViewById(R.id.tv_jabatan)

        init {
            itemView.setOnClickListener(this)
        }

        override fun onClick(v: View?) {
            val position = adapterPosition
            if (position != RecyclerView.NO_POSITION) {
                val pengunjung = listPengunjung[position]

                val intent = Intent(context, DetailActivity::class.java)
                intent.putExtra("DATA_PENGUNJUNG", pengunjung)
                context.startActivity(intent)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = inflater.inflate(R.layout.list_pengunjung, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pengunjung = listPengunjung[position] // Ini adalah data class

        // "pengunjung.foto" dkk sekarang VALID
        holder.foto.setImageResource(pengunjung.foto)
        holder.username.text = pengunjung.username // Tampilkan username
        holder.jabatan.text = pengunjung.jabatan
    }

    override fun getItemCount(): Int = listPengunjung.size
}