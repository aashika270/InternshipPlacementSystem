package dao;

import model.Placement;
import util.DBConnection;
import java.sql.*;
import java.util.*;

public class PlacementDAOImpl implements PlacementDAO {

    public void addPlacement(Placement p) {
        String sql = "INSERT INTO placement(student_id, company, package_amount, placement_date) VALUES (?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getStudentId());
            ps.setString(2, p.getCompany());
            ps.setDouble(3, p.getPackageAmount());
            ps.setDate(4, p.getPlacementDate());
            ps.executeUpdate();

            System.out.println("Placement added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Placement> getAllPlacements() {
        List<Placement> list = new ArrayList<>();
        String sql = "SELECT * FROM placement";

        try (Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Placement p = new Placement();
                p.setId(rs.getInt("id"));
                p.setStudentId(rs.getInt("student_id"));
                p.setCompany(rs.getString("company"));
                p.setPackageAmount(rs.getDouble("package_amount"));
                p.setPlacementDate(rs.getDate("placement_date"));
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
