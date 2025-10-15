/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel;

import java.io.PrintStream;

/**
 *
 * @author Legion
 */
public class Client {
    private int id ;
    private int startTime;
    
    public Client (int id ,int time ){
        this.id = id ;
     // System.out.printf("%s arrived at time %d.%n"+time);
        
    }
    public void setStartTime(int time ){
        startTime =time;
    }

    /**
     *
     * @return
     */
    @Override
    public String toString(){
        return "#"+id;
    }
       
}
    

