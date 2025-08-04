<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
  <title>Thêm mới danh mục</title>
</head>
<body>
<h2>Thêm danh mục</h2>

<c:if test="${not empty error}">
  <p style="color: red;">${error}</p>
</c:if>

<form method="post" action="${pageContext.request.contextPath}/add-category">
  <p>
    <label>Tên danh mục:</label>
    <input type="text" name="name" />
  </p>
  <p>
    <label>Mô tả:</label>
    <input type="text" name="description" />
  </p>
  <p>
    <label>Trạng thái:</label>
    <input type="checkbox" name="status" checked />
  </p>
  <p>
    <button type="submit">Thêm mới</button>
  </p>
</form>

<a href="${pageContext.request.contextPath}/categories">Quay lại danh sách</a>

</body>
</html>

