package com.multi.board.dao;

import com.multi.board.dto.BoardDTO;
import com.multi.board.dto.PageRequest;
import com.multi.board.util.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BoardDao {

    // 게시글 목록 조회 (검색 + 페이징)
    public List<BoardDTO> findAll(PageRequest pageRequest) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM board");
        if (pageRequest.getType() != null && pageRequest.getKeyword() != null && !pageRequest.getKeyword().isEmpty()) {
            sql.append(" WHERE ").append(pageRequest.getType()).append(" LIKE ?");
        }
        sql.append(" ORDER BY created_at DESC LIMIT ?, ?");

        List<BoardDTO> list = new ArrayList<>();
        try (Connection conn = DB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            int idx = 1;
            if (pageRequest.getType() != null && pageRequest.getKeyword() != null && !pageRequest.getKeyword().isEmpty()) {
                pstmt.setString(idx++, "%" + pageRequest.getKeyword() + "%");
            }
            pstmt.setInt(idx++, pageRequest.getOffset());
            pstmt.setInt(idx, pageRequest.getSize());

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    // 게시글 상세 조회 (조회수 포함)
    public BoardDTO findById(Long id) throws SQLException {
        String updateViewCnt = "UPDATE board SET view_cnt = view_cnt + 1 WHERE id = ?";
        String select = "SELECT * FROM board WHERE id = ?";
        try (Connection conn = DB.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement pstmt = conn.prepareStatement(updateViewCnt)) {
                pstmt.setLong(1, id);
                pstmt.executeUpdate();
            }

            BoardDTO board = null;
            try (PreparedStatement pstmt = conn.prepareStatement(select)) {
                pstmt.setLong(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        board = mapRow(rs);
                    }
                }
            }

            conn.commit();
            return board;
        }
    }

    // 게시글 작성
    public void insert(BoardDTO board) throws SQLException {
        String sql = "INSERT INTO board(title, content, writer_id) VALUES(?, ?, ?)";
        try (Connection conn = DB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, board.getTitle());
            pstmt.setString(2, board.getContent());
            pstmt.setLong(3, board.getWriterId());
            pstmt.executeUpdate();
        }
    }

    // 게시글 수정
    public void update(BoardDTO board) throws SQLException {
        String sql = "UPDATE board SET title = ?, content = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        try (Connection conn = DB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, board.getTitle());
            pstmt.setString(2, board.getContent());
            pstmt.setLong(3, board.getId());
            pstmt.executeUpdate();
        }
    }

    // 게시글 삭제
    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM board WHERE id = ?";
        try (Connection conn = DB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        }
    }

    private BoardDTO mapRow(ResultSet rs) throws SQLException {
        return new BoardDTO(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getString("content"),
                rs.getLong("writer_id"),
                rs.getInt("view_cnt"),
                rs.getTimestamp("created_at").toLocalDateTime(),
                rs.getTimestamp("updated_at") != null ? rs.getTimestamp("updated_at").toLocalDateTime() : null
        );
    }
}
