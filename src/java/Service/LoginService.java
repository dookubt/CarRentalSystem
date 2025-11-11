/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import DAO.UserDAO;
import Model.User;
/**
 *
 * @author phida
 */
public class LoginService {
    private UserDAO dao;
    
    public LoginService(){
        this.dao = new UserDAO();
    }
    public User login(String username, String password){
        return dao.getUserAccount(username, password);
    }
    
    public String LoginErrorMs(String username, String password){
        
        if(dao.getUserByUserName(username) == null){
            return "Invalid username !";
        }
        
        Boolean checkPass = dao.checkPassWord(password);
        if(!checkPass){
            return "Invalid password !";
        }
        
        return "Invalid username or password !"; 

    }
    
    public static void main(String[] args) {
       LoginService l = new LoginService();
        System.out.println(l.login("phi", "pass123"));
    }
    
}
