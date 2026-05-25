package com.albuquerque.alcoolougasolina

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class InputFragment : Fragment() {

    private lateinit var editGasolina: EditText
    private lateinit var editAlcool: EditText
    private lateinit var btnComparar: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_input, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        editGasolina = view.findViewById(R.id.editGasolina)
        editAlcool = view.findViewById(R.id.editAlcool)
        btnComparar = view.findViewById(R.id.btnComparar)

        btnComparar.setOnClickListener {
            val textoGasolina = editGasolina.text.toString().trim().replace(",", ".")
            val textoAlcool = editAlcool.text.toString().trim().replace(",", ".")

            if (textoGasolina.isEmpty() || textoAlcool.isEmpty()) {
                Toast.makeText(requireContext(), getString(R.string.erro_campos), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val precoGasolina = textoGasolina.toDouble()
            val precoAlcool = textoAlcool.toDouble()

            if (precoGasolina == null || precoAlcool == null || precoGasolina <= 0 || precoAlcool <= 0) {
                Toast.makeText(requireContext(), "Digite valores válidos.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Navega para a tela de resultado
            (activity as? MainActivity)?.navegarParaResultado(precoGasolina, precoAlcool)
        }
    }
}
