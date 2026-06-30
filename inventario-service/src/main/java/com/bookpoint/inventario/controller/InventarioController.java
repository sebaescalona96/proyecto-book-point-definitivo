package com.bookpoint.inventario.controller;
import java.util.List;
import java.util.stream.Collectors;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.bookpoint.inventario.dto.InventarioDTO;
import com.bookpoint.inventario.model.Inventario;
import com.bookpoint.inventario.service.InventarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/inventario")
@Tag(name = "Inventario", description = "CRUD de Inventario - BookPoint Chile")
public class InventarioController {
    @Autowired private InventarioService inventarioService;

    @PostMapping
    @Operation(summary = "Crear inventario")
    public InventarioDTO crear(@Valid @RequestBody InventarioDTO dto) {
        return InventarioDTO.fromEntity(inventarioService.guardarInventario(dto.toEntity()));
    }
    @GetMapping
    @Operation(summary = "Listar todos")
    public List<InventarioDTO> listarTodos() {
        return inventarioService.listarInventarios().stream().map(InventarioDTO::fromEntity).collect(Collectors.toList());
    }
    @GetMapping("/{id}")
    @Operation(summary = "Obtener por ID")
    public ResponseEntity<InventarioDTO> obtenerPorId(@PathVariable Long id) {
        return inventarioService.obtenerInventarioPorId(id).map(InventarioDTO::fromEntity).map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar")
    public ResponseEntity<InventarioDTO> actualizar(@PathVariable Long id, @Valid @RequestBody InventarioDTO dto) {
        try { return ResponseEntity.ok(InventarioDTO.fromEntity(inventarioService.actualizarInventario(id, dto.toEntity()))); }
        catch (RuntimeException ex) { return ResponseEntity.notFound().build(); }
    }
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        inventarioService.eliminarInventario(id);
        return ResponseEntity.noContent().build();
    }
}
