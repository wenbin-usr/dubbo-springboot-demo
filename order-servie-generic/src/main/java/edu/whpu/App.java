package edu.whpu;

import org.apache.dubbo.config.ApplicationConfig;
import org.apache.dubbo.config.ReferenceConfig;
import org.apache.dubbo.config.RegistryConfig;
import org.apache.dubbo.rpc.service.GenericService;

import java.util.HashMap;
import java.util.Map;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
//        ReferenceConfig<GenericService> referenceConfig = new ReferenceConfig<>();
//        // 弱类型接口名
//        referenceConfig.setInterface("edu.whpu.service.ProductService");
//        referenceConfig.setVersion("1.0.0");
//        // 声明为泛化接口
//        referenceConfig.setGeneric(true);

        ApplicationConfig applicationConfig = new ApplicationConfig();
        applicationConfig.setName("order-service");
        RegistryConfig registryConfig = new RegistryConfig();
        registryConfig.setAddress("nacos://47.106.155.227:8848");

        ReferenceConfig<GenericService> referenceConfig = new ReferenceConfig<>();
        // 接口名
        referenceConfig.setInterface("edu.whpu.service.ProductService");
        applicationConfig.setRegistry(registryConfig);
        referenceConfig.setApplication(applicationConfig);
        // 声明为泛化接口
        referenceConfig.setGeneric("true");
        referenceConfig.setAsync(false);
        // 用org.apache.dubbo.rpc.service.GenericService可以替代所有接口引用
        GenericService genericService = referenceConfig.get();
        // 基本类型以及Date，List，Map等不需要转换，直接调用
        // 如果返回POJO将自动转成Map
//        Object result1 = genericService.$invoke("getById", new String[]{"java.lang.Long"}, new Object[]{1202L});
//        Map<String, Object> resultMap = (Map<String, Object>) result1;
//        System.out.println(resultMap.get("name"));

        // 用Map表示POJO参数
        Map<String, Object> product = new HashMap<>();
        product.put("id", 10001L);
        product.put("name", "华为mate20手机");
        product.put("price", 4899.99);
        Object result2 = genericService.$invoke("saveProduct", new String[]{"edu.whpu.entity.Product"}, new Object[]{product});
        System.out.println(result2);
    }
}
