package com.our.god.dao;

import com.our.god.model.Room;

import java.util.List;

public interface RoomMapper {
    int delete(String roomId);

    int insert(Room record);

    int update(Room record);

    List<Room> selectBySchool(String school);
}