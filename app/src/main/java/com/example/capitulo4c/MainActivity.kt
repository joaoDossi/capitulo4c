package com.example.capitulo4c

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.capitulo4c.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.botao.setOnClickListener {
            //recebendo idade
            val idade = binding.caixadetexto.text.toString().toIntOrNull()
            if (idade != null){
                Toast.makeText(this,"Idade $idade",Toast.LENGTH_SHORT).show()
            }else{
                Toast.makeText(this,"Idade invalida",Toast.LENGTH_SHORT).show()
            }

        }

    }
}