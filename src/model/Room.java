
package model;

/**
 *
 * @author Nitro 5
 */
public class Room {
    private String roomNo;
    private String roomType;
    private double roomCharge;

    public Room(){}
    
    public Room(String roomNo, String roomType, double roomCharge) {
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.roomCharge = roomCharge;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getRoomCharge() {
        return roomCharge;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public void setRoomCharge(double roomCharge) {
        this.roomCharge = roomCharge;
    }
    
    
}
