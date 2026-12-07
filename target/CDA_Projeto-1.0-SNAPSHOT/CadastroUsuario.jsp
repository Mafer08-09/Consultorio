<%-- 
    Document   : CadastroUsuario
    Created on : 21 de set de 2026, 14:01:29
    Author     : 15644256650
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %> 
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cadastro de Usuários</title>
    <!-- CSS do Cadastro -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/cadastro_usuario.css">
</head>
<body>

    <%-- Menu Superior --%>
    <%@ include file="menu.jsp" %>

    <%-- Título Centralizado em destaque --%>
    <h1>CADASTRO DE USUÁRIOS</h1>

    <%-- Form no estilo Card --%>
    <form id="cadastroForm" name="cadastro" method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
        <p>
            <label>Username:</label>
            <input type="text" name="username" required>
        </p>
        <p>
            <label>Password:</label>
            <input type="password" name="password" required>
        </p>
        <p>
            <label>Email:</label>
            <input type="email" name="email" required>
        </p>
        
        <div class="botoes">
            <input type="submit" value="Salvar">
            <a href="${pageContext.request.contextPath}/login.jsp" class="btn-cancelar">Cancelar</a>
        </div>
        
        <input type="hidden" name="opcao" value="cadastrar" />
    </form>

    <c:if test="${not empty mensagem}">
        <p style="text-align: center; color: #35453b; font-weight: bold;">${mensagem}</p>
    </c:if>
        
     <c:if test="${not empty mensagem}">
    <div class="mensagem-alerta">
        ${mensagem}
    </div>
    </c:if>

</body>
</html>