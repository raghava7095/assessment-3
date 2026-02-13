package com.example;

import java.sql.*;

class Program2{
    public void hi(){
        String url = "jdbc:sqlserver://localhost:1433;databaseName=JdbcDemoDb;encrypt=true;trustServerCertificate=true";
        String user = "sa";
        String password = "Imaginnovate@2026";
        String sql = "select c.description , avg(p.price) as avg_price from category c left join product p on c.category_id = p.category_id group by c.category_id,c.description;";
        try {
            Connection cn = DriverManager.getConnection(url,user,password);
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            System.out.println("description | avg_price");
            System.out.println("-----------------------------");
            while(rs.next()){
                String description = rs.getString("description");
                double avg_price = rs.getDouble("avg_price");
                System.out.println(description + " | " + avg_price);
            }
            rs.close();
            ps.close();
            cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}