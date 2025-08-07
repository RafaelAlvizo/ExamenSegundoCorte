package com.example.examensegundocorte.dataBase

data class Producto(
    var codigo: Int = 0,
    var nombre: String = "",
    var marca: String = "",
    var precio: Float = 0f,
    var tipo: String = "" // "perecedero" o "no perecedero"
)
