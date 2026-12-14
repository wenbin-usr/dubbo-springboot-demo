package edu.whpu;

import edu.whpu.service.OrderService;
import edu.whpu.service.ProductService;
import edu.whpu.service.impl.OrderServiceImpl;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.dubbo.config.spring.ReferenceBean;
import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

/**
 * @author bin_wen
 * @date 2024/1/7 00:13
 */
@SpringBootApplication
@EnableDubbo
public class OrderServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class);
    }

    @Bean
    @DubboReference
    public ReferenceBean<ProductService> productService() {
        return new ReferenceBean<>();
    }

//    @DubboService
//    @Bean
//    public OrderService orderService() {
//        return new OrderServiceImpl();
//    }
}
