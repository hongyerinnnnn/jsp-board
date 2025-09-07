<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>회원가입</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f1f3f5;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .signup-wrapper {
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .signup-container {
            width: 100%;
            max-width: 450px;
            padding: 40px 30px;
            background-color: #ffffff;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.1);
        }

        .signup-container h2 {
            text-align: center;
            margin-bottom: 30px;
            font-weight: 600;
            color: #343a40;
        }

        .form-control:focus {
            box-shadow: none;
            border-color: #6c757d; /* 차분한 회색 */
        }

        /* 회원가입 버튼 - 뮤트톤 블루그레이 */
        .btn-signup {
            background-color: #6c757d;
            border: none;
            color: #fff;
            font-weight: 500;
            padding: 12px;
            border-radius: 8px;
            transition: 0.3s;
        }

        .btn-signup:hover {
            background-color: #5a6268;
        }

        .login-link {
            margin-top: 15px;
            display: block;
            text-align: center;
        }

        .alert {
            font-size: 0.9rem;
        }
    </style>
</head>
<body>

<div class="signup-wrapper">
    <div class="signup-container">
        <h2>회원가입</h2>

        <c:if test="${not empty error}">
            <div class="alert alert-danger" role="alert">
                    ${error}
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/member?action=signup" method="post" class="was-validated">
            <div class="mb-3">
                <label for="username" class="form-label">아이디</label>
                <input type="text" class="form-control form-control-lg" id="username" name="username" placeholder="아이디 입력" required>
                <div class="valid-feedback">좋아요!</div>
                <div class="invalid-feedback">아이디를 입력해주세요.</div>
            </div>

            <div class="mb-3">
                <label for="password" class="form-label">비밀번호</label>
                <input type="password" class="form-control form-control-lg" id="password" name="password" placeholder="비밀번호 입력" required>
                <div class="valid-feedback">좋아요!</div>
                <div class="invalid-feedback">비밀번호를 입력해주세요.</div>
            </div>

            <div class="mb-3">
                <label for="nickname" class="form-label">닉네임</label>
                <input type="text" class="form-control form-control-lg" id="nickname" name="nickname" placeholder="닉네임 입력" required>
                <div class="valid-feedback">좋아요!</div>
                <div class="invalid-feedback">닉네임을 입력해주세요.</div>
            </div>

            <button type="submit" class="btn btn-signup w-100 btn-lg">회원가입</button>
        </form>

        <a href="${pageContext.request.contextPath}/member?action=login" class="login-link btn btn-outline-secondary w-100 btn-lg">로그인</a>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
