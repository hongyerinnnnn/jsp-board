<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>게시글 목록</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .welcome-box {
            margin-bottom: 20px;
            border-radius: 10px;
            padding: 15px 20px;
        }
        table th, table td {
            vertical-align: middle;
            text-align: center;
        }
    </style>
</head>
<body>
<div class="container my-5">
    <h2 class="mb-4 text-center fw-bold">📋 게시글 목록</h2>

    <!-- 로그인 사용자 환영 메시지 -->
    <c:if test="${not empty sessionScope.loginMember}">
        <div class="welcome-box alert alert-light border d-flex justify-content-between align-items-center shadow-sm">
            <div class="d-flex align-items-center">
                <div class="rounded-circle bg-primary text-white d-flex justify-content-center align-items-center me-3"
                     style="width:40px; height:40px; font-weight:600;">
                        ${fn:substring(sessionScope.loginMember.nickname,0,1)}
                </div>
                <span class="fw-bold">
                    <strong>${sessionScope.loginMember.nickname}</strong> 님, 반가워요! 👋
                </span>
            </div>
            <div>
                <a href="${pageContext.request.contextPath}/member?action=logout" class="btn btn-outline-danger btn-sm">로그아웃</a>
                <a href="${pageContext.request.contextPath}/board?action=form" class="btn btn-success btn-sm">✍ 글쓰기</a>

            </div>
        </div>
    </c:if>

    <!-- 검색창 -->
    <form method="get" action="${pageContext.request.contextPath}/board" class="row g-2 mb-4">
        <input type="hidden" name="action" value="list"/>
        <div class="col-md-3">
            <select name="type" class="form-select">
                <option value="title">제목</option>
                <option value="content">내용</option>
                <option value="writer">작성자</option>
            </select>
        </div>
        <div class="col-md-7">
            <input type="text" name="keyword" class="form-control" placeholder="검색어를 입력하세요"/>
        </div>
        <div class="col-md-2 d-grid">
            <button type="submit" class="btn btn-primary">검색</button>
        </div>
    </form>

    <!-- 게시글 테이블 -->
    <div class="card shadow-sm">
        <div class="card-body p-0">
            <table class="table table-hover mb-0">
                <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>제목</th>
                    <th>작성자</th>
                    <th>조회수</th>
                    <th>작성일</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="b" items="${boards}">
                    <tr>
                        <td>${b.id}</td>
                        <td class="text-start">
                            <a href="${pageContext.request.contextPath}/board?action=detail&id=${b.id}" class="text-decoration-none fw-semibold">
                                    ${b.title}
                            </a>
                        </td>
                        <td>${b.writerId}</td>
                        <td>${b.viewCnt}</td>
                        <td>${b.createdAt}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
