<%-- 
    Document   : CadastroConsulta
    Created on : 2 de jul de 2026, 12:22:37
    Author     : 16291070693
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> <%-- Biblioteca jstl --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/cadastro.css"/>
<!DOCTYPE html>
<html>
    <head>
         <link rel="icon" type="image" href="img/favicon.png">
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Consultas</title>
    </head>

    <!--Inclusão de menu-->
    <%@include file="menu.jsp" %>
    <body>
        <!--Criação das caixas de identificação da cidade(cadastro)-->   
        <h1>Consulta</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ConsultaControlador">
            <!--Opção escondida-->
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codConsulta" value="${codConsulta}">
            <p><label>Hora Consulta: </label> <input type="text" required name="horaConsulta" size="40" value="${horaConsulta}"></p>
            <p><label>Convenio: </label> <input type="text" required name="convenio" size="150" value="${convenio}"></p>
            <p><label>Data Consulta: </label> <input type="date" required name="dataConsulta" size="150" value="${dataConsulta}"></p>
            <p><label>Cliente:</label> 
                <select name="codCliente">
                    <c:forEach var="cliente" items="${listaCliente}">
                        <c:choose>
                            <c:when test="${cliente.codCliente eq codCliente}">
                                <option selected value="${cliente.codCliente }">${cliente.nomeCliente}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${cliente.codCliente}">${cliente.nomeCliente}</option>
                            </c:otherwise>
                        </c:choose>

                    </c:forEach>
                </select>
            </p>
            <div class="botoes">
                <input type="submit" value="Salvar" name="Salvar">
                <button type="submit" name="opcao" value="cancelar">Cancelar</button>
            </div>
        </form>
        <h2>${mensagem}</h2>
        <div class="tabela-scroll">
        <table border="1">
            <c:if test="${not empty listaConsulta}">

               <th>CODIGO</th> <th>HORACONSULTA</th><th>CONVENIO</th><th>DATACONSULTA</th><th>CLIENTE</th><th>ALTERAR</th><th>EXCLUIR</th></tr>
                </c:if>
                <c:forEach var="consulta" items="${listaConsulta}">
            <tr>
                <td>${consulta.codConsulta}</td>
                <td>${consulta.horaConsulta}</td>
                <td>${consulta.convenio}</td>
                <td>${consulta.dataConsulta}</td>
                <td>${consulta.cliente.nomeCliente}</td>
                <td><form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ConsultaControlador">
                        <input type="hidden" name="opcao" value="enviarAlterar">
                        <input type="hidden" name="codConsulta" value="${consulta.codConsulta}">
                        <input type="hidden" name="horaConsulta" value="${consulta.horaConsulta}">
                        <input type="hidden" name="convenio" value="${consulta.convenio}">
                        <input type="hidden" name="dataConsulta" value="${consulta.dataConsulta}">
                        <input type="hidden" name="codCliente" value="${consulta.cliente.codCliente}">

                        <button type="submit">Alterar</button>
                    </form>
                </td>
                <td><form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ConsultaControlador">
                        <input type="hidden" name="opcao" value="enviarExcluir">
                        <input type="hidden" name="codConsulta" value="${consulta.codConsulta}">
                        <input type="hidden" name="horaConsulta" value="${consulta.horaConsulta}">
                        <input type="hidden" name="convenio" value="${consulta.convenio}">
                        <input type="hidden" name="dataConsulta" value="${consulta.dataConsulta}">
                        <input type="hidden" name="codCliente" value="${consulta.cliente.codCliente}">
                        <button type="submit">Excluir</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
        </div>
</body>
</html>