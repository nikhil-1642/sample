package com.deploy.sample;

    import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

    @RestController
    public class ProductController {

        @GetMapping("/products")
        public List<Products> getProducts() {
            return List.of(
                    new Products(1, "Laptop"),
                    new Products(2, "Mobile")
            );
        }
    }

