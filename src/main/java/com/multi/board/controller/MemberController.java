package com.multi.board.controller;

import com.multi.board.dto.MemberDTO;
import com.multi.board.exception.AppException;
import com.multi.board.service.MemberService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/member")
public class MemberController extends HttpServlet {
    private MemberService memberService = new MemberService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("login".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/jsp/member/login.jsp").forward(req, resp);
        } else if ("signup".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/jsp/member/signup.jsp").forward(req, resp);
        } else if ("logout".equals(action)) {
            req.getSession().invalidate();
            resp.sendRedirect(req.getContextPath() + "/WEB-INF/jsp/member/login.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("login".equals(action)) {
                String username = req.getParameter("username");
                String password = req.getParameter("password");
                MemberDTO member = memberService.login(username, password);
                req.getSession().setAttribute("loginMember", member);
                resp.sendRedirect(req.getContextPath() + "/board?action=list&page=1&size=10");
            } else if ("signup".equals(action)) {
                MemberDTO member = new MemberDTO();
                member.setUsername(req.getParameter("username"));
                member.setPassword(req.getParameter("password"));
                member.setNickname(req.getParameter("nickname"));
                memberService.signup(member);
                resp.sendRedirect(req.getContextPath() + "/member?action=login");
            }
        } catch (AppException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/error/500.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
