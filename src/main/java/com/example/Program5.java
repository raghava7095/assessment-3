package com.example;
import java.sql.*;
import java.util.Scanner;

public class Program5 {
    public void hi() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Sale ID: ");
        int saleId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Sale Date (yyyy-mm-dd): ");
        String saleDate = sc.nextLine();
        System.out.print("Enter Product 1 ID: ");
        int prod1 = sc.nextInt();
        System.out.print("Enter Quantity 1: ");
        int qty1 = sc.nextInt();
        System.out.print("Enter Product 2 ID: ");
        int prod2 = sc.nextInt();
        System.out.print("Enter Quantity 2: ");
        int qty2 = sc.nextInt();
        String url = "jdbc:sqlserver://localhost:1433;databaseName=JdbcDemoDb;encrypt=true;trustServerCertificate=true;";
        String user = "sa";
        String password = "Imaginnovate@2026";
        Connection cn = null;
        try {
            cn = DriverManager.getConnection(url, user, password);
            cn.setAutoCommit(false); 
            String saleSQL = "INSERT INTO Sales (sale_id, sale_date) VALUES (?, ?)";
            PreparedStatement psSale = cn.prepareStatement(saleSQL);
            psSale.setInt(1, saleId);
            psSale.setDate(2, Date.valueOf(saleDate));
            psSale.executeUpdate();
            String detailSQL = "INSERT INTO Sales_Details (sale_id, prod_id, quantity) VALUES (?, ?, ?)";
            PreparedStatement psDetail = cn.prepareStatement(detailSQL);
            psDetail.setInt(1, saleId);
            psDetail.setInt(2, prod1);
            psDetail.setInt(3, qty1);
            psDetail.executeUpdate();
            psDetail.setInt(1, saleId);
            psDetail.setInt(2, prod2);
            psDetail.setInt(3, qty2);
            psDetail.executeUpdate();
            cn.commit();
            System.out.println("Transaction committed !!!");
            psSale.close();
            psDetail.close();
        } catch (Exception e) {
            try {
                cn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
        sc.close();
    }
}