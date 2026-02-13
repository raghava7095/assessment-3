// insert into Product values (105,'Apple',65000,3);

package com.example;
import java.util.Scanner;
import java.sql.*;

class Program3{
    public void hi(){
        String url = "jdbc:sqlserver://localhost:1433;databaseName=JdbcDemoDb;encrypt=true;trustServerCertificate=true";
        String user = "sa";
        String password = "Imaginnovate@2026";
        try {
            Connection cn = DriverManager.getConnection(url,user,password);
            String sql = "insert into product values (?,?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter product id: ");
            int prod_id = sc.nextInt();
            System.out.println("Enter product name: ");
            String prod_name = sc.next();
            System.out.println("Enter product price: ");
            double price = sc.nextDouble();
            System.out.println("Enter category id: ");
            int category_id = sc.nextInt();
            ps.setInt(1, prod_id);
            ps.setString(2, prod_name);
            ps.setDouble(3, price);
            ps.setInt(4, category_id);
            int rowsInserted = ps.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("A new product was inserted successfully!");
            }
            ps.close();
            cn.close();
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}