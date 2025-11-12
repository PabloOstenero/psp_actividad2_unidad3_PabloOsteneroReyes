package com.example.demo.web.controller

import com.example.demo.web.dto.PaisDto
import com.example.demo.web.mapper.PaisMapper
import com.example.demo.service.PaisService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.servlet.support.ServletUriComponentsBuilder
import jakarta.validation.Valid

@RestController
@RequestMapping("/api/paises")
class PaisController(private val service: PaisService) {

    @GetMapping
    fun getAll(): List<PaisDto> = service.findAll().map { PaisMapper.toDto(it) }

    @GetMapping("/{id}")
    fun getOne(@PathVariable id: Long): ResponseEntity<PaisDto> =
        ResponseEntity.ok(PaisMapper.toDto(service.findById(id)))

    @PostMapping
    fun create(@Valid @RequestBody dto: PaisDto): ResponseEntity<PaisDto> {
        val saved = service.createFromDto(dto)
        val uri = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(saved.id)
            .toUri()
        return ResponseEntity.created(uri).body(PaisMapper.toDto(saved))
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @Valid @RequestBody dto: PaisDto): ResponseEntity<PaisDto> {
        val updated = service.updateFromDto(id, dto)
        return ResponseEntity.ok(PaisMapper.toDto(updated))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        service.delete(id)
        return ResponseEntity.noContent().build()
    }
}
