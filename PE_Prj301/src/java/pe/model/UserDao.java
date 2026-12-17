/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pe.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import pe.utils.DbUtils;

/**
 *
 * @author Computing Fundamental - HCM Campus
 */
public class UserDao {

    //-----            your code here   --------------------------------
    public UserDto checkLogin(String Username, String Password) {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        String userID;
        String password;
        String fullName;
        boolean gender;
        String birthDay;
        String roleID;
        boolean active;
        UserDto user = null;
        try {
            conn = DbUtils.getConnection();
            p = conn.prepareStatement("select * from [User] where userID = ? and password = ?");
            p.setString(1, Username);
            p.setString(2, Password);
            rs = p.executeQuery();
            if (rs.next()) {
                userID = rs.getString("userID");
                password = rs.getString("password");
                fullName = rs.getString("fullName");
                gender = rs.getBoolean("gender");
                birthDay = rs.getString("birthDay");
                roleID = rs.getString("roleID");
                active = rs.getBoolean("active");

                user = new UserDto(userID, password, fullName, gender, birthDay, roleID, active);
                if (conn != null) {
                    conn.close();
                }
                if (p != null) {
                    p.close();
                }
                if (rs != null) {
                    rs.close();
                }
            } else {
                user = null;
            }
        } catch (SQLException e) {
            System.out.println(e);
        } catch (ClassNotFoundException e) {
            System.out.println(e);
        }
        return user;
    }

    public boolean checkDupplicate(String Username) {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        boolean result = false;
        try {
            conn = DbUtils.getConnection();
            p = conn.prepareStatement("select * from [User] where userID = ?");
            p.setString(1, Username);
            rs = p.executeQuery();
            if (rs.next()) {
                return true;
            }
            if (conn != null) {
                conn.close();
            }
            if (p != null) {
                p.close();
            }
            if (rs != null) {
                rs.close();
            }

        } catch (SQLException e) {
            System.out.println(e);
        } catch (ClassNotFoundException e) {
            System.out.println(e);
        }
        return result;
    }
    
    public int createUser(UserDto new_user){
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;
        try{
            conn = DbUtils.getConnection();
            p = conn.prepareStatement("INSERT INTO [User] (userID, password, fullName, gender, birthDay, roleID, active) VALUES (?,?,?,?,?,?,?)");
            p.setString(1, new_user.getUserID());
            p.setString(2, new_user.getPassword());
            p.setString(3, new_user.getFullName());
            p.setBoolean(4, new_user.isGender());
            p.setString(5, new_user.getBirthDay());
            p.setString(6, new_user.getRoleID());
            p.setBoolean(7, new_user.isActive());
            
            result = p.executeUpdate();
            
            if (conn != null){
                conn.close();
            }
            if (p!= null){
                p.close();
            }
        } catch(ClassNotFoundException e){
            System.out.println(e);
        } catch (SQLException e){
            System.out.println(e);
        }
        return result;
    }
    
    
    public List<UserDto> getList(boolean status){
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        
        String userID;
        String password;
        String fullName;
        boolean gender;
        String birthDay;
        String roleID;
        boolean active;
        
        
        List<UserDto> list = new ArrayList<>();
        try{
            conn = DbUtils.getConnection();
            p = conn.prepareStatement("select * from [User] where active = ?");
            p.setBoolean(1, status);
            rs =  p.executeQuery();
            while(rs.next()){
                  userID = rs.getString("userID");
                password = rs.getString("password");
                fullName = rs.getString("fullName");
                gender = rs.getBoolean("gender");
                birthDay = rs.getString("birthDay");
                roleID = rs.getString("roleID");
                active = rs.getBoolean("active");
                UserDto user = new UserDto(userID, password, fullName, gender, birthDay, roleID, active);
                list.add(user);
            }
                if (conn != null) {
                    conn.close();
                }
                if (p != null) {
                    p.close();
                }
                if (rs != null) {
                    rs.close();
                }
            
        } catch(SQLException e){
            System.out.println(e);
        } catch(ClassNotFoundException e){
            System.out.println(e);
        }
        return list;   
    }

}
