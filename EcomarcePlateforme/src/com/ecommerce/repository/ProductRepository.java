
package com.ecommerce.repository;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.model.Product;

public class ProductRepository {

    // Store Product Objects
    private List<Product> products = new ArrayList<>();

    // 1. Add Product
    public void addProduct(Product product) {

        products.add(product);
    }

    // 2. Get All Products
    public List<Product> getAllProducts() {

        return products;
    }

    // 3. Find Product By ID
    public Product findProductById(int productId) {

        for (Product product : products) {

            if (product.getProductId() == productId) {

                return product;
            }
        }

        return null;
    }

    // 4. Check Product ID Exists
    public boolean existsById(int productId) {

        for (Product product : products) {

            if (product.getProductId() == productId) {

                return true;
            }
        }

        return false;
    }

    // 5. Delete Product
    public boolean deleteProduct(int productId) {

        Product product = findProductById(productId);

        if (product != null) {

            products.remove(product);

            return true;
        }

        return false;
    }
}
