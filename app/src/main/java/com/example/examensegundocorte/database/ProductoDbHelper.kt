package com.example.examensegundocorte.dataBase

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ProductoDbHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "sistema.db"
        private const val DATABASE_VERSION = 1

        private const val TEXT = "TEXT"
        private const val INT = "INTEGER"
        private const val REAL = "REAL"

        private const val SQL_CREATE_PRODUCTOS = """
            CREATE TABLE ${DefineDB.Producto.TABLA} (
                ${DefineDB.Producto.CODIGO} $INT PRIMARY KEY,
                ${DefineDB.Producto.NOMBRE} $TEXT,
                ${DefineDB.Producto.MARCA} $TEXT,
                ${DefineDB.Producto.PRECIO} $REAL,
                ${DefineDB.Producto.TIPO} $TEXT
            )
        """

        private const val SQL_DELETE_PRODUCTOS =
            "DROP TABLE IF EXISTS ${DefineDB.Producto.TABLA}"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(SQL_CREATE_PRODUCTOS)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL(SQL_DELETE_PRODUCTOS)
        onCreate(db)
    }
}
