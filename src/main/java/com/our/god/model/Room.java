package com.our.god.model;

public class Room {
    private String roomId;

    private String rname;

    private String school;

    public Room(String roomId, String rname, String school) {
        this.roomId = roomId;
        this.rname = rname;
        this.school = school;
    }

    public Room() {
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId == null ? "" : roomId.trim();
    }

    public String getRname() {
        return rname;
    }

    public void setRname(String rname) {
        this.rname = rname == null ? "" : rname.trim();
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school == null ? "" : school.trim();
    }
}