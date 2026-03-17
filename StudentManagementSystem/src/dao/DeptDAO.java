package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import util.DBConnection;

public class DeptDAO {

    public void viewCourses() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM course";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("course_id") + " "
                                + rs.getString("course_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
