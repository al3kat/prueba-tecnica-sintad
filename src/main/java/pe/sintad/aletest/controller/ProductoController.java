package pe.sintad.aletest.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import pe.sintad.aletest.dto.request.ProductoRequestDto;
import pe.sintad.aletest.dto.response.ProductoResponseDto;
import pe.sintad.aletest.service.impl.ProductoServiceImpl;

import java.util.List;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoServiceImpl service;

    @GetMapping ("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ProductoResponseDto> get(@PathVariable Integer id) {
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<ProductoResponseDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/filtro")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<ProductoResponseDto>> getAllFiltro(
            @RequestParam(value = "nombre", required = false) String nombreProducto,
            @RequestParam(value = "categoriaId", required = false) Integer categoriaId,
            @RequestParam(value = "proveedorId", required = false) Integer proveedorId,
            @RequestParam(value = "minPrecio", required = false) Double minPrecio,
            @RequestParam(value = "maxPrecio", required = false) Double maxPrecio
            ) {
        var listaFiltrada = service.getAllFiltro(nombreProducto, categoriaId, proveedorId, minPrecio, maxPrecio);
        return ResponseEntity.ok(listaFiltrada);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> insert(@Valid @RequestBody ProductoRequestDto request) {
        service.insert(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping ("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> update(@PathVariable Integer id,
                                    @Valid @RequestBody ProductoRequestDto request) {
        service.update(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping ("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
