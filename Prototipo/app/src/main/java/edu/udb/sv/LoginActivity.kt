package edu.udb.sv

// LoginActivity.kt

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import edu.udb.sv.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Botón de "Iniciar sesión"
        binding.loginButton.setOnClickListener {
            // Obtener el texto de los campos de correo y contraseña
            val email = binding.emailEditText.text.toString().trim()
            val password = binding.passwordEditText.text.toString().trim()

            // Validar si los campos no están vacíos
            if (email.isNotEmpty() && password.isNotEmpty()) {
                // Simulación de un inicio de sesión exitoso
                Toast.makeText(this, "Inicio de sesión exitoso", Toast.LENGTH_SHORT).show()
                // Navegar a la pantalla principal (MainActivity)
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish() // Cierra la actividad de login para que el usuario no pueda regresar con el botón "Atrás"
            } else {
                Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        // Botón de "Regístrate"
        binding.registerButton.setOnClickListener {
            // Navegar a la pantalla de registro (RegisterActivity)
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}