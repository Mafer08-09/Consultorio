
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Relatórios</title>

    <link rel="icon" type="image/png" href="img/favicon.png">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/menu2.css">
</head>

<body class="menu2">

<div class="container py-5">

    <h3 class="subtitulo text-center">
        Relatórios do Sistema
    </h3>

    <p class="text-center mt-3">
        Escolha o relatório que deseja visualizar ou exportar.
    </p>

    <div class="row g-4 mt-4 justify-content-center">

        <!-- RELATÓRIO DE FUNCIONÁRIOS -->
        <div class="col-lg-3 col-md-3 col-sm-6">
            <a href="${pageContext.request.contextPath}${URL_BASE}/RelatorioFuncionarioControlador"
               class="caixa">
                <img src="img/funcionario.png" alt="Funcionários">
                <span>FUNCIONÁRIOS</span>
            </a>
        </div>

        <!-- RELATÓRIO DE CARGOS -->
        <div class="col-lg-3 col-md-3 col-sm-6">
            <a href="${pageContext.request.contextPath}${URL_BASE}/RelatorioCargoControlador"
               class="caixa">
                <img src="img/cargo.png" alt="Cargos">
                <span>CARGOS</span>
            </a>
        </div>

        <!-- RELATÓRIO DE CLIENTES -->
        <div class="col-lg-3 col-md-3 col-sm-6">
            <a href="${pageContext.request.contextPath}${URL_BASE}/RelatorioClienteControlador"
               class="caixa">
                <img src="img/cliente.png" alt="Clientes">
                <span>CLIENTES</span>
            </a>
        </div>

        <!-- RELATÓRIO DE SERVIÇOS -->
        <div class="col-lg-3 col-md-3 col-sm-6">
            <a href="${pageContext.request.contextPath}${URL_BASE}/RelatorioServicoControlador"
               class="caixa">
                <img src="img/servico.png" alt="Serviços">
                <span>SERVIÇOS</span>
            </a>
        </div>

        <!-- RELATÓRIO DE PRODUTOS -->
        <div class="col-lg-3 col-md-3 col-sm-6">
            <a href="${pageContext.request.contextPath}${URL_BASE}/RelatorioConsultaControlador"
               class="caixa">
                <img src="img/funcionarioImg" alt="Consultas">
                <span>CONSULTAS</span>
            </a>
        </div>

    </div>

</div>

<a href="${pageContext.request.contextPath}/index.jsp" class="voltar">←</a>

</body>
</html>
