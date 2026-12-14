package edu.whpu;

import java.sql.*;

/**
 * @author bin_wen
 * @date 2024/6/16 22:17
 */
public class JDBCTest {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        String username = "root";
        String password = "wenbin123456";
        String url = "jdbc:mysql://localhost:3306/db_test01?useSSL=true&useUnicode=true&characterEncoding=utf8&serverTimezone=GMT%2B8";
        String sql = "insert into book(book_name, book_author, book_price, book_publisher) values('C语言程序设计', '程皓', 23.56, '北京大学出版社')";
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.getConnection(url, username, password);
        Statement statement = connection.createStatement();
        statement.executeUpdate(sql, Statement.RETURN_GENERATED_KEYS);
        ResultSet generatedKeys = statement.getGeneratedKeys();
        if (generatedKeys.next()) {
            int id = generatedKeys.getInt(1);
            System.out.println("新增数据行的主键值：" + id);
        }
    }
}
