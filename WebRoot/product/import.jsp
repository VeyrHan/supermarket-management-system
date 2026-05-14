<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 2024/12/23
  Time: 下午9:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>导入商品数据</title>
</head>
<body>
<h2>导入商品数据</h2>
<form action="${pageContext.request.contextPath}/import" method="post" enctype="multipart/form-data">
    <input type="file" name="excelFile" required><br><br>
    <input type="submit" value="导入">
</form>
</body>
</html>
