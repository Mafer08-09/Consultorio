<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

    <link rel="icon" type="image/png" href="img/favicon.png">

    <meta charset="UTF-8">

    <title>Home</title>

    <!-- CSS da página -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css">

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>


<!-- Inclusão do menu -->
<%@include file="menu.jsp" %>
<body>
<section class="banner-titulo">
    <h1>
        Consultório Maison Santé
    </h1>
    <div class="linha-verde"></div>
</section>
<p id="text1">
    A Maison Santé é um espaço completo de cuidado e bem-estar, fundada no ano de 2006,
    que une estética avançada e nutrição especializada, oferecendo serviços como consultas,
    avaliações e drenagens, além da venda de produtos voltados para a saúde nutricional.
    Nosso principal objetivo é cuidar de você por inteiro, unindo a beleza exterior com a
    saúde de dentro para fora. Elevando sua autoestima, renovando sua energia e devolvendo
    seu brilho.
</p>
<!-- CARROSSEL DE SERVIÇOS -->
<div id="carouselServicos" class="carousel slide container mt-5" data-bs-ride="carousel">
    <!-- Indicadores -->
    <div class="carousel-indicators">
        <button type="button" data-bs-target="#carouselServicos" data-bs-slide-to="0" class="active"></button>
        <button type="button" data-bs-target="#carouselServicos" data-bs-slide-to="1"></button>
        <button type="button" data-bs-target="#carouselServicos" data-bs-slide-to="2"></button>
        <button type="button" data-bs-target="#carouselServicos" data-bs-slide-to="3"></button>
    </div>
    <div class="carousel-inner">
        <!-- CARD 1 -->
        <div class="carousel-item active">
            <div class="card-servico">
                <img src="img/imagem1.jpg" alt="Consulta">
                <div class="descricao-card">
                    <h3>Consultas e Avaliações</h3>
                    <p> Análise detalhada para entender as suas necessidades reais.</p>
                </div>
            </div>
        </div>
        <!-- CARD 2 -->
        <div class="carousel-item">
            <div class="card-servico">
                <img src="img/imagem2.jpg" alt="Acompanhamento">
                <div class="descricao-card">
                    <h3>Acompanhamento Personalizado</h3>
                    <p>Planos focados nos seus objetivos de saúde e estética.</p>
                </div>
            </div>
        </div>
        <!-- CARD 3 -->
        <div class="carousel-item">
            <div class="card-servico">
                <img src="img/imagem3.jpg" alt="Drenagem">
                <div class="descricao-card">
                    <h3>Drenagens</h3>
                    <p>Técnicas corporais para aliviar o inchaço e trazer leveza.</p>
                </div>
            </div>
        </div>
        <!-- CARD 4 -->
        <div class="carousel-item">
            <div class="card-servico">
                <img src="img/imagem4.jpg" alt="Nutrição">
                <div class="descricao-card">
                    <h3>Produtos de Nutrição</h3>
                    <p>Itens selecionados para complementar sua rotina saudável.</p>
                </div>
            </div>
        </div>
    </div>

    <!-- Botão voltar -->
    <button class="carousel-control-prev"
            type="button"
            data-bs-target="#carouselServicos"
            data-bs-slide="prev">
        <span class="carousel-control-prev-icon"></span>
    </button>
    <!-- Botão avançar -->
    <button class="carousel-control-next"
            type="button"
            data-bs-target="#carouselServicos"
            data-bs-slide="next">
        <span class="carousel-control-next-icon"></span>
    </button>
    
    <a href="${pageContext.request.contextPath}/menu2.jsp"
   class="botao-menu">
    ☰ Acessar Menu
</a>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>