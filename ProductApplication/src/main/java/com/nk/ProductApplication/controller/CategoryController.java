package com.nk.ProductApplication.controller;


import com.nk.ProductApplication.dto.CategoryDto;
import com.nk.ProductApplication.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Category Rest Api CRUD Operation ",
        description = "CREATE , UPDATE, READ AND DELETE operations for Category Rest Api"
)
@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
public class CategoryController {

    private CategoryService categoryService;

    @Operation(
           summary = "Fetch All Category ",
            description = "Rest Api to fetch all Category"
    )
    @GetMapping
    public List<CategoryDto> getAllCategories()
    {
      return  categoryService.getAllCategories();
    }

    @Operation(
            summary = "Create Category ",
            description = "Rest Api to create Category"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Created"
    )
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<CategoryDto> cerateCategory(@RequestBody CategoryDto categoryDto)
    {
      return new ResponseEntity<>(categoryService.cerateCategory(categoryDto), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Fetch Category by CategoryId ",
            description = "Rest Api to fetch product by productId"
    )
    @GetMapping("/{id}")
    public CategoryDto getCategoryById(@PathVariable Long id)
    {
      return categoryService.getCategoryById(id);
    }

    @Operation(
            summary = "Delete Category by categoryId ",
            description = "Rest Api to delete Category by categoryId"
    )
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id)
    {
        return categoryService.deleteCategory(id);
    }
}
