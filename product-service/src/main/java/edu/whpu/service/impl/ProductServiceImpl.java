package edu.whpu.service.impl;

import edu.whpu.entity.Product;
import edu.whpu.service.ProductService;
import org.apache.dubbo.config.annotation.DubboService;

import java.util.List;

/**
 * @author bin_wen
 * @date 2023/4/9 12:38
 */
public class ProductServiceImpl implements ProductService {

    @Override
    public Product getById(Long id) {
        try {
//            Thread.sleep(18000);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Product(id, "苹果14手机", 6899.00D);
    }

    @Override
    public Boolean saveProduct(Product product) {
        System.out.println("新增Product...." + product);
        return true;
    }

    @Override
    public List<Product> getList() {
        return null;
    }
}
