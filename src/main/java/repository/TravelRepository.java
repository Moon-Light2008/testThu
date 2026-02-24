package repository;

import helper.DbConnector;
import model.travel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TravelRepository {

    public List<travel> getAll() throws Exception {
        List<travel> travels = new ArrayList<travel>();
        try{
            Connection conn = DbConnector.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Destinations");
            while (rs.next()) {
                Integer id = rs.getInt("id");
                String name = rs.getString("name");
                String country = rs.getString("country");
                Integer budget = rs.getInt("budget_est");
                Boolean visited = rs.getBoolean("is_visited");

                travel travel1 = new travel();
                travel1.setId(id);
                travel1.setName(name);
                travel1.setCountry(country);
                travel1.setBudget(budget);
                travel1.setVisited(visited);
                travels.add(travel1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return travels;
    }

    public int deleteById(Integer id) throws Exception {
        String sql = "DELETE FROM Destinations WHERE id = " + id;
        try(Connection conn = DbConnector.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            return stmt.executeUpdate();
        }catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int add(travel travel) throws Exception {
        String sql = "INSERT INTO Destinations(name, country, budget_est, is_visited) VALUES (?,?,?,?)";
        try(Connection conn = DbConnector.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, travel.getName());
            stmt.setString(2, travel.getCountry());
            stmt.setInt(3, travel.getBudget());
            stmt.setBoolean(4, travel.isVisited());
            return stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public travel getById(Integer id) throws Exception {
        travel travel = null;
        String sql = "SELECT * FROM Destinations WHERE id = " + id;
        try(Connection conn = DbConnector.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
            travel = new travel();
            travel.setId(rs.getInt("id"));
            travel.setName(rs.getString("name"));
            travel.setCountry(rs.getString("country"));
            travel.setBudget(rs.getInt("budget_est"));
            travel.setVisited(rs.getBoolean("is_visited"));
            }
            rs.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return travel;
    }

    public int update(travel travel) throws Exception {
        String sql = "UPDATE Destinations SET name = ?, country = ?, budget_est = ?, is_visited = ? WHERE id = ?";
        try(Connection conn = DbConnector.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, travel.getName());
            stmt.setString(2, travel.getCountry());
            stmt.setInt(3, travel.getBudget());
            stmt.setBoolean(4, travel.isVisited());
            stmt.setInt(5, travel.getId());
            return stmt.executeUpdate();

        } catch (Exception e){
            e.printStackTrace();
        }
        return -1;
    }

}
