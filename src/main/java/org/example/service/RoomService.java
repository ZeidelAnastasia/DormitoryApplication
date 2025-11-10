package org.example.service;


import org.example.db.DatabaseUtil;
import org.example.model.Room;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class RoomService {

    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM Rooms";

        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Room room = new Room();
                room.setRoomId(rs.getInt("room_id"));
                room.setDormitoryId(rs.getInt("dormitory_id"));
                room.setRoomNumber(rs.getString("room_number"));
                room.setCapacity(rs.getInt("capacity"));
                room.setOccupied(rs.getBoolean("occupied"));
                room.setGenderRestriction(rs.getString("gender_restriction"));
                rooms.add(room);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rooms;
    }

    public Room getRoomById(int roomId) {
        Room room = null;
        String sql = "SELECT * FROM Rooms WHERE room_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, roomId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                room = new Room();
                room.setRoomId(rs.getInt("room_id"));
                room.setDormitoryId(rs.getInt("dormitory_id"));
                room.setRoomNumber(rs.getString("room_number"));
                room.setCapacity(rs.getInt("capacity"));
                room.setOccupied(rs.getBoolean("occupied"));
                room.setGenderRestriction(rs.getString("gender_restriction"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return room;
    }

    public boolean addRoom(Room room) {
        String sql = "INSERT INTO Rooms (room_id, dormitory_id, room_number, capacity, occupied, gender_restriction) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, room.getRoomId());
            pstmt.setInt(2, room.getDormitoryId());
            pstmt.setString(3, room.getRoomNumber());
            pstmt.setInt(4, room.getCapacity());
            pstmt.setBoolean(5, room.isOccupied());
            pstmt.setString(6, room.getGenderRestriction());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateRoom(Room room) {
        String sql = "UPDATE Rooms SET dormitory_id = ?, room_number = ?, capacity = ?, occupied = ?, gender_restriction = ? WHERE room_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, room.getDormitoryId());
            pstmt.setString(2, room.getRoomNumber());
            pstmt.setInt(3, room.getCapacity());
            pstmt.setBoolean(4, room.isOccupied());
            pstmt.setString(5, room.getGenderRestriction());
            pstmt.setInt(6, room.getRoomId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteRoom(int roomId) {
        String sql = "DELETE FROM Rooms WHERE room_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, roomId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Методы поиска по всем полям
    public Room searchRoomsByNumber(String roomNumber) {
        Room room= new Room();
        String sql = "SELECT * FROM Rooms WHERE room_number LIKE ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + roomNumber + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                room.setRoomId(rs.getInt("room_id"));
                room.setDormitoryId(rs.getInt("dormitory_id"));
                room.setRoomNumber(rs.getString("room_number"));
                room.setCapacity(rs.getInt("capacity"));
                room.setOccupied(rs.getBoolean("occupied"));
                room.setGenderRestriction(rs.getString("gender_restriction"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return room;
    }

    public List<Room> searchRoomsByDormitoryId(int dormitoryId) {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM Rooms WHERE dormitory_id = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, dormitoryId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Room room = new Room();
                room.setRoomId(rs.getInt("room_id"));
                room.setDormitoryId(rs.getInt("dormitory_id"));
                room.setRoomNumber(rs.getString("room_number"));
                room.setCapacity(rs.getInt("capacity"));
                room.setOccupied(rs.getBoolean("occupied"));
                room.setGenderRestriction(rs.getString("gender_restriction"));
                rooms.add(room);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rooms;
    }

    public List<String> searchEmptyRooms() {
        List<String> rooms = new ArrayList<>();
        String sql = "SELECT room_number FROM Rooms WHERE occupied = false"; // Предполагаем, что имя столбца с номером комнаты - room_number

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            // Извлекаем номера свободных комнат и добавляем их в список
            while (rs.next()) {
                String roomNumber = rs.getString("room_number"); // Получаем значение из столбца room_number
                rooms.add(roomNumber); // Добавляем номер комнаты в список
            }

        } catch (SQLException e) {
            e.printStackTrace(); // Логирование ошибки (можно заменить на более подробное сообщение)
        }

        return rooms; // Возвращаем список номеров свободных комнат
    }

}
