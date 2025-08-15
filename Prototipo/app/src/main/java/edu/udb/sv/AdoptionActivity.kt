package edu.udb.sv

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import edu.udb.sv.databinding.ActivityAdoptionBinding

class AdoptionActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAdoptionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdoptionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtener el objeto Mascota del Intent
        val mascota = intent.getSerializableExtra("mascota_seleccionada") as Mascota

        // Mostrar los datos en las vistas
        binding.petDetailsTextView.text = "Raza: ${mascota.raza}"
        Glide.with(this)
            .load(mascota.imagenUrl)
            .into(binding.petImageView)

        // Lógica del botón para enviar el formulario
        binding.sendFormButton.setOnClickListener {
            // Aquí se simula el envío del formulario.
            val nombre = binding.nameEditText.text.toString()
            val direccion = binding.addressEditText.text.toString()
            val mensaje = binding.messageEditText.text.toString()

            if (nombre.isNotEmpty() && direccion.isNotEmpty() && mensaje.isNotEmpty()) {
                Toast.makeText(this, "Solicitud de adopción enviada para ${mascota.nombre}", Toast.LENGTH_LONG).show()
                finish() // Cierra la actividad para volver a la pantalla anterior
            } else {
                Toast.makeText(this, "Por favor, completa todos los campos del formulario", Toast.LENGTH_SHORT).show()
            }
        }
    }
}