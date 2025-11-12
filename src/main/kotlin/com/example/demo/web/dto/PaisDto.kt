package com.example.demo.web.dto

data class PaisDto(
    var id: Long? = null,
    var nombre: String = "",
    var codigo_iso: String = "",
    var capital: String = "",
    var poblacion: Double = 0.0, // en millones (ej. 48.0)
    var superficie_km2: Double = 0.0,
    var moneda: String = "",
    var idioma_principal: String = "",
    var continente: String = ""
)
