package com.multi.board.service;

import com.multi.board.dao.MemberDao;
import com.multi.board.dto.MemberDTO;
import com.multi.board.exception.AppException;
import com.multi.board.util.PasswordEncoder;
import java.sql.SQLException;

public class MemberService {
    private MemberDao memberDao = new MemberDao();

    // AppException 추가
    public void signup(MemberDTO member) throws SQLException, AppException {
        if (memberDao.existsByUsername(member.getUsername())) {
            throw new AppException("이미 존재하는 아이디입니다.");
        }
        member.setPassword(PasswordEncoder.hash(member.getPassword()));
        memberDao.insert(member);
    }

    public MemberDTO login(String username, String password) throws SQLException, AppException {
        MemberDTO member = memberDao.findByUsername(username);
        if (member == null || !PasswordEncoder.matches(password, member.getPassword())) {
            throw new AppException("아이디 또는 비밀번호가 올바르지 않습니다.");
        }
        return member;
    }
}
