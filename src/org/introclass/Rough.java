package org.introclass;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Rough {

    public static void main(String[] args) {

        try {
            // step 1 class loader
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // step 2 connection
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe","hr","8597"
            );

            // query values in String
            String query = "select * from course";

            // statement prepare
            PreparedStatement ps = con.prepareStatement(query);

            // executeQuery()
            ResultSet rs = ps.executeQuery();

            // one by data fetch
            while (rs.next()) {
                int intData = rs.getInt("cid");
                System.out.println(intData);

                String data2 = rs.getString("cname");
                System.out.println(data2);
            }

            // close the Connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
