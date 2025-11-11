/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Dal.DBContext;
import Model.Model;

/**
 *
 * @author phida
 */
public class ModelDAO extends DBContext{
        public List<Model> getAllModels() {
        List<Model> models = new ArrayList<>();
        String sql = "SELECT model_id, brand, model_name, year FROM Model";
        try (
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Model model = new Model(
                    rs.getInt("model_id"),
                    rs.getString("brand"),
                        rs.getString("type"),
                    rs.getString("model_name"),
                    rs.getString("year")
                );
                models.add(model);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return models;
    }

    public Model getModelById(int modelId) {
        String sql = "SELECT modelid, brand, modelname, year FROM Model WHERE modelid = ?";
        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, modelId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Model(
                        rs.getInt("modelid"),
                        rs.getString("brand"),
                        rs.getString("type"),
                        rs.getString("modelname"),
                        rs.getString("year")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    public void addModel(Model model) {
        String sql = "INSERT INTO Model (brand, modelname, year) VALUES (?, ?, ?)";
        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, model.getBrand());
            ps.setString(2, model.getModelName());
            ps.setString(3, model.getYear());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
