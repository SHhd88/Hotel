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
public class Queue {
    private int[]queue;
private int size; //Array Size
private int NumOfElement; // Actual number of element in the queue
private int front, rear; //Front is the begin, rear is the end
public Queue(int s)
{
queue = new int[s];
front = rear = NumOfElement = 0;
size = s;
s=200;
}

  //*  Queue1() {
      //  throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
  //}
public boolean EnQueue(int id)
{
boolean retval = false;
if(NumOfElement < size) //Queue is not full
{
queue[rear] =id;
NumOfElement++;
rear = (rear + 1) % size;
retval = true;
}
return retval;
}
public int DeQueue()
{
int retval = -1;
if(NumOfElement > 0) //Queue is not empty
{
retval = queue[front];
NumOfElement--;
front = (front + 1) % size;
}
return retval;
}
public void print(){
    System.out.println("Your Room is :" +NumOfElement);
}
}
    

