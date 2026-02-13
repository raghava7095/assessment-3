package com.example;

import java.util.Scanner;
import java.sql.*;

class Program1 {

    public void hi() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the prod id : ");
        int prod_id = sc.nextInt();
        System.out.println("Enter the new prod name : ");
        String prod_name = sc.next();
        String url = "jdbc:sqlserver://localhost:1433;"
                + "databaseName=JdbcDemoDb;"
                + "encrypt=true;"
                + "trustServerCertificate=true";
        String user = "sa";
        String password = "Imaginnovate@2026";
        try {
            Connection cn = DriverManager.getConnection(url, user, password);
            String sql = "update product set prod_name = ? where prod_id = ? ";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, prod_name);
            ps.setInt(2, prod_id);
            int rowsUpdated = ps.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("An existing product was updated successfully!");
            }
            ps.close();
            cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println();
        sc.close();
    }
}
