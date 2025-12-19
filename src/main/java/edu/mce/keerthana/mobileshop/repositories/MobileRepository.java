package edu.mce.keerthana.mobileshop.repositories;
import edu.mce.keerthana.mobileshop.interfaces.MobileCRUD;
import edu.mce.keerthana.mobileshop.models.Mobile;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MobileRepository implements MobileCRUD {

    private List<Mobile> mobiles;

    public MobileRepository() {
        mobiles = new ArrayList<>();
    }

    @Override
    public int createMobile(Mobile mobile) {
        int rowsInserted = 0;

        String query = "INSERT INTO mobile (brand, model, year_launched, price) VALUES (?,?,?,?)";

        try (
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/mobile_db",
                        "root",
                        "cse123");
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, mobile.getBrand());
            ps.setString(2, mobile.getModel());
            ps.setInt(3, mobile.getYearLaunched()); // ✅ FIXED
            ps.setDouble(4, mobile.getPrice());

            rowsInserted = ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error while creating mobile: " + e.getMessage());
        }

        return rowsInserted;
    }

    @Override
    public List<Mobile> readMobiles() {

        mobiles.clear();

        String query = "SELECT id, brand, model, year_launched, price FROM mobile";

        try (
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/mobile_db",
                        "root",
                        "cse123");
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {
                Long id = rs.getLong("id");
                String brand = rs.getString("brand");
                String model = rs.getString("model");
                Integer yearLaunched = rs.getInt("year_launched");
                Double price = rs.getDouble("price");

                mobiles.add(new Mobile(id, brand, model, yearLaunched, price));
            }

        } catch (SQLException e) {
            System.err.println("Error while reading all mobiles: " + e.getMessage());
        }

        return mobiles;
    }

    @Override
    public int updateMobile(Mobile mobile) {
        Connection con = null;
        PreparedStatement ps = null;
        String query = "UPDATE mobile SET brand = ?, model = ?, year_launched = ?, price = ? WHERE id = ?";
        int rowsUpdated = 0;
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mobile_db", "root", "cse123");
            ps = con.prepareStatement(query);
            ps.setString(1, mobile.getBrand());
            ps.setString(2, mobile.getModel());
            ps.setInt(3, mobile.getYearLaunched());
            ps.setDouble(4, mobile.getPrice());
            ps.setLong(5, mobile.getId());
            rowsUpdated = ps.executeUpdate();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.err.println("Error while updating mobile: " + e.getMessage());
        }
        return rowsUpdated;
    }

    @Override
    public int deleteMobile(Long id) {

        Connection con = null;
        PreparedStatement ps = null;

        String query = "DELETE FROM mobile WHERE id = ?";

        int rowsDeleted = 0;

        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mobile_db",
                    "root",
                    "cse123"
            );

            ps = con.prepareStatement(query);
            ps.setLong(1, id);

            rowsDeleted = ps.executeUpdate();

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.err.println(
                    "Error while deleting mobile: " + e.getMessage()
            );
        }

        return rowsDeleted;
    }


    @Override
    public Mobile readMobile(Long id) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Mobile mobile = null;

        String query = "SELECT id,brand,model,year_launched,price FROM mobile WHERE id=?";

        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mobile_db",
                    "root",
                    "cse123");

            ps = con.prepareStatement(query);
            ps.setLong(1, id);
            rs = ps.executeQuery();

            while (rs.next()) {
                String brand = rs.getString(2);
                String model = rs.getString(3);
                Integer yearLaunched = rs.getInt(4);
                Double price = rs.getDouble(5);

                mobile = new Mobile(id, brand, model, yearLaunched, price);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error while reading One mobile: " + e.getMessage());
        }
        return mobile;
    }
}

