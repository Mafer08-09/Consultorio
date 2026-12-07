<%-- 
    Document   : CadastroCliente
    Created on : 12 de mar de 2026, 14:34:42
    Author     : 15644256650
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/cadastro.css"/>
<!DOCTYPE html>
<html>
     <head>
        <link rel="icon" type="image/png" href="img/favicon.png">
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Clientes</title>
    </head>
    
    <!--Inclusão de menu-->
    <%@include file="menu.jsp" %>
    <body>
     <!--Criação das caixas de identificação da Cliente(cadastro)-->   
        <h1>Cliente</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
            <!--Opção escondida-->
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codCliente" value="${codCliente}">
          
            <p><label>Cliente: </label> <input type="text" required name="nomeCliente" size="40" value="${nomeCliente}"></p>
            <p><label>CPF: </label> <input type="text" required name="cpfCliente" size="30" required="" value="${cpfCliente}"></p>
            <p><label>Telefone: </label> <input type="text" required name="telefoneCliente" size="20" value="${telefoneCliente}"></p>
            <p><label>Endereço: </label> <input type="text" required name="enderecoCliente" size="150" value="${enderecoCliente}"></p>
            <div class="botoes">
                <input type="submit" value="Salvar" name="Salvar">
                <button type="submit" name="opcao" value="cancelar">Cancelar</button>
            </div>
        </form>
            <h2>${mensagem}</h2>
            <div class="tabela-scroll">
            <table border="1">
                <c:if test="${not empty listaCliente}">
                    <tr><th>Código</th><th>Cliente</th><th>Cpf</th><th>Telefone</th><th>Endereço</th><th>ALTERAR</th><th>EXCLUIR</th></tr>
                </c:if>       
                
                <c:forEach var="Cliente" items="${listaCliente}">
                    <tr>
                        <td>${Cliente.codCliente}</td>
                        <td>${Cliente.nomeCliente}</td>
                        <td>${Cliente.cpfCliente}</td>
                        <td>${Cliente.telefoneCliente}</td>
                        <td>${Cliente.enderecoCliente}</td>
                        
                        <td> 
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                                <input type="hidden" name="opcao" value="enviarAlterar">
                                <input type="hidden" name="codCliente" value="${Cliente.codCliente}">
                                <input type="hidden" name="nomeCliente" value="${Cliente.nomeCliente}">
                                <input type="hidden" name="cpfCliente" value="${Cliente.cpfCliente}">
                                <input type="hidden" name="telefoneCliente" value="${Cliente.telefoneCliente}">
                                <input type="hidden" name="enderecoCliente" value="${Cliente.enderecoCliente}">
                                <button type="submit">Alterar</button>
                            </form>
                        </td>
                        
                        <td> 
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                                <input type="hidden" name="opcao" value="enviarExcluir">
                                <input type="hidden" name="codCliente" value="${Cliente.codCliente}">
                                <input type="hidden" name="nomeCliente" value="${Cliente.nomeCliente}">
                                <input type="hidden" name="cpfCliente" value="${Cliente.cpfCliente}">
                                <input type="hidden" name="telefoneCliente" value="${Cliente.telefoneCliente}">
                                <input type="hidden" name="enderecoCliente" value="${Cliente.enderecoCliente}">
                                <button type="submit">Excluir</button>
                            </form>
                        </td>
                    </tr>
      
                </c:forEach>
            </table>
            </div>
    </body>

</html>
