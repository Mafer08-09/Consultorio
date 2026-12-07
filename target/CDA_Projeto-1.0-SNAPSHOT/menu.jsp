<!--Conectando ao css - Comentario: Ctrl+Shift+C -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"/>

<div class="n1">
    <nav>
        <ul >
            <li><a href="${pageContext.request.contextPath}/home.jsp">HOME</a></li>
            <li><a href="${pageContext.request.contextPath}/menu2.jsp">MENU</a></li>
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/CargoControlador?opcao=cancelar">CARGO</a></li>
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar">CLIENTE</a></li>
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador?opcao=cancelar">PRODUTO</a></li>
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador?opcao=cancelar">SERVIÇO</a></li>
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/ConsultaControlador?opcao=cancelar">CONSULTA</a></li>
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/AvaliacaoFisicaControlador?opcao=cancelar">AVALIAÇÃO FÍSICA</a></li>
            <li><a href="${pageContext.request.contextPath}/login.jsp">LOGIN</a></li>
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/LoginControlador?opcao=cancelar">LOGOUT</a></li>
        </ul>

    </nav>
</div>

