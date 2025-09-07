package com.multi.board.dao;

import com.multi.board.dto.MemberDTO;
import com.multi.board.util.DB;
import java.sql.*;

public class MemberDao {

    public void insert(MemberDTO members) throws SQLException {
        String sql = "INSERT INTO members(username, password, nickname) VALUES(?, ?, ?)";
        try (Connection conn = DB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, members.getUsername());
            pstmt.setString(2, members.getPassword());
            pstmt.setString(3, members.getNickname());
            pstmt.executeUpdate();
        }
    }

    public boolean existsByUsername(String username) throws SQLException {
        String sql = "SELECT COUNT(*) FROM members WHERE username = ?";
        try (Connection conn = DB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public MemberDTO findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM members WHERE username = ?";
        try (Connection conn = DB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new MemberDTO(
                            rs.getLong("id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("nickname"),
                            rs.getTimestamp("created_at").toLocalDateTime()
                    );
                }
            }
        }
        return null;
    }
}
