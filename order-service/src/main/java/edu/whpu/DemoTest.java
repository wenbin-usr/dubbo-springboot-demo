package edu.whpu;

import org.springframework.aop.framework.ProxyFactory;

import java.sql.*;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * @author bin_wen
 * @date 2024/5/19 04:33
 */
public class DemoTest {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Map<String, String> map = new HashMap<>();
        map.put("a", "1");
        map.put("b", "2");
        map.put("c", "3");
        Iterator<String> iterator = map.keySet().iterator();
        while (iterator.hasNext()) {
            String key = iterator.next();
            if ("a".equals(key)) {
                map.remove(key);
            }
        }
    }
}
