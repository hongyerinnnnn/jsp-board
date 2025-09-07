package com.multi.board.service;

import com.multi.board.dao.BoardDao;
import com.multi.board.dto.BoardDTO;
import com.multi.board.dto.PageRequest;

import java.util.List;

public class BoardService {
    private BoardDao boardDao = new BoardDao();

    // 게시글 목록
    public List<BoardDTO> list(PageRequest pageRequest) throws Exception {
        return boardDao.findAll(pageRequest);
    }

    // 게시글 상세
    public BoardDTO detail(Long id) throws Exception {
        BoardDTO board = boardDao.findById(id);
        if (board == null) throw new Exception("게시글 없음");
        return board;
    }

    // 게시글 작성
    public void write(BoardDTO board) throws Exception {
        boardDao.insert(board);
    }

    // 게시글 수정
    public void update(BoardDTO board) throws Exception {
        boardDao.update(board);
    }

    // 게시글 삭제
    public void delete(Long id) throws Exception {
        boardDao.delete(id);
    }
}
