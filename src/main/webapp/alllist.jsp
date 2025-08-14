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
<button type="button" onclick="location.href='insertForm?num=3'">글쓰기</button>


<table>
<tr>
<td>deptno </td><td>dname </td><td>loc </td>
<td>empno </td><td>ename </td><td>job </td>
<td>empno </td><td>hiredate </td><td>sal </td>
<td>comm </td><td>deptno </td>
</tr>
<c:forEach var="all" items="${ alist }">
<tr>
<td>${all.deptno}</td><td>${all.dname}</td><td>${all.loc}</td>
<td>${all.empno}</td><td>${all.ename}</td><td>${all.job}</td>
<td>${all.mgr}</td><td>${all.hiredate}</td><td>${all.sal}</td>
<td>${all.comm}</td><td>${all.deptno}</td>
</tr>
</c:forEach>
</table>
</body>
</html>