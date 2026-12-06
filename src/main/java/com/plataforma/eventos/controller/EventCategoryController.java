package com.plataforma.eventos.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.plataforma.eventos.config.AppConstants;
import com.plataforma.eventos.dtos.EventCategoryDTO;
import com.plataforma.eventos.dtos.PageResponse;
import com.plataforma.eventos.service.EventCategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class EventCategoryController {

    private final EventCategoryService eventCategoryService;

    EventCategoryController(EventCategoryService eventCategoryService) {
        this.eventCategoryService = eventCategoryService;
    }

    @GetMapping("/public/categories")
    public ResponseEntity<PageResponse<EventCategoryDTO>> getAllCategories(
            @RequestParam(name = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
            @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_CATEGORIES_BY, required = false) String sortBy,
            @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_DIR, required = false) String sortOrder) {

        PageResponse<EventCategoryDTO> response = eventCategoryService
                .getAllCategories(pageNumber, pageSize, sortBy, sortOrder);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/admin/categories")
    public ResponseEntity<EventCategoryDTO> createCategory(
            @Valid @RequestBody EventCategoryDTO eventCategoryDTO) {
        EventCategoryDTO savedCategory = eventCategoryService.createCategory(eventCategoryDTO);
        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
    }

    @PutMapping("/admin/categories/{categoryId}")
    public ResponseEntity<EventCategoryDTO> updateCategory(
            @Valid @RequestBody EventCategoryDTO eventCategoryDTO, @PathVariable Long categoryId) {

        EventCategoryDTO updatedCategory = eventCategoryService.updateCategory(categoryId, eventCategoryDTO);
        return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
    }

    @DeleteMapping("/admin/categories/{categoryId}")
    public ResponseEntity<EventCategoryDTO> deleteCategory(@PathVariable Long categoryId) {
        EventCategoryDTO deletedCategory = eventCategoryService.deleteCategory(categoryId);
        return new ResponseEntity<>(deletedCategory, HttpStatus.OK);
    }
}
