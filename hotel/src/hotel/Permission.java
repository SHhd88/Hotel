/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel;

/**
 *
 * @author Legion
 */
public class Permission {

    private Payment permission_id;
    private int permission_role_id;
    private String permission_title;
    private String permission_module;
    private Payment permission_desc;

    public Permission(Payment permission_id,
            int permission_role_id,
            String permission_title,
            String permission_module,
           Payment permission_desc) {
        this.permission_id = permission_id;
        this.permission_role_id = permission_role_id;
        this.permission_title = permission_title;
        this.permission_module = permission_module;
        this.permission_desc = permission_desc;
    }

    public Payment getPermission_id() {
        return permission_id;
    }

    public void setPermission_id(Payment permission_id) {
        this.permission_id = permission_id;
    }

    public int getPermission_role_id() {
        return permission_role_id;
    }

    public void setPermission_role_id(int permission_role_id) {
        this.permission_role_id = permission_role_id;
    }

    public String getPermission_title() {
        return permission_title;
    }

    public void setPermission_title(String permission_title) {
        this.permission_title = permission_title;
    }

    public String getPermission_module() {
        return permission_module;
    }

    public void setPermission_module(String permission_module) {
        this.permission_module = permission_module;
    }

    public Payment getPermission_desc() {
        return permission_desc;
    }

    public void setPermission_desc(Payment permission_desc) {
        this.permission_desc = permission_desc;
    }
}
