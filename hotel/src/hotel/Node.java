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
public class Node {

   
    public Employee getData() {
        return Data;
    }

    public void setData(Employee Data) {
        this.Data = Data;
    }
    public Employee Data;
    public Node Prev;
    public Node Next;
    
    
    public Node (Employee data){
    Data = data;
    Next= null;
    Prev = null;
    }

    Node() {
        //To change body of generated methods, choose Tools | Templates.
    }
}
