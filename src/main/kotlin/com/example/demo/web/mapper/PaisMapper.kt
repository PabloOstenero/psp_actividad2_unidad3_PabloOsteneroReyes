package com.example.demo.web.mapper

import com.example.demo.domain.Pais
import com.example.demo.web.dto.PaisDto

object PaisMapper {
    private const val MILLON = 1_000_000.0

    fun toDto(entity: Pais): PaisDto = PaisDto(
        id = entity.id,
        nombre = entity.nombre,
        codigo_iso = entity.codigoIso,
        capital = entity.capital,
        poblacion = entity.poblacion.toDouble() / MILLON,
        superficie_km2 = entity.superficieKm2,
        moneda = entity.moneda,
        idioma_principal = entity.idiomaPrincipal,
        continente = entity.continente
    )

    fun toEntity(dto: PaisDto): Pais = Pais(
        id = dto.id,
        nombre = dto.nombre,
        codigoIso = dto.codigo_iso,
        capital = dto.capital,
        poblacion = (dto.poblacion * MILLON).toLong(),
        superficieKm2 = dto.superficie_km2,
        moneda = dto.moneda,
        idiomaPrincipal = dto.idioma_principal,
        continente = dto.continente
    )

    fun updateEntity(entity: Pais, dto: PaisDto): Pais {
        entity.nombre = dto.nombre
        entity.codigoIso = dto.codigo_iso
        entity.capital = dto.capital
        entity.poblacion = (dto.poblacion * MILLON).toLong()
        entity.superficieKm2 = dto.superficie_km2
        entity.moneda = dto.moneda
        entity.idiomaPrincipal = dto.idioma_principal
        entity.continente = dto.continente
        return entity
    }
}
