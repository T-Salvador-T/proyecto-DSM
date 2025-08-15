package edu.udb.sv

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import edu.udb.sv.databinding.ActivityMainBinding
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import android.widget.SearchView

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var dogApiService: DogApiService
    private lateinit var mascotaAdapter: MascotaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl("https://dog.ceo/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        dogApiService = retrofit.create(DogApiService::class.java)

        // Inicializar el RecyclerView con un adaptador vacío
        mascotaAdapter = MascotaAdapter(
            mascotas = emptyList(),
            onDetailsClick = { /* Lógica para futura pantalla de detalles */ },
            onAdoptClick = { mascota ->
                // Lógica del clic en el botón "Adoptar"
                val intent = Intent(this, AdoptionActivity::class.java)
                intent.putExtra("mascota_seleccionada", mascota)
                startActivity(intent)
            }
        )

        binding.recyclerViewMascotas.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewMascotas.adapter = mascotaAdapter

        // Configurar la barra de búsqueda
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (!query.isNullOrEmpty()) {
                    fetchDogsByBreed(query)
                }
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                // Puedes implementar una búsqueda en tiempo real aquí si lo deseas
                return false
            }
        })

        // Llamada inicial para cargar perros aleatorios al abrir la app
        fetchRandomDogs()
    }

    private fun fetchRandomDogs() {
        lifecycleScope.launch {
            try {
                val response = dogApiService.getDogs()
                if (response.isSuccessful) {
                    val imageUrls = response.body()?.message ?: emptyList()
                    val mascotas = createMascotaList(imageUrls)
                    mascotaAdapter.updateData(mascotas)
                } else {
                    Toast.makeText(this@MainActivity, "Error al obtener perros aleatorios", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Log.e("MainActivity", "Error al obtener perros aleatorios: ${e.message}")
                Toast.makeText(this@MainActivity, "Error de conexión", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun fetchDogsByBreed(breed: String) {
        lifecycleScope.launch {
            try {
                val response = dogApiService.getDogsByBreed(breed)
                if (response.isSuccessful) {
                    val imageUrls = response.body()?.message ?: emptyList()
                    if (imageUrls.isNotEmpty()) {
                        val mascotas = createMascotaList(imageUrls)
                        mascotaAdapter.updateData(mascotas)
                    } else {
                        Toast.makeText(this@MainActivity, "No se encontraron perros de la raza '$breed'", Toast.LENGTH_SHORT).show()
                        mascotaAdapter.updateData(emptyList()) // Limpiar la lista si no hay resultados
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Raza no encontrada o error en la búsqueda", Toast.LENGTH_SHORT).show()
                    mascotaAdapter.updateData(emptyList())
                }
            } catch (e: Exception) {
                Log.e("MainActivity", "Error en la búsqueda por raza: ${e.message}")
                Toast.makeText(this@MainActivity, "Error de conexión", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun createMascotaList(imageUrls: List<String>): List<Mascota> {
        return imageUrls.mapIndexed { index, url ->
            val raza = url.split("/")[4].replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
            Mascota(
                id = (index + 1).toString(),
                nombre = "Perro ${index + 1}",
                especie = "perro",
                raza = raza,
                edad = (index % 5) + 1,
                genero = if (index % 2 == 0) "Macho" else "Hembra",
                descripcion = "Un perro de la Dog API",
                imagenUrl = url
            )
        }
    }
}