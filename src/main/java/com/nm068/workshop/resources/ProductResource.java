package com.nm068.workshop.resources;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.nm068.workshop.dto.ProductDTO;
import com.nm068.workshop.entities.Product;
import com.nm068.workshop.services.ProductService;

@RestController
@RequestMapping(value = "/products")
public class ProductResource {

    @Autowired
    private ProductService service;

    @GetMapping
    public ResponseEntity<List<ProductDTO>> findAll() {
        List<Product> list = service.findAll();
        List<ProductDTO> dto = list.stream().map(p -> {
            ProductDTO d = new ProductDTO(p.getId(), p.getName(), p.getDescription(), p.getPrice(), p.getImgUrl());
            p.getCategories().forEach(d::addCategory);
            return d;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ProductDTO> findById(@PathVariable Long id) {
        Product p = service.findById(id);
        ProductDTO dto = new ProductDTO(p.getId(), p.getName(), p.getDescription(), p.getPrice(), p.getImgUrl());
        p.getCategories().forEach(dto::addCategory);
        return ResponseEntity.ok(dto);
    }
}
