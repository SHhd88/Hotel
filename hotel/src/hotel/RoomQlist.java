/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel;
import java.util.Queue;
import java.io.PrintStream;
import java.util.ArrayDeque;

/**
 *
 * @author Legion
 */
public class RoomQlist {
    private Server sr;
     private static final int SERVERS = 3;
     private static final int CLIENTS = 20; 
    private static final double MEAN_SERVICE_TIME = 25; 
     private static final double MEAN_ARRIVAL_TIME = 4;  
     private static final Queue<Client> queue = new ArrayDeque<Client>();  
     private static ExpRandom randomService; 
     private static ExpRandom randomArrival;  
     private static Server[] servers = new Server[SERVERS];
     private static Client[] clients = new Client[CLIENTS]; 
 public RoomQlist(){ 
        
     
     System.out.println( "Number of servers:"+ SERVERS); 
     System.out.println( "Number of clients:"+ CLIENTS); 
      System.out.println("Mean service time:"+sr.getMeanServiceTime()); 
     System.out.println( "Mean interarrival time:"+ MEAN_ARRIVAL_TIME); 
     for (int i=0; i<SERVERS; i++) { 
         double meanServiceTime = randomService.nextDouble(); 
         servers[i] = new Server(i, meanServiceTime); 
         System.out.printf("Mean service time for %s: %4.1f%n", 
                 servers[i], servers[i].getMeanServiceTime());     
         
     } 
     int nextArrivalTime = 0; 
     for (int t=0, clientId=0; clientId < CLIENTS; t++) { 
         if (t == nextArrivalTime) { 
             nextArrivalTime = t + randomArrival.nextInt(); 
             Client client = clients[clientId] = new Client(++clientId, t); 
             queue.add(client); 
             System.out.println("\tClient queue: " + queue); 
         }  
         for (Server server : servers) { 
             if (t == server.getStopTime()) { 
                 server.stopServing(t); 
             } 
             if (server.isIdle() && !queue.isEmpty()) { 
                 Client client = (Client)queue.remove(); 
                 System.out.println("\tClient queue: " + queue); 
                 server.startServing(client,t); 
             } 
         }
     } 
 } 

/*  Public void display (){ 
RoomQlist temp= new RoomQlist ();
Server d; 
While (!isEmpty()){
d=DeQueue();
System.out.print(d+" ");
temp.enqueue(d); 
} 
While(!temp.isEmpty())
{
d=temp.DeQueue();
enqueue(d);
}
}*/

 

    
}
