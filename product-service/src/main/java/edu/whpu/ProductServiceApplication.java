package edu.whpu;

import edu.whpu.service.ProductService;
import edu.whpu.service.impl.ProductServiceImpl;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

/**a
 * @author bin_wen
 * @date 2024/1/6 23:51
 */
@SpringBootApplication
@EnableDubbo
public class ProductServiceApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(ProductServiceApplication.class);
    }

    @Bean
    @DubboService
    public ProductService productService() {
        return new ProductServiceImpl();
    }
}
