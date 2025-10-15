/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel;

import java.util.Scanner;

/**
 *
 * @author Legion
 */
public class Hotel {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to our Hotel ");
        System.out.println("------------------------------");
        System.out.println("\n--Please log in to the system--");
       Person p1= new Person();
        System.out.println("\nEnter ID");
        p1.setId(sc.nextInt());
        System.out.println("\nEnter Name");
        p1.setName(sc.next());
       

      /*  System.out.println("Do you want to reserve a Room? Yes=1,No=2");
       
        int choice = sc.nextInt();
        if (choice == 1) {
            System.out.println("Please choose your package(P1=1,P2=2,P3=3");
            int choose = sc.nextInt();
            if (choose == 1) {
                //package1

                System.out.println("DETAILS");
                System.out.println("1 bedroom with balcony" + "GOOD FOR 4-5 GUESTS");
                System.out.println("TO RESERVE:price 2,000 via bank deposit;refundable upon check-out; " + "non-refundable on cancellation;strictly,no re-schedulling.First reserve ,gets the room");
                System.out.println("Fixed Schedule");
                System.out.println("CHECK IN:12PM");
                System.out.println("CHECK OUT:12AM");

                System.out.println("Please fill up the needed informations");
                Account a1 = new Account();
                PCC p = new PCC();
                System.out.println("Name:-");
                a1.setName(sc.next());
                System.out.println("Room No:-");
                a1.setRoom(sc.nextInt());
                System.out.println("Room Type:-");
                a1.setRoomType(sc.next());
                System.out.println("Bed Type:-");
                a1.setBedType(sc.next());
                System.out.println("Phone Number:-");
                p.setPhoneNumber(sc.nextInt());
                System.out.println("Check in:-");
                p.setCheckin(sc.nextInt());
                System.out.println("Check out:-");
                p.setCheckout(sc.nextInt());
               
                Payment s = new Payment(40, 500, "VISA", "10k", "date");
                System.out.println("enter payment id");
                s.setPayment_id(sc.nextInt());
                System.out.println("enter your id");
                s.setCustomer_id(sc.nextInt());
                System.out.println("enter payment Description");
                s.setPayment_description(sc.next());
                System.out.println("enter payment Amount");
                s.setPayment_amount(sc.next());
                System.out.println("enter payment Date");
                s.setPayment_date(sc.next());
                
                a1.display();
                p.display();
                s.print_emp_data();
            } else {
                System.out.println("System is invalid ");
            }
        } else {
            System.out.println("GoodBye");
        }*/
EmployeeDlinkedList op= new EmployeeDlinkedList();
//op.InsertNode(, sc.nextInt());
op.PrintList();
RoomQlist tmp = new RoomQlist();
 System.out.println(tmp);


/*  PriortyQueueArray  pq = new PriortyQueueArray(5);
     tmp.Insert(4);
     pq.Insert(5);
     pq.Insert(2);
     pq.Insert(1);
     pq.Insert(3);
 temp.enqueue(1);
	  temp.enqueue(2);
	  ob.enqueue(3);
	  ob.enqueue(4);
	  ob.enqueue(5);
	  ob.display();
	  ob.dequeue();
	  ob.display();*/



}}
