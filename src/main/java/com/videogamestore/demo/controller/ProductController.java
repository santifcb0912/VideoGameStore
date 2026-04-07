package com.videogamestore.demo.controller;

import com.videogamestore.demo.dto.ProductDTO;
import com.videogamestore.demo.service.IProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final IProductService productService;

    public ProductController(IProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductDTO> create(@Valid @RequestBody ProductDTO prodDTO) {
        ProductDTO saved = productService.saveProd(prodDTO);
        return ResponseEntity.created(URI.create("/api/products"
                + saved.getId_prod())).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> prodList() {
        List<ProductDTO> productDTOList= productService.getProdList();
        return ResponseEntity.ok(productDTOList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> update(@PathVariable Long id,
                                             @Valid @RequestBody ProductDTO prodDTO) {
        ProductDTO updated = productService.updateProd(id, prodDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.deleteProd(id);
        return ResponseEntity.noContent().build();
    }


}
