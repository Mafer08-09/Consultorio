<%-- 
    Document   : CadastroCidade
    Created on : 12 de mar de 2026, 14:34:34
    Author     : 16291070693
--%>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"/>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/cadastro.css"/>
<!DOCTYPE html>
<html>
    <head>
        <link rel="icon" type="image" href="img/favicon.png">
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Serviços</title>
    </head>

    <!--Inclusão de menu-->
    <%@include file="menu.jsp" %>
    <body>
        <!--Criação das caixas de identificação da cidade(cadastro)-->   
        <h1>Serviço</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador">
            <!--Opção escondida - IMPORTANTE: manter essa linha exatamente como no Funcionario-->
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codServico" value="${codServico}">

            <p><label>Nome Serviço: </label> <input type="text" required name="nomeServico" size="40" value="${nomeServico}"></p>
            <p><label>Descricao: </label> <input type="text" required name="descServico" size="150" value="${descServico}"></p>
            <p><label>Preco: </label> <input type="number" required step="0.01" name="precoServico" size="7" value="${precoServico}"></p>
            <div class="botoes">
                <input type="submit" value="Salvar" name="Salvar">
                <button type="submit" name="opcao" value="cancelar">Cancelar</button>
            </div>
        </form>
        <h2>${mensagem}</h2>
        <h2></h2>
        <div class="tabela-scroll">
        <table border="1">
            <c:if test="${not empty listaServico}">
                <tr>
                    <th>CODIGO</th><th>NOME SERVIÇO</th><th>DESC</th><th>PRECO</th><th>ALTERAR</th><th>EXCLUIR</th>
                </tr>
            </c:if>
            <c:forEach var="servico" items="${listaServico}">
                <tr>
                    <td>${servico.codServico}</td>
                    <td>${servico.nomeServico}</td>
                    <td>${servico.descServico}</td>
                    <td>${servico.precoServico}</td>
                    <td><form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar">
                            <input type="hidden" name="codServico" value="${servico.codServico}">
                            <input type="hidden" name="nomeServico" value="${servico.nomeServico}">
                            <input type="hidden" name="descServico" value="${servico.descServico}">
                            <input type="hidden" name="precoServico" value="${servico.precoServico}">
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td><form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir">
                            <input type="hidden" name="codServico" value="${servico.codServico}">
                            <input type="hidden" name="nomeServico" value="${servico.nomeServico}">
                            <input type="hidden" name="descServico" value="${servico.descServico}">
                            <input type="hidden" name="precoServico" value="${servico.precoServico}">
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
        </div>
    </body>
</html>