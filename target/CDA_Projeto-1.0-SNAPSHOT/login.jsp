<%-- 
    Document   : login
    Created on : 21 de set de 2026, 14:00:59
    Author     : 15644256650
--%>
<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %> 
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@include file="menu.jsp" %>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
</head>
<body>
    <form id="cadastroForm" name="cadastro" method="post"  action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
        <p>
            <label>Username:</label>
            <input type="text" name="username" required>
        </p>
        <p>
            <label>Password:</label>
            <input type="password" name="password" required>
        </p>
        <p>
            <input type="submit" value="Login">
        </p>
           <input type="hidden" name="opcao" value="login" />
    </form>
        <p>  <a href="${pageContext.request.contextPath}/CadastroUsuario.jsp">Cadastrar Usuário</a> </p>
         
    <c:if test="${not empty mensagem}">
        <p>${mensagem}</p>
    </c:if>
        
    <%-- Redireciona para o caminho fixo após 1.8 segundos --%>
    <c:if test="${sucessoLogin}">
        <script>
            setTimeout(function() {
                window.location.href = "/ConsultorioMariaFernandaMariane/menu2.jsp";
            }, 1800);
        </script>
    </c:if>
</body>
</html>