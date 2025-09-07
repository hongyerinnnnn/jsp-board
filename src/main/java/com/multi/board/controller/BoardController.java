package com.multi.board.controller;

import com.multi.board.dto.BoardDTO;
import com.multi.board.dto.PageRequest;
import com.multi.board.dto.MemberDTO;
import com.multi.board.service.BoardService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/board")
public class BoardController extends HttpServlet {
    private BoardService boardService = new BoardService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("list".equals(action)) {
                int page = req.getParameter("page") != null ? Integer.parseInt(req.getParameter("page")) : 1;
                int size = req.getParameter("size") != null ? Integer.parseInt(req.getParameter("size")) : 10;
                String type = req.getParameter("type");
                String keyword = req.getParameter("keyword");

                PageRequest pageRequest = new PageRequest(page, size, type, keyword);
                List<BoardDTO> list = boardService.list(pageRequest);
                req.setAttribute("boards", list);
                req.getRequestDispatcher("/WEB-INF/jsp/board/list.jsp").forward(req, resp);

            } else if ("form".equals(action)) {
                req.getRequestDispatcher("/WEB-INF/jsp/board/form.jsp").forward(req, resp);
            } else if ("detail".equals(action)) {
                Long id = Long.parseLong(req.getParameter("id"));
                BoardDTO board = boardService.detail(id);
                req.setAttribute("board", board);
                req.getRequestDispatcher("/WEB-INF/jsp/board/detail.jsp").forward(req, resp);
            }

        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/error/500.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("write".equals(action)) {
                HttpSession session = req.getSession();
                MemberDTO loginMember = (MemberDTO) session.getAttribute("loginMember");
                if (loginMember == null) {
                    resp.sendRedirect(req.getContextPath() + "/member?action=login");
                    return;
                }

                String title = req.getParameter("title");
                String content = req.getParameter("content");

                BoardDTO board = new BoardDTO();
                board.setTitle(title);
                board.setContent(content);
                board.setWriterId(loginMember.getId());

                boardService.write(board);

                // 글 쓰고 바로 목록으로 이동
                resp.sendRedirect(req.getContextPath() + "/board?action=list&page=1&size=10");
            }
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/error/500.jsp").forward(req, resp);
        }
    }
}
