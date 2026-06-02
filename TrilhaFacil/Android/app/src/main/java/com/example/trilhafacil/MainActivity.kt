package com.example.trilhafacil

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val txtTitulo = findViewById<TextView>(R.id.textView)
        val editTextText = findViewById<EditText>(R.id.editTextText)
        val btnPlanejar = findViewById<Button>(R.id.button)

        btnPlanejar.setOnClickListener{
            val nomeTrilha = editTextText.text.toString().trim()

            if(nometrilha.isEmpty()){
                Toast.makeText(this, "Por favor, digite o nome de uma trilha!", Toast.LENGTH_SHORT).show()
            } else{
                txtTitulo.text = "Próxima aventura: $nomeTrilha"

                Toast.makeText(this,"Trilha '$nomeTrilha' planejada com sucesso", Toast.LENGTH_LONG).show()

                editNomeTrilha.text.clear()
            }
        }


        }
    }
