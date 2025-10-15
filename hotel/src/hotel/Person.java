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
public class Person {
   
    private int id;    
    private String name;

    public int getNroom() {
        return nroom;
    }

    public void setNroom(int nroom) {
        this.nroom = nroom;
    }
    private int nroom;
   
    
    public Person(){
    id=100;
    name=" ";
    
    
    }
    public Person(int id,String name, int nroom){
    
       this.id=id;
        this.name = name;
    this.nroom=nroom;
    }
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
        public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
