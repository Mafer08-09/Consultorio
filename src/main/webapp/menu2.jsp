<%@page contentType="text/html" pageEncoding="UTF-8"%>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">


<head>
    <link rel="icon" type="image/png" href="img/favicon.png">
    <meta charset="UTF-8">
    <title>Menu</title>
    <!-- CSS da página -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/menu2.css">

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="menu2">


    <div class="container py-5">

        <h3 class="subtitulo text-center">
            Acesse uma opção
        </h3>


        <div class="row g-4 mt-4 justify-content-center">

            <div class="col-lg-3 col-md-3 col-sm-6">
                <a href="${pageContext.request.contextPath}/home.jsp" class="caixa">
                    <img src="img/home.png" alt="Home">
                    <span>HOME</span>
                </a>
            </div>    

            <div class="col-lg-3 col-md-3 col-sm-6">
                <a href="${pageContext.request.contextPath}/login.jsp" class="caixa">
                    <img src="img/home.png" alt="Home">
                    <span>LOGIN</span>
                </a>
            </div>    

            <div class="col-lg-3 col-md-3 col-sm-6">
                <a href="${pageContext.request.contextPath}${URL_BASE}/LoginControlador?opcao=cancelar" class="caixa">
                    <img src="img/home.png" alt="Home">
                    <span>LOGOUT</span>
                </a>
            </div>    

            <div class="col-lg-3 col-md-3 col-sm-6">
                <a href="${pageContext.request.contextPath}${URL_BASE}/CargoControlador?opcao=cancelar" class="caixa">
                    <img src="img/cargo.png" alt="Cargo">
                    <span>CARGO</span>
                </a>
            </div>


            <div class="col-lg-3 col-md-3 col-sm-6">
                <a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar" class="caixa">
                    <img src="img/cliente.png" alt="Cliente">
                    <span>CLIENTE</span>
                </a>
            </div>


            <div class="col-lg-3 col-md-3 col-sm-6">
                <a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador?opcao=cancelar" class="caixa">
                    <img src="img/produto.png" alt="Produto">
                    <span>PRODUTO</span>
                </a>
            </div>


            <div class="col-lg-3 col-md-3 col-sm-6">
                <a href="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador?opcao=cancelar" class="caixa">
                    <img src="img/servico.png" alt="Serviço">
                    <span>SERVIÇO</span>
                </a>
            </div>


            <div class="col-lg-3 col-md-3 col-sm-6">
                <a href="${pageContext.request.contextPath}${URL_BASE}/ConsultaControlador?opcao=cancelar" class="caixa">
                    <img src="img/consulta.png" alt="Consulta">
                    <span>CONSULTA</span>
                </a>
            </div>


            <div class="col-lg-3 col-md-3 col-sm-6">
                <a href="${pageContext.request.contextPath}${URL_BASE}/AvaliacaoFisicaControlador?opcao=cancelar" class="caixa">
                    <img src="img/avaliacao.png" alt="Avaliação">
                    <span>AVALIAÇÃO FÍSICA</span>
                </a>
            </div>

            <div class="col-lg-3 col-md-3 col-sm-6">
                <a href="${pageContext.request.contextPath}/menuRelatorios.jsp" class="caixa">
                    <img src="img/relatorio.png" alt="Relatórios">
                    <span>RELATÓRIOS</span>
                </a>
            </div>    

        </div>

    </div>

    <a href="${pageContext.request.contextPath}/index.jsp" class="voltar">←</a>

</body>