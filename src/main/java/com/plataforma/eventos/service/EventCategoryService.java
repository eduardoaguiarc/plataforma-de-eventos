package com.plataforma.eventos.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.plataforma.eventos.dtos.EventCategoryDTO;
import com.plataforma.eventos.dtos.PageResponse;
import com.plataforma.eventos.exception.APIException;
import com.plataforma.eventos.exception.ResourceNotFoundException;
import com.plataforma.eventos.model.EventCategory;
import com.plataforma.eventos.repositories.EventCategoryRepository;

@Service
public class EventCategoryService {

    private final EventCategoryRepository eventCategoryRepository;

    public EventCategoryService(EventCategoryRepository eventCategoryRepository) {
        this.eventCategoryRepository = eventCategoryRepository;
    }

    // Fetch all categories
    public PageResponse<EventCategoryDTO> getAllCategories(Integer pageNumber, Integer pageSize, String sortBy,
            String sortOrder) {
        Sort sortByAndOrder = "asc".equalsIgnoreCase(sortOrder) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        PageRequest pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndOrder);
        Page<EventCategory> categoryPage = eventCategoryRepository.findAll(pageDetails);

        List<EventCategory> categories = categoryPage.getContent();

        List<EventCategoryDTO> eventCategoryDTOs = categories.stream()
                .map(category -> new EventCategoryDTO(category.getId(), category.getName()))
                .toList();

        return new PageResponse<>(
                eventCategoryDTOs,
                categoryPage.getNumber(),
                categoryPage.getSize(),
                categoryPage.getTotalElements(),
                categoryPage.getTotalPages(),
                categoryPage.isLast());
    }

    // Create category
    public EventCategoryDTO createCategory(EventCategoryDTO eventCategoryDTO) {
        if (eventCategoryRepository.existsByNameIgnoreCase(eventCategoryDTO.categoryName())) {
            throw new APIException("Category already exists");
        }
        EventCategory newEventCategory = new EventCategory();
        newEventCategory.setName(eventCategoryDTO.categoryName());
        newEventCategory = eventCategoryRepository.save(newEventCategory);
        return new EventCategoryDTO(newEventCategory.getId(), newEventCategory.getName());
    }

    // Update category
    public EventCategoryDTO updateCategory(Long categoryId, EventCategoryDTO eventCategoryDTO) {
        EventCategory existingCategory = eventCategoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + categoryId));

        if (!existingCategory.getName().equalsIgnoreCase(eventCategoryDTO.categoryName())
                && eventCategoryRepository.existsByNameIgnoreCase(eventCategoryDTO.categoryName())) {
            throw new APIException("A category with this name already exists!");
        }

        existingCategory.setName(eventCategoryDTO.categoryName());
        existingCategory = eventCategoryRepository.save(existingCategory);
        return new EventCategoryDTO(existingCategory.getId(), existingCategory.getName());
    }

    // Delete category
    public EventCategoryDTO deleteCategory(Long categoryId) {
        EventCategory category = eventCategoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + categoryId));
        eventCategoryRepository.delete(category);
        return new EventCategoryDTO(category.getId(), category.getName());
    }
}
