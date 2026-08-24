package com.example.product.Controller;

import com.example.product.Get.Product;
import jakarta.validation.Valid;
import org.apache.catalina.LifecycleState;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/inv/invetory")
public class ProductController {

    private final List<Product> productList = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();
    // created
    @PostMapping
    public ResponseEntity<Product>addProduct(@Valid @RequestBody Product product){
        product.setProductId(idCounter.incrementAndGet());
        productList.add(product);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }
    //ReadAll
    @GetMapping
    public ResponseEntity<List<Product>> Getallproduct(){
        return ResponseEntity.ok(productList);
    }


    //Readone
    @GetMapping("{/id}")
    public ResponseEntity<Product>getprodctbyid(@PathVariable Long id){
        Optional<Product> product = productList.stream().filter
                (p ->p.getProductId().equals(id)).findFirst();

        return product.map(ResponseEntity :: ok)
                .orElseGet(()-> ResponseEntity.notFound().build());
    }


    //update
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id
            ,@Valid @RequestBody Product updatedProduct){
        for (Product p : productList){
            if(p.getProductId().equals(id)){
                p.setProductName(updatedProduct.getProductName());
                p.setCategory(updatedProduct.getCategory());
                p.setStock(updatedProduct.getStock());
                p.setPrice(updatedProduct.getPrice());

               return ResponseEntity.ok(p);
            }

        }
        return ResponseEntity.notFound().build();
    }
    //Delete
    @DeleteMapping("{/id}")
    public ResponseEntity<Void> deleteproduct(@PathVariable Long id){
        boolean remove = productList.removeIf(p -> p.getProductId().equals(id));

        return remove ?
                ResponseEntity.noContent().build():ResponseEntity.notFound().build();
    }


}
