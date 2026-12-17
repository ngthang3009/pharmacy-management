/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.model;

/**
 *
 * @author ADMIN
 */
public class UserError {

    private String userIDErr;
    private String passwordErr;
    private String fullNameErr;
    private boolean genderErr;
    private String birthDayErr;
    private String roleIDErr;
    private boolean activeErr;

    public UserError(String userIDErr, String passwordErr, String fullNameErr, boolean genderErr, String birthDayErr, String roleIDErr, boolean activeErr) {
        this.userIDErr = userIDErr;
        this.passwordErr = passwordErr;
        this.fullNameErr = fullNameErr;
        this.genderErr = genderErr;
        this.birthDayErr = birthDayErr;
        this.roleIDErr = roleIDErr;
        this.activeErr = activeErr;
    }

    public UserError() {
    }
    

    public String getUserIDErr() {
        return userIDErr;
    }

    public void setUserIDErr(String userIDErr) {
        this.userIDErr = userIDErr;
    }

    public String getPasswordErr() {
        return passwordErr;
    }

    public void setPasswordErr(String passwordErr) {
        this.passwordErr = passwordErr;
    }

    public String getFullNameErr() {
        return fullNameErr;
    }

    public void setFullNameErr(String fullNameErr) {
        this.fullNameErr = fullNameErr;
    }

    public boolean isGenderErr() {
        return genderErr;
    }

    public void setGenderErr(boolean genderErr) {
        this.genderErr = genderErr;
    }

    public String getBirthDayErr() {
        return birthDayErr;
    }

    public void setBirthDayErr(String birthDayErr) {
        this.birthDayErr = birthDayErr;
    }

    public String getRoleIDErr() {
        return roleIDErr;
    }

    public void setRoleIDErr(String roleIDErr) {
        this.roleIDErr = roleIDErr;
    }

    public boolean isActiveErr() {
        return activeErr;
    }

    public void setActiveErr(boolean activeErr) {
        this.activeErr = activeErr;
    }
     
}
