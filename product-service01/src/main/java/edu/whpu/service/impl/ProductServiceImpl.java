package edu.whpu.service.impl;

import edu.whpu.entity.Product;
import edu.whpu.service.ProductService;

import java.util.List;

/**
 * @author bin_wen
 * @date 2024/9/13 02:16
 */
public class ProductServiceImpl implements ProductService {

    @Override
    public Product getById(Long id) {
        return new Product(id, "苹果14手机", 6899.00D);
    }

    @Override
    public Boolean saveProduct(Product product) {
        return null;
    }

    @Override
    public List<Product> getList() {
        return null;
    }
}
