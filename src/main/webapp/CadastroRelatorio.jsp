<%-- 
    Document   : CadastroCidade
    Created on : 12 de mar de 2026, 14:34:34
    Author     : 16291070693
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/cadastro.css"/>
<!DOCTYPE html>
<html>
  <head>
       <link rel="icon" type="image" href="img/favicon.png">
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Relatorio</title>
    </head>
    
    <!--Inclusão de menu-->
    <%@include file="menu.jsp" %>
    <body>
     <!--Criação das caixas de identificação da cidade(cadastro)-->   
        <h1>Relatório</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/RelatorioControlador">
            <!--Opção escondida-->
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codRelatorio" value="${codRelatorio}">
          
           
            <p><label>Descricao: </label> <input type="text" required name="descRelatorio" size="150" value="${descRelatorio}"></p>
            <div class="botoes">
                <input type="submit" value="Salvar" name="Salvar">
                <button type="submit" name="opcao" value="cancelar">Cancelar</button>
            </div>
        </form>
            <h2>${mensagem}</h2>
            <div class="tabela-scroll">
            <table border="1">
                <c:if test="${not empty listaRelatorio}">
                    
                <tr><th>CODIGO</th><th>DESCRIÇÃO</th><th>ALTERAR</th><th>EXCLUIR</th></tr>
                </c:if>
                     <c:forEach var="Relatorio" items="${listaRelatorio}">
                    <tr>
                     <td>${Relatorio.codRelatorio}</td>
                    <td>${Relatorio.descRelatorio}</td>
                    <td><form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/RelatorioControlador">
                    <input type="hidden" name="opcao" value="enviarAlterar">
                    <input type="hidden" name="codRelatorio" value="${Relatorio.codRelatorio}">
                    <input type="hidden" name="descRelatorio" value="${Relatorio.descRelatorio}">
                    <button type="submit">Alterar</button>
                    </form>
                    </td>
                     <td><form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/RelatorioControlador">
                    <input type="hidden" name="opcao" value="enviarExcluir">
                     <input type="hidden" name="codRelatorio" value="${Relatorio.codRelatorio}">
                    <input type="hidden" name="descRelatorio" value="${Relatorio.descRelatorio}">
                    <button type="submit">Excluir</button>
                    </form>
                    </td>
                    </tr>
                     </c:forEach>
            </table>
            </div>
    </body>
</html>
