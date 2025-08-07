package com.example.examensegundocorte.fragments

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import com.example.examensegundocorte.R
import com.example.examensegundocorte.dataBase.Producto
import com.example.examensegundocorte.dataBase.dbProductos

class AgregarProductoFragment : Fragment() {

    private lateinit var codigo: EditText
    private lateinit var nombre: EditText
    private lateinit var marca: EditText
    private lateinit var precio: EditText
    private lateinit var tipo: RadioGroup
    private lateinit var btnGuardar: Button
    private lateinit var btnLimpiar: Button
    private lateinit var btnIrEditar: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_agregar_producto, container, false)

        codigo = view.findViewById(R.id.etCodigo)
        nombre = view.findViewById(R.id.etNombre)
        marca = view.findViewById(R.id.etMarca)
        precio = view.findViewById(R.id.etPrecio)
        tipo = view.findViewById(R.id.rgTipo)
        btnGuardar = view.findViewById(R.id.btnGuardar)
        btnLimpiar = view.findViewById(R.id.btnLimpiar)
        btnIrEditar = view.findViewById(R.id.btnIrEditar)

        val db = dbProductos(requireContext())

        btnGuardar.setOnClickListener {
            if (codigo.text.isEmpty() || nombre.text.isEmpty()) {
                Toast.makeText(requireContext(), "Código y nombre son obligatorios", Toast.LENGTH_SHORT).show()
            } else {
                val tipoSeleccionado = if (tipo.checkedRadioButtonId == R.id.rbPerecedero) "perecedero" else "no perecedero"
                val producto = Producto(
                    codigo.text.toString().toInt(),
                    nombre.text.toString(),
                    marca.text.toString(),
                    precio.text.toString().toFloatOrNull() ?: 0f,
                    tipoSeleccionado
                )
                db.insertarOActualizar(producto)
                Toast.makeText(requireContext(), "Guardado correctamente", Toast.LENGTH_SHORT).show()
            }
        }

        btnLimpiar.setOnClickListener {
            codigo.setText("")
            nombre.setText("")
            marca.setText("")
            precio.setText("")
            tipo.clearCheck()
        }

        btnIrEditar.setOnClickListener {
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, EditarProductoFragment())
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}
