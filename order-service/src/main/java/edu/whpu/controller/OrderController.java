package edu.whpu.controller;

import edu.whpu.DateUtils;
import edu.whpu.entity.Product;
import edu.whpu.service.ProductService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

/**
 * @author bin_wen
 * @date 2024/1/7 00:13
 */
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private ProductService productService;

    @GetMapping("/demo")
    public Product demo() {
        System.out.println("调用前时间：" + DateUtils.getDateStr(new Date()));
        Product product = productService.getById(123L);
        System.out.println("调用后时间：" + DateUtils.getDateStr(new Date()));
        return product;
    }

    @GetMapping("/save")
    public Product save() {
        System.out.println("调用前时间：" + DateUtils.getDateStr(new Date()));
        Product product = new Product();
        product.setId(10009L);
        product.setName("MacBook Pro");
        product.setPrice(9899D);
        productService.saveProduct(product);
        System.out.println("调用后时间：" + DateUtils.getDateStr(new Date()));
        return product;
    }
}
