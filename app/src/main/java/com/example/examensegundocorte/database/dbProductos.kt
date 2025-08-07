package com.example.examensegundocorte.dataBase

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase

class dbProductos(context: Context) {

    private val dbHelper = ProductoDbHelper(context)

    fun insertarOActualizar(producto: Producto): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DefineDB.Producto.CODIGO, producto.codigo)
            put(DefineDB.Producto.NOMBRE, producto.nombre)
            put(DefineDB.Producto.MARCA, producto.marca)
            put(DefineDB.Producto.PRECIO, producto.precio)
            put(DefineDB.Producto.TIPO, producto.tipo)
        }

        val filas = db.update(
            DefineDB.Producto.TABLA, values,
            "${DefineDB.Producto.CODIGO}=?",
            arrayOf(producto.codigo.toString())
        )

        if (filas == 0) {
            db.insert(DefineDB.Producto.TABLA, null, values)
        }

        db.close()
        return true
    }

    fun buscarProducto(codigo: Int): Producto? {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            DefineDB.Producto.TABLA, null,
            "${DefineDB.Producto.CODIGO}=?",
            arrayOf(codigo.toString()), null, null, null
        )

        return if (cursor.moveToFirst()) {
            val nombre = cursor.getString(1)
            val marca = cursor.getString(2)
            val precio = cursor.getFloat(3)
            val tipo = cursor.getString(4)
            cursor.close()
            Producto(codigo, nombre, marca, precio, tipo)
        } else {
            cursor.close()
            null
        }
    }

    fun borrarProducto(codigo: Int): Boolean {
        val db = dbHelper.writableDatabase
        val filas = db.delete(
            DefineDB.Producto.TABLA,
            "${DefineDB.Producto.CODIGO}=?",
            arrayOf(codigo.toString())
        )
        db.close()
        return filas > 0
    }

    fun actualizarProducto(producto: Producto): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DefineDB.Producto.NOMBRE, producto.nombre)
            put(DefineDB.Producto.MARCA, producto.marca)
            put(DefineDB.Producto.PRECIO, producto.precio)
            put(DefineDB.Producto.TIPO, producto.tipo)
        }

        val filas = db.update(
            DefineDB.Producto.TABLA, values,
            "${DefineDB.Producto.CODIGO}=?",
            arrayOf(producto.codigo.toString())
        )
        db.close()
        return filas > 0
    }
}
