package com.example.demo.service

import com.example.demo.domain.Pais
import com.example.demo.web.dto.PaisDto
import com.example.demo.web.mapper.PaisMapper
import com.example.demo.repository.PaisRepository
import org.springframework.stereotype.Service
import jakarta.persistence.EntityNotFoundException

@Service
class PaisService(private val repo: PaisRepository) {

    fun findAll(): List<Pais> = repo.findAll()

    fun findById(id: Long): Pais =
        repo.findById(id).orElseThrow { EntityNotFoundException("Pais no encontrado: $id") }

    fun createFromDto(dto: PaisDto): Pais {
        val entity = PaisMapper.toEntity(dto).apply { id = null }
        return repo.save(entity)
    }

    fun updateFromDto(id: Long, dto: PaisDto): Pais {
        val existing = findById(id)
        PaisMapper.updateEntity(existing, dto)
        return repo.save(existing)
    }

    fun delete(id: Long) {
        if (!repo.existsById(id)) throw EntityNotFoundException("Pais no encontrado: $id")
        repo.deleteById(id)
    }
}
