<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style type="text/css">
table,th,td{
border: 1px solid #ccc;
border-collapse: collapse;
}
th, td {padding: 10px 20px;}
</style>
</head>
<body>
<button type="button" onclick="location.href='insertForm?num=1'">글쓰기</button>


<table>
<td>deptno </td><td>dname </td><td>loc </td>
<c:forEach var="dept" items="${ dlist }">
<tr>
<td>${dept.deptno}</td><td>${dept.dname}</td><td>${dept.loc}</td>
</tr>
</c:forEach>
</table>
</body>
</html>