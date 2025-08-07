package com.example.examensegundocorte.fragments

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import com.example.examensegundocorte.R
import com.example.examensegundocorte.dataBase.Producto
import com.example.examensegundocorte.dataBase.dbProductos

class EditarProductoFragment : Fragment() {

    private lateinit var codigo: EditText
    private lateinit var nombre: EditText
    private lateinit var marca: EditText
    private lateinit var precio: EditText
    private lateinit var tipo: RadioGroup
    private lateinit var btnBuscar: Button
    private lateinit var btnActualizar: Button
    private lateinit var btnBorrar: Button
    private lateinit var btnCerrar: Button

    private lateinit var db: dbProductos

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_editar_producto, container, false)

        codigo = view.findViewById(R.id.etCodigoEditar)
        nombre = view.findViewById(R.id.etNombreEditar)
        marca = view.findViewById(R.id.etMarcaEditar)
        precio = view.findViewById(R.id.etPrecioEditar)
        tipo = view.findViewById(R.id.rgTipoEditar)
        btnBuscar = view.findViewById(R.id.btnBuscar)
        btnActualizar = view.findViewById(R.id.btnActualizar)
        btnBorrar = view.findViewById(R.id.btnBorrar)
        btnCerrar = view.findViewById(R.id.btnCerrar)

        db = dbProductos(requireContext())

        btnBuscar.setOnClickListener {
            val producto = db.buscarProducto(codigo.text.toString().toIntOrNull() ?: return@setOnClickListener)
            if (producto != null) {
                nombre.setText(producto.nombre)
                marca.setText(producto.marca)
                precio.setText(producto.precio.toString())
                if (producto.tipo == "perecedero") tipo.check(R.id.rbPerecederoEditar)
                else tipo.check(R.id.rbNoPerecederoEditar)
            } else {
                Toast.makeText(requireContext(), "No encontrado", Toast.LENGTH_SHORT).show()
            }
        }

        btnActualizar.setOnClickListener {
            val producto = Producto(
                codigo.text.toString().toInt(),
                nombre.text.toString(),
                marca.text.toString(),
                precio.text.toString().toFloat(),
                if (tipo.checkedRadioButtonId == R.id.rbPerecederoEditar) "perecedero" else "no perecedero"
            )
            db.actualizarProducto(producto)
            Toast.makeText(requireContext(), "Actualizado", Toast.LENGTH_SHORT).show()
        }

        btnBorrar.setOnClickListener {
            val eliminado = db.borrarProducto(codigo.text.toString().toInt())
            Toast.makeText(requireContext(), if (eliminado) "Borrado" else "No encontrado", Toast.LENGTH_SHORT).show()
        }

        btnCerrar.setOnClickListener {
            requireActivity().supportFragmentManager.popBackStack()
        }

        return view
    }
}
