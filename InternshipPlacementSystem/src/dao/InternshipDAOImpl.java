package dao;

import model.Internship;
import util.DBConnection;
import java.sql.*;
import java.util.*;

public class InternshipDAOImpl implements InternshipDAO {

    public void addInternship(Internship i) {
        String sql = "INSERT INTO internship(student_id, company, duration, stipend, status) VALUES (?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, i.getStudentId());
            ps.setString(2, i.getCompany());
            ps.setString(3, i.getDuration());
            ps.setString(4, i.getStipend());
            ps.setString(5, i.getStatus());
            ps.executeUpdate();

            System.out.println("Internship added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Internship> getAllInternships() {
        List<Internship> list = new ArrayList<>();
        String sql = "SELECT * FROM internship";

        try (Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Internship i = new Internship();
                i.setId(rs.getInt("id"));
                i.setStudentId(rs.getInt("student_id"));
                i.setCompany(rs.getString("company"));
                i.setDuration(rs.getString("duration"));
                i.setStipend(rs.getString("stipend"));
                i.setStatus(rs.getString("status"));
                list.add(i);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
