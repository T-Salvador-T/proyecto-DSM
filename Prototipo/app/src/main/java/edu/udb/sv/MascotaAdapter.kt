package edu.udb.sv

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import edu.udb.sv.databinding.ItemPetBinding

class MascotaAdapter(
    private var mascotas: List<Mascota>,
    private val onDetailsClick: (Mascota) -> Unit,
    private val onAdoptClick: (Mascota) -> Unit
) : RecyclerView.Adapter<MascotaAdapter.MascotaViewHolder>() {

    fun updateData(newMascotas: List<Mascota>) {
        mascotas = newMascotas
        notifyDataSetChanged()
    }

    class MascotaViewHolder(private val binding: ItemPetBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(mascota: Mascota, onDetailsClick: (Mascota) -> Unit, onAdoptClick: (Mascota) -> Unit) {
            // Asigna los datos
            binding.petDetailsTextView.text = "${mascota.raza} | ${mascota.genero}"

            // Cargar la imagen usando Glide
            Glide.with(binding.root.context)
                .load(mascota.imagenUrl)
                .into(binding.petImageView)


            binding.root.setOnClickListener {
                binding.adoptButton.visibility = if (binding.adoptButton.visibility == View.VISIBLE) {
                    View.GONE
                } else {
                    View.VISIBLE
                }
            }

            // Maneja el clic en el botón de "Adoptar"
            binding.adoptButton.setOnClickListener {
                onAdoptClick(mascota)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MascotaViewHolder {
        val binding = ItemPetBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MascotaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MascotaViewHolder, position: Int) {
        val mascota = mascotas[position]
        holder.bind(mascota, onDetailsClick, onAdoptClick)
    }

    override fun getItemCount(): Int = mascotas.size
}