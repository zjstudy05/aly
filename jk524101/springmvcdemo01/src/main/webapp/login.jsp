<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>注册</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/login1"  method="get">
    用户名：<input type="text" name="uname" /> <br/>
    密&nbsp;&nbsp;&nbsp;码：<input type="text" name="upwd" /><br/>
    年&nbsp;  龄：<input type="text" name="uage" /><br/>
    <br/>
    <input type="submit" value="登录"/>
</form>
</body>
</html>

