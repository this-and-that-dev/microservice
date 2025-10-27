package com.example.catalogservice.controller;

import com.example.catalogservice.dto.CatalogDto;
import com.example.catalogservice.entity.CatalogEntity;
import com.example.catalogservice.service.CatalogService;
import com.example.catalogservice.vo.ResponseCatalog;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class CatalogController {

    private final Environment env;
    private final CatalogService catalogService;

    @GetMapping("/health_check")
    public String healthCheck() {
        return String.format("It`s up and running %s", env.getProperty("local.server.port"));
    }

    @GetMapping("catalogs")
    public ResponseEntity<List<ResponseCatalog>> catalogs() {
        Iterable<CatalogEntity> allCatalogs = catalogService.getAllCatalogs();

        List<ResponseCatalog> catalogDtos = new ArrayList<>();
        ModelMapper modelMapper = new ModelMapper();
        allCatalogs.forEach(catalogEntity -> {
            ResponseCatalog responseCatalog = modelMapper.map(catalogEntity, ResponseCatalog.class);
            catalogDtos.add(responseCatalog);
        });
        return ResponseEntity.ok(catalogDtos);
    }
}
