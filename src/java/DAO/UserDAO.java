/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import java.sql.PreparedStatement;
import Dal.DBContext;
import Model.User;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author phida
 */
public class UserDAO extends DBContext{
    public User getUserAccount(String username, String password){
        try {
            String sql = "select * from [user] where username = ? and password = ?";
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, username);
            st.setString(2, password);
            ResultSet rs = st.executeQuery();
            if(rs.next()){
                return new User(
                        rs.getInt("userid"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("fullname"),
                        rs.getString("email"),
                        rs.getInt("phone"),
                        rs.getString("address"));
            }
            
            
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }
            
            public User getUserByID(int id){      
                try {
                String sql = "select * from [User] where userid = ?";
                PreparedStatement st = connection.prepareStatement(sql);
                st.setInt(1, id);
                ResultSet rs = st.executeQuery();
                if(rs.next()){
                return new User(rs.getInt("userid"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("fullname"),
                        rs.getString("email"),
                        rs.getInt("phone"),
                        rs.getString("address"));
                }
                } catch (SQLException e) {
                    System.out.println(e);
                }
                return null;
            }
            
                public User getUserByUserName(String username){      
                try {
                String sql = "select * from [User] where username = ?";
                PreparedStatement st = connection.prepareStatement(sql);
                st.setString(1, username);
                ResultSet rs = st.executeQuery();
                if(rs.next()){
                return new User(
                        rs.getInt("userid"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("fullname"),
                        rs.getString("email"),
                        rs.getInt("phone"),
                        rs.getString("address"));
                }
                } catch (SQLException e) {
                    System.out.println(e);
                }
                return null;
            }
                
                   public boolean checkPassWord(String pass){
        String sql = "select * from [user] where password = ?";        
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, pass);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                return true;
            }
        } catch (SQLException e){ 
            System.out.println(e);

        }
        return false;
    }
            
            public static void main(String[] args) {
        UserDAO dao = new UserDAO();
                System.out.println(dao.getUserByID(1));
                System.out.println(dao.checkPassWord("pass123"));
                System.out.println(dao.getUserByUserName("phi"));
    }
            
            
}
