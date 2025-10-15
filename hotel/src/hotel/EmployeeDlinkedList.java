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
public class EmployeeDlinkedList {

  static Node Head = null;
  static Node Tail = null;
  Employee employee = new Employee();

    static Node createNode(Employee employee) {
        Node staff = new Node();
        if (staff != null) {
            staff.Data = employee;
          staff.Next = null;
           staff.Prev = null;
        }
        return staff;
    }

    /*public static boolean AddNodeRoom(Person custmomerID) {
        boolean retval = false;
        Node room = createNode(custmomerID);
        if (room != null) {
            if (head == null) {
                head = tail = null;
            } else {
                tail.next = room;
                room.prev = tail;
                tail = room;
            }
            retval = true;
        }
        return retval;
    }*/
    public static boolean InsertNode(Employee data, int id) {
        boolean retval = false;
        Node emloyee = new Node(data);
        if (emloyee != null) {
            if (Head == null) {//The list is empty
                Head = Tail = emloyee;
            } else {
                if (id == 0) {  //index of employee =0 // there's employee(first node)
                    emloyee.Next = Head;
                    Head.Prev = emloyee;
                    Head = emloyee;
                } else {
                    //middle or last
                    Node temp;
                    temp = Head;
                    for (int i = 0; i < id - 1 && temp != null; i++) {
                        temp = temp.Next;
                    }
                    if (temp == null || temp == Tail) {//last node
                        Tail.Next = emloyee;
                        emloyee.Prev = Tail;
                        Tail = emloyee;
                    } else {//middle
                        emloyee.Next = temp.Next;
                        temp.Next.Prev = emloyee;
                        emloyee.Prev = temp;
                        temp.Next = emloyee;
                    }
                }
            }
retval=true;
        }
return retval;
    }

    public Node Search(Employee data) {//search data
        Node emloyee = Head;
        while (emloyee != null && emloyee.Data != data) {
           emloyee = emloyee.Next;
        }
        return emloyee;
    }

    public boolean DeleteNode(int loc){ // bel location
        boolean retval = false;
        if (Head != null) { //there's a list
            if (loc == 0) { //first node
                if (Head == Tail) { //only one node
                    Head = Tail = null;
                } else { 
                    Head = Head.Next;
                    Head.Prev = null;
                }
                retval = true;
            } 
            else { //middle or last node
                Node currentEmloyee = Head;
                for (int i = 0; i < loc && currentEmloyee != null; i++) {
                    currentEmloyee = currentEmloyee.Next;
                }
                if (currentEmloyee != null) { 
                    if (currentEmloyee == Tail) {
                        Tail = Tail.Prev;
                        Tail.Next = null;

                    } else {
                        currentEmloyee.Prev.Next = currentEmloyee.Next;
                        currentEmloyee.Next.Prev = currentEmloyee.Prev;
                    }
                    retval = true;
                }

            }
        }
        return retval;
    }

    public int count() {
        int c = 0;
        Node staff = Head;
        while (staff != null) {
            c++;
            staff = staff.Next;
        }
        return c;
    }
    
    public void PrintList()
    {
        Node temp = Head;
        while(temp != null)
        {
            System.out.println("Employee Data "+ temp.getData().getName() +"\n"+ temp.getData().getId());
            temp = temp.Next;
        }
       // System.out.println("Room Number "+temp.getNroom());
    }

    /*public void  ReverseList()
   {
       
           Node h,t;
           int temp;
           h = head;
           t = tail;
           while (h != t && h.next != t )
           {               
               temp = h.Data;
               h.Data = t.Data;
               t.Data = temp;
               h = h.next;
               t = t.prev;
           }
       }*/
}
