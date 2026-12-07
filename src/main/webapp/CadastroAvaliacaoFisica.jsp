<%-- 
    Document   : CadastroAvaliacaoFisica
    Created on : 2 de jul de 2026, 12:19:13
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
        <title>Cadastro de Avaliações Físicas</title>
    </head>
    
    <!--Inclusão de menu-->
    <%@include file="menu.jsp" %>
    <body>
        
        <!--Criação das caixas de identificação da cidade(cadastro)-->   
        <h1>Avaliação Física</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AvaliacaoFisicaControlador">
            <!--Opção escondida-->
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codAvaliacaoFisica" value="${codAvaliacaoFisica}">
          
            <p><label>Nome do Paciente: </label> <input type="text" required name="nomePaciente" size="40" value="${nomePaciente}"></p>
            <p><label>Peso: </label> <input type="number" required step="0.01" name="pesoPaciente" value="${pesoPaciente}" size="15"></p>
            <p><label>Altura: </label> <input type="number" required step="0.01" name="alturaPaciente" value="${alturaPaciente}" size="15"></p>
            <p><label>Imc: </label> <input type="number" required step="0.01" name="imcPaciente" value="${imcPaciente}" size="15"></p>
            <p><label>Histórico: </label> <input type="text" required name="historicoPaciente" value="${historicoPaciente}" size="150"></p>
            <p><label>Atividades Desenvolvidas: </label> <input type="text" required name="atividadeDesPaciente" value="${atividadeDesPaciente}" size="150"></p>
            <p><label>Cliente:</label>
                <select name="clienteAvaliacaoFisica">
                    <c:forEach var="cliente" items="${listaCliente}">
                        <c:choose>
                            <c:when test="${cliente.codCliente eq clienteAvaliacaoFisica}">
                                <option selected value="${cliente.codCliente}">${cliente.nomeCliente}</option>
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
                <c:if test="${not empty listaAvaliacaoFisica}">
                <tr><th>CÓDIGO</th><th>NOME PACIENTE</th><th>PESO</th><th>ALTURA</th><th>IMC</th>
                    <th>HISTÓRICO</th><th>ATIVIDADES DESENVOLVIDAS</th><th>CLIENTE</th><th>ALTERAR</th><th>EXCLUIR</th></tr>
                </c:if>       
                
                <c:forEach var="avaliacaoFisica" items="${listaAvaliacaoFisica}">
                    <tr>
                        <!<!-- Esse campo vem do avaliacaoFisica.java -->
                        <td>${avaliacaoFisica.codAvaliacaoFisica}</td>
                        <td>${avaliacaoFisica.nomePaciente}</td>
                        <td>${avaliacaoFisica.pesoPaciente}</td>
                        <td>${avaliacaoFisica.alturaPaciente}</td>
                        <td>${avaliacaoFisica.imcPaciente}</td>
                        <td>${avaliacaoFisica.historicoPaciente}</td>
                        <td>${avaliacaoFisica.atividadeDesPaciente}</td>
                        <td>${avaliacaoFisica.cliente.nomeCliente}</td>
                        
                        <td> 
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AvaliacaoFisicaControlador">
                                <input type="hidden" name="opcao" value="enviarAlterar">
                                <input type="hidden" name="codAvaliacaoFisica" value="${avaliacaoFisica.codAvaliacaoFisica}">
                                <input type="hidden" name="nomePaciente" value="${avaliacaoFisica.nomePaciente}">
                                <input type="hidden" name="pesoPaciente" value="${avaliacaoFisica.pesoPaciente}">
                                <input type="hidden" name="alturaPaciente" value="${avaliacaoFisica.alturaPaciente}">
                                <input type="hidden" name="imcPaciente" value="${avaliacaoFisica.imcPaciente}">
                                <input type="hidden" name="historicoPaciente" value="${avaliacaoFisica.historicoPaciente}">
                                <input type="hidden" name="atividadeDesPaciente" value="${avaliacaoFisica.atividadeDesPaciente}">
                                <input type="hidden" name="clienteAvaliacaoFisica" value="${avaliacaoFisica.cliente.codCliente}">
                                <button type="submit">Alterar</button>
                            </form>
                        </td>
                        
                        <td> 
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AvaliacaoFisicaControlador">
                                <input type="hidden" name="opcao" value="enviarExcluir">
                                <input type="hidden" name="codAvaliacaoFisica" value="${avaliacaoFisica.codAvaliacaoFisica}">
                                <input type="hidden" name="nomePaciente" value="${avaliacaoFisica.nomePaciente}">
                                <input type="hidden" name="pesoPaciente" value="${avaliacaoFisica.pesoPaciente}">
                                <input type="hidden" name="alturaPaciente" value="${avaliacaoFisica.alturaPaciente}">
                                <input type="hidden" name="imcPaciente" value="${avaliacaoFisica.imcPaciente}">
                                <input type="hidden" name="historicoPaciente" value="${avaliacaoFisica.historicoPaciente}">
                                <input type="hidden" name="atividadeDesPaciente" value="${avaliacaoFisica.atividadeDesPaciente}">
                                <input type="hidden" name="clienteAvaliacaoFisica" value="${avaliacaoFisica.cliente.codCliente}">
                                <button type="submit">Excluir</button>
                            </form>
                        </td>
                    </tr>
      
                </c:forEach>
            </table>
            </div>
    </body>
</html>
