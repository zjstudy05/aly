<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>
<!DOCTYPE html>
<html>
<head>
<base href="<%=basePath%>">
<meta charset="UTF-8">
<title>注册</title>
<link href="static/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<form class="form-horizontal" action="user/register" method="post">
		<br><br>
		<div class="form-group">
			<label class="col-sm-4 control-label">姓名</label>
			<div class="col-sm-4">
				<input name="uname" class="form-control"  type="text" value="${uname }" placeholder="姓名" />
			</div>
		</div>
		<div class="form-group">
			<label class="col-sm-4 control-label">密码</label>
			<div class="col-sm-4">
				<input name="upass" class="form-control"  type="password"  placeholder="密码" />
			</div>
		</div>
		<div class="form-group">
			<label class="col-sm-4 control-label">确认密码</label>
			<div class="col-sm-4">
				<input name="reupass" class="form-control"  type="password"  placeholder="确认密码" />
			</div>
		</div>
		<div class="form-group">
			<div class="col-sm-offset-5 col-sm-6">
				<button type="submit" class="btn btn-success">注册</button>
				<button type="reset" class="btn btn-primary">重置</button>
			</div>
		</div>
	</form>
</body>
</html>