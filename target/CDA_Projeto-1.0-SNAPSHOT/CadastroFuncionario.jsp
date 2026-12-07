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
        <title>Cadastro de Funcionários</title>
    </head>

    <!--Inclusão de menu-->
    <%@include file="menu.jsp" %>
    <body>
        <!--Criação das caixas de identificação da cidade(cadastro)-->   
        <h1>Funcionário</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <!--Opção escondida-->
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codFun" value="${codFun}">

            <p><label>Funcionario: </label> <input type="text" required name="nomeFun" size="40" value="${nomeFun}"></p>
            <p><label>Telefone: </label> <input type="text" required name="telefoneFun" size="150" value="${telefoneFun}"></p>
            <p><label>CPF: </label> <input type="text" required name="cpfFun" size="150" value="${cpfFun}"></p>
            <p><label>Endereco: </label> <input type="text" required name="enderecoFun" size="150" value="${enderecoFun}"></p>
            <p><label>Data nascimento: </label> <input type="date" required name="dataNascimentoFun" size="50" value="${dataNascimentoFun}"></p>

            <div class="botoes">
                <input type="submit" value="Salvar" name="Salvar">
                <button type="submit" name="opcao" value="cancelar">Cancelar</button>
            </div>
        </form>
        
        <h2>${mensagem}</h2>
        <div class="tabela-scroll">
        <table border="1">
            <c:if test="${not empty listaFuncionario}">

                <tr><th>CODIGO</th><th>FUNCIONARIO</th><th>TELEFONE</th><th>CPF</th><th>ENDERECO</th><th>DATANASCIMENTO</th><th>ALTERAR</th><th>EXCLUIR</th></tr>
                    </c:if>
                    <c:forEach var="funcionario" items="${listaFuncionario}">
                <tr>
                    <td>${funcionario.codFun}</td>
                    <td>${funcionario.nomeFun}</td>
                    <td>${funcionario.telefoneFun}</td>
                    <td>${funcionario.cpfFun}</td>
                    <td>${funcionario.enderecoFun}</td>
                    <td>${funcionario.dataNascimentoFun}</td>
                    <td><form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar">
                            <input type="hidden" name="codFun" value="${funcionario.codFun}">
                            <input type="hidden" name="nomeFun" value="${funcionario.nomeFun}">
                            <input type="hidden" name="telefoneFun" value="${funcionario.telefoneFun}">
                            <input type="hidden" name="cpfFun" value="${funcionario.cpfFun}">
                            <input type="hidden" name="enderecoFun" value="${funcionario.enderecoFun}">
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td><form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir">
                            <input type="hidden" name="codFun" value="${funcionario.codFun}">
                            <input type="hidden" name="nomeFun" value="${funcionario.nomeFun}">
                            <input type="hidden" name="telefoneFun" value="${funcionario.telefoneFun}">
                            <input type="hidden" name="cpfFun" value="${funcionario.cpfFun}">
                            <input type="hidden" name="enderecoFun" value="${funcionario.enderecoFun}">


                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
        </div>
    </body>
</html>
