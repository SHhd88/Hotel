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
public class Account {

    public double price;
    public double quantity;

    private String name;
    private int Room;
    private String RoomType;
    private String BedType;
  

    //overloading
    public Account() {
    }

    public Account(String name) {
        this.setName(name);
    }

    public Account(String name, int Room, String RoomType, String BedTypet) {
        this.setName(name);
        this.setRoom(Room);
        this.setRoomType(RoomType);
        this.setBedType(BedType);
        

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRoom() {
        return this.Room;
    }

    public void setRoom(int Room) {
        this.Room = Room;
    }

    public String getRoomType() {
        return RoomType;
    }

    public void setRoomType(String RoomType) {
        this.RoomType = RoomType;
    }

    public String getBedType() {
        return BedType;
    }

    public void setBedType(String BedType) {
        this.BedType = BedType;
    }

 
    

    public void display() {
        System.out.println("Name:" + this.getName());
        System.out.println("Room no." + this.getRoom());
        System.out.println("Room Type" + this.getRoomType());
        System.out.println("Bed Type" + this.getBedType());
       

    }

}
