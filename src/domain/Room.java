package domain;

public class Room {
    private int id_room;
    private String state;

    public Room() {
    }

    public Room(int id_room, String state) {
        this.id_room = id_room;
        this.state = state;
    }

    public int getId_room() {
        return id_room;
    }

    public void setId_room(int id_room) {
        this.id_room = id_room;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "Room{" +
                "id_room=" + id_room +
                ", state='" + state + '\'' +
                '}';
    }
}
