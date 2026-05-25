package com.albuquerque.alcoolougasolina

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultadoFragment : Fragment() {

    companion object {
        private const val ARG_GASOLINA = "arg_gasolina"
        private const val ARG_ALCOOL = "arg_alcool"

        fun newInstance(precoGasolina: Double, precoAlcool: Double): ResultadoFragment {
            val fragment = ResultadoFragment()
            val args = Bundle()
            args.putDouble(ARG_GASOLINA, precoGasolina)
            args.putDouble(ARG_ALCOOL, precoAlcool)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_resultado, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val precoGasolina = arguments?.getDouble(ARG_GASOLINA) ?: 0.0
        val precoAlcool = arguments?.getDouble(ARG_ALCOOL) ?: 0.0

        val tvResultado = view.findViewById<TextView>(R.id.tvResultado)
        val btnVoltar = view.findViewById<Button>(R.id.btnVoltar)

        if (precoGasolina > precoAlcool) {
            tvResultado.text = "Use Álcool!"
        } else if (precoGasolina < precoAlcool) {
            tvResultado.text = "Use Gasolina!"
        } else  {
            tvResultado.text = "Mesmo valor!"
        }

        btnVoltar.setOnClickListener {
            (activity as? MainActivity)?.voltarParaInput()
        }
    }
}
