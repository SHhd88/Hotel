/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel;

import java.util.Date;

/**
 *
 * @author Legion
 */
public class Payment {

    private int payment_id;
    private int customer_id;
    private String payment_description;
    private String payment_amount;
    private String payment_date;

    public Payment( int payment_id,int customer_id,String payment_description,String payment_amount,String payment_dateDate){
    payment_id=150;
    customer_id=1234;
    payment_description="creditcard";
    payment_amount="medium";
    payment_date="DD/MM/YYYY";
    
    }
    public int getPayment_id() {
        return payment_id;
    }

    public void setPayment_id(int payment_id) {
        this.payment_id = payment_id;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public String getPayment_description() {
        return payment_description;
    }

    public void setPayment_description(String payment_description) {
        this.payment_description = payment_description;
    }

    public String getPayment_amount() {
        return payment_amount;
    }

    public void setPayment_amount(String payment_amount) {
        this.payment_amount = payment_amount;
    }

    public String getPayment_date() {
        return payment_date;
    }

    public void setPayment_date(String payment_date) {
        this.payment_date = payment_date;
    }
    public void print_emp_data(){
    System.out.println("Payment ID"+payment_id);
    System.out.println("Customer ID"+customer_id);
    System.out.println("Payment Description"+payment_description);
    System.out.println("Payment Amount"+payment_amount);
    System.out.println("Payment Date"+payment_date);
    
    }

}
