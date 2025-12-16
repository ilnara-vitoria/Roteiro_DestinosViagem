package com.example.destinosviagem

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalheActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhe)

        val img = findViewById<ImageView>(R.id.imgDetalhe)
        val titulo = findViewById<TextView>(R.id.txtTitulo)
        val desc = findViewById<TextView>(R.id.txtDescricao)

        val nome = intent.getStringExtra("nome").orEmpty()
        val descricao = intent.getStringExtra("descricao").orEmpty()
        val imagemResId = intent.getIntExtra("imagemResId", 0)

        titulo.text = nome
        desc.text = descricao
        if (imagemResId != 0) img.setImageResource(imagemResId)
    }
}
