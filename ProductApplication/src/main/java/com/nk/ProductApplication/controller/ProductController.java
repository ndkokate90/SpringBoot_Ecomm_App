package com.nk.ProductApplication.controller;

import com.nk.ProductApplication.dto.ProductDto;
import com.nk.ProductApplication.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Product Rest Api CRUD Operation ",
        description = "CREATE , UPDATE, READ AND DELETE operations for Product Rest Api"
)
@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {

   private  ProductService productService;

   @Operation(
           summary = "Create Product ",
           description = "Rest Api to create product"
   )
   @ApiResponse(
           responseCode = "201",
           description = "Created"
   )
   @PreAuthorize("hasAuthority('ROLE_SELLER')")
   @PostMapping
   public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto)
   {
     return new ResponseEntity<>(productService.createProduct(productDto ), HttpStatus.CREATED);

   }

   @Operation(
           summary = "Fetch All Product ",
           description = "Rest Api to fetch all product"
   )
   @GetMapping
   public List<ProductDto> getAllProducts()
   {
      return productService.getAllProduct();
   }

   @Operation(
           summary = "Fetch Product by productId ",
           description = "Rest Api to fetch product by productId"
   )
   @GetMapping("/{id}")
   public ProductDto getProductById(@PathVariable Long id)
   {
      return productService.getProductById(id);
   }

   @Operation(
           summary = "Update  Product by productId ",
           description = "Rest Api to fetch all product"
   )
   @PreAuthorize("hasAuthority('ROLE_SELLER')")
   @PutMapping("/{id}")
   public ProductDto updateProduct(@PathVariable Long id,@RequestBody ProductDto productDto)
   {
   return productService.updateProduct(id,productDto);
   }

   @Operation(
           summary = "Delete Product by productId ",
           description = "Rest Api to delete product by productId"
   )
   @PreAuthorize("hasAuthority('ROLE_SELLER')")
   @DeleteMapping("/{id}")
   public String deleteProduct(@PathVariable Long id)
   {
      return productService.deleteProductById(id);
   }

}
