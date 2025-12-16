package com.example.destinosviagem

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listViewDestinos)

        val destinos = listOf(
            Destino("Paris", "Paris é a capital da França, famosa pela Torre Eiffel e museus.", R.drawable.paris),
            Destino("Tóquio", "Tóquio mistura tradição e tecnologia, com bairros vibrantes.", R.drawable.tokyo),
            Destino("Rio de Janeiro", "Rio tem praias icônicas, Cristo Redentor e paisagens incríveis.", R.drawable.rj),
            Destino("Nova York", "NYC é conhecida por Times Square, Central Park e cultura.", R.drawable.ny),
            Destino("Roma", "Roma tem o Coliseu, história antiga e gastronomia marcante.", R.drawable.roma),
            Destino("Londres", "Londres tem pontos históricos, museus e diversidade cultural.", R.drawable.london)
        )

        val adapter = DestinoAdapter(this, destinos)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val d = destinos[position]
            val intent = Intent(this, DetalheActivity::class.java).apply {
                putExtra("nome", d.nome)
                putExtra("descricao", d.descricao)
                putExtra("imagemResId", d.imagemResId)
            }
            startActivity(intent)
        }
    }
}
