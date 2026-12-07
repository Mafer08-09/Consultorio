<%-- 
    Document   : CadastroProduto
    Created on : 9 de abr de 2026, 14:50:22
    Author     : 15644256650
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/cadastro.css"/>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Produtos</title>
    </head>
    
    <!--Inclusão de menu-->
    <body>
         <%@include file="menu.jsp" %>
     <!--Criação das caixas de identificação do produto(cadastro)-->   
        <h1>Produto</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
            <!--Opção escondida-->
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codigoProduto" value="${codigoProduto}">
          
            <p><label>Produto: </label> <input type="text" required name="nomeProduto" size="40" value="${nomeProduto}"></p>
            <p><label>Valor Compra: </label> <input type="number" required step="0.01" name="valorCompra" size="7" value="${valorCompra}"></p>
            <p><label>Valor Venda: </label> <input type="number" required step="0.01" name="valorVenda" size="7" value="${valorVenda}"></p>
            <p><label>Quantidade em Estoque: </label> <input type="number" required name="quantidadeEstoque" size="5" value="${quantidadeEstoque}"></p>
            <div class="botoes">
                <input type="submit" value="Salvar" name="Salvar">
                <button type="submit" name="opcao" value="cancelar">Cancelar</button>
            </div>
        </form>
            <h2>${mensagem}</h2>
            <div class="tabela-scroll">
            <table border="1">
                <c:if test="${not empty listaProduto}">
                    <tr><th>CÓDIGO</th><th>PRODUTO</th><th>VALOR COMPRA</th><th>VALOR VENDA</th><th>QUANTIDADE ESTOQUE</th><th>ALTERAR</th><th>EXCLUIR</th></tr>
                </c:if>       
                
                <c:forEach var="produto" items="${listaProduto}">
                    <tr>
                        <td>${produto.codigoProduto}</td>
                        <td>${produto.nomeProduto}</td>
                        <td>${produto.valorCompra}</td>
                        <td>${produto.valorVenda}</td>
                        <td>${produto.quantidadeEstoque}</td>

                        
                        <td> 
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                                <input type="hidden" name="opcao" value="enviarAlterar">
                                <input type="hidden" name="codigoProduto" value="${produto.codigoProduto}">
                                <input type="hidden" name="nomeProduto" value="${produto.nomeProduto}">
                                <input type="hidden" name="valorCompra" value="${produto.valorCompra}">
                                <input type="hidden" name="valorVenda" value="${produto.valorVenda}">
                                <input type="hidden" name="quantidadeEstoque" value="${produto.quantidadeEstoque}">
                                <button type="submit">Alterar</button>
                            </form>
                        </td>
                        
                        <td> 
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                                <input type="hidden" name="opcao" value="enviarExcluir">
                                 <input type="hidden" name="codigoProduto" value="${produto.codigoProduto}">
                                <input type="hidden" name="nomeProduto" value="${produto.nomeProduto}">
                                <input type="hidden" name="valorCompra" value="${produto.valorCompra}">
                                <input type="hidden" name="valorVenda" value="${produto.valorVenda}">
                                <input type="hidden" name="quantidadeEstoque" value="${produto.quantidadeEstoque}">
                                <button type="submit">Excluir</button>
                            </form>
                        </td>
                    </tr>
      
                </c:forEach>
            </table>
            </div>
    </body>
</html>

