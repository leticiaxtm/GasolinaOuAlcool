package com.albuquerque.alcoolougasolina

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Carrega o InputFragment na primeira vez
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, InputFragment())
                .commit()
        }
    }

    /**
     * Navega para o ResultFragment passando os preços calculados.
     */
    fun navegarParaResultado(precoGasolina: Double, precoAlcool: Double) {
        val fragment = ResultadoFragment.newInstance(precoGasolina, precoAlcool)
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)   // permite voltar com o botão "Calcular de Novo"
            .commit()
    }

    /**
     * Volta para o InputFragment (chamado pelo botão do ResultadoFragment).
     */
    fun voltarParaInput() {
        supportFragmentManager.popBackStack()
    }
}