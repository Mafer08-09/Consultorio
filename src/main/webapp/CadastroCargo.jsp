<%-- 
    Document   : CadastroCargo
    Created on : 23 de abr de 2026, 14:06:40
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
        <title>Cadastro de Cargos</title>
    </head>
    
    <!--Inclusão de menu-->
    <%@include file="menu.jsp" %>
    <body>
     <!--Criação das caixas de identificação da cargo(cadastro)-->   
        <h1>Cargo</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">
            <!--Opção escondida-->
            <input type="hidden" name="opcao" value="${opcao}">
             <input type="hidden" name="codigoCargo" value="${codigoCargo}">
          
            <p><label>Cargo: </label> <input required type="text" name="nomeCargo" size="40" value="${nomeCargo}"></p>
            <p><label>Descricao: </label> <input type="text" required name="descricaoCargo" size="150" value="${descCargo}"></p>
            <p><label>Carga Horária: </label> <input type="number" required name="cargaHorariaCargo" size="7" value="${cargaHorCargo}"></p>
             <div class="botoes">
                <input type="submit" value="Salvar" name="Salvar">
                <button type="submit" name="opcao" value="cancelar">Cancelar</button>
            </div>
        </form>
            <h2>${mensagem}</h2>
            <div class="tabela-scroll">
            <table border="1">
                <c:if test="${not empty listaCargo}">
                <tr><th>CÓDIGO</th><th>CARGO</th><th>DESCRICAO</th><th>CARGAHORARIA</th><th>ALTERAR</th><th>EXCLUIR</th></tr>
                </c:if>       
                
                <c:forEach var="cargo" items="${listaCargo}">
                    <tr>
                        <td>${cargo.codCargo}</td>
                        <td>${cargo.nomeCargo}</td>
                        <td>${cargo.descCargo}</td>
                        <td>${cargo.cargaHorCargo}</td>
                        
                        <td> 
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">
                                <input type="hidden" name="opcao" value="enviarAlterar">
                                <input type="hidden" name="codigoCargo" value="${cargo.codCargo}">
                                <input type="hidden" name="nomeCargo" value="${cargo.nomeCargo}">
                                <input type="hidden" name="descricaoCargo" value="${cargo.descCargo}">
                                 <input type="hidden" name="cargaHorariaCargo" value="${cargo.cargaHorCargo}">
                                <button type="submit">Alterar</button>
                            </form>
                        </td>
                        
                        <td> 
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">
                                <input type="hidden" name="opcao" value="enviarExcluir">
                                <input type="hidden" name="codigoCargo" value="${cargo.codCargo}">
                                <input type="hidden" name="nomeCargo" value="${cargo.nomeCargo}">
                                <input type="hidden" name="descricaoCargo" value="${cargo.descCargo}">
                                <input type="hidden" name="cargaHorariaCargo" value="${cargo.cargaHorCargo}">
                                <button type="submit">Excluir</button>
                            </form>
                        </td>
                    </tr>
      
                </c:forEach>
            </table>
            </div>
    </body>
</html>