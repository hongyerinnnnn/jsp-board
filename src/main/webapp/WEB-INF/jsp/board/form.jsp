<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>글쓰기</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <h2 class="mb-4 text-center">📝 새 글 작성</h2>
    <form action="${pageContext.request.contextPath}/board?action=write" method="post" class="was-validated">
        <div class="mb-3">
            <label for="title" class="form-label">제목</label>
            <input type="text" class="form-control" id="title" name="title" required>
            <div class="invalid-feedback">제목을 입력해주세요.</div>
        </div>

        <div class="mb-3">
            <label for="content" class="form-label">내용</label>
            <textarea class="form-control" id="content" name="content" rows="5" required></textarea>
            <div class="invalid-feedback">내용을 입력해주세요.</div>
        </div>

        <button type="submit" class="btn btn-success w-100">작성</button>
    </form>
</div>
</body>
</html>
