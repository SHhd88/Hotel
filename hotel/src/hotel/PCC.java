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
public class PCC {
    private Integer PhoneNumber;
 private Integer Checkin ;
 private Integer Checkout;

    public Integer getPhoneNumber() {
        return PhoneNumber;
    }

    public Integer getCheckin() {
        return Checkin;
    }

    public Integer getCheckout() {
        return Checkout;
    }
 
 public void setPhoneNumber (Integer PhoneNumber ){
     this.PhoneNumber= PhoneNumber;
 }
 public void setCheckin (Integer Checkin ){
     this.Checkin= Checkin; 
 } 
 public void setCheckout (Integer Checkout ){
     this.Checkout= Checkout; 
 }
 public void display(){
    System.out.print("Phone Number "+this.getPhoneNumber()+"\n");
    System.out.print("Check In "+this.getCheckin()+"\n");
    System.out.print("Check Out "+this.getCheckout()+"\n");
     
}
}
