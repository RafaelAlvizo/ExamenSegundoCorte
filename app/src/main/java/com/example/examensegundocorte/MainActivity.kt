package com.example.examensegundocorte

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.examensegundocorte.fragments.AgregarProductoFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Cargar el fragmento de agregar producto por defecto
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AgregarProductoFragment())
                .commit()
        }
    }
}
