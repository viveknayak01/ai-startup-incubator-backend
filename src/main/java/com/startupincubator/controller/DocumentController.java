package com.startupincubator.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.startupincubator.entity.Document;
import com.startupincubator.service.DocumentService;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin("*")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping
    public Document save(@RequestBody Document document) {
        return documentService.save(document);
    }

    @GetMapping
    public List<Document> getAll() {
        return documentService.getAll();
    }

    @GetMapping("/{id}")
    public Document getById(@PathVariable String id) {
        return documentService.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        documentService.delete(id);
        return "Document deleted successfully";
    }
}