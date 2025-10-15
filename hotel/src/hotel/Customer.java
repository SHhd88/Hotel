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
public class Customer extends Person {



    private String mobile;
    private String email;
    private String username;
    private String password;

    public Customer(){
    mobile="0123";
    email="hello";
    username="hoba_";
    password="1234";
    
    }
    
    public Customer(int id, String name, int age, String address, String nationality,String mobile,String email,String username,String password) {
        super(id, name);
        this.mobile = mobile;
        this.email = email;
        this.username=username;
        this.password=password;
    }
    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public void book(PCC account){
    
    account.getCheckin();
    account.getCheckout();
    }

   
    
    
    
}
