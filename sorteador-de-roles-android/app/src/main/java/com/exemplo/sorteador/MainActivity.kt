package com.exemplo.sorteador

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : Activity() {
    private var anterior: Role? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val resultado = findViewById<TextView>(R.id.resultado)

        // Mantém o resultado na tela ao girar o celular
        savedInstanceState?.getString("nome")?.let { nome ->
            anterior = roles.find { it.nome == nome }
            resultado.text = nome
        }

        val botoes = mapOf(
            R.id.botao_qualquer to null,
            R.id.botao_casa to "casa",
            R.id.botao_rua to "rua",
            R.id.botao_social to "social",
        )
        botoes.forEach { (id, categoria) ->
            findViewById<Button>(id).setOnClickListener {
                val role = sortear(categoria, anterior)
                anterior = role
                resultado.text = role.nome
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("nome", anterior?.nome)
    }
}
