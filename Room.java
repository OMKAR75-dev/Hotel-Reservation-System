public class Room {
    int roomId;
    String category;
    boolean isAvailable;

    public Room(int roomId, String category) {
        this.roomId = roomId;
        this.category = category;
        this.isAvailable = true;
    }
}