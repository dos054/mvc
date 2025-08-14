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
<button type="button" onclick="location.href='insertForm?num=2'">글쓰기</button>


<table>
<td>empno </td><td>ename </td><td>job </td>
<td>empno </td><td>hiredate </td><td>sal </td>
<td>comm </td><td>deptno </td>
<c:forEach var="emp" items="${elist}">
<tr>
<td>${emp.empno}</td><td>${emp.ename}</td><td>${emp.job}</td>
<td>${emp.mgr}</td><td>${emp.hiredate}</td><td>${emp.sal}</td>
<td>${emp.comm}</td><td>${emp.deptno}</td>
</tr>
</c:forEach>
</table>
</body>
</html>