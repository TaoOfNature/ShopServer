package com.our.god.model;

import java.util.List;

public class SchoolAndRoom extends School {
    private List<Room> roomList;

    public List<Room> getRoomList() {
        return roomList;
    }

    public void setRoomList(List<Room> roomList) {
        this.roomList = roomList;
    }
}
