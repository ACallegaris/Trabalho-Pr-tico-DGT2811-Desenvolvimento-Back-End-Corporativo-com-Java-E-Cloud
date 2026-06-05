<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="pt-br">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Cadastro de Produto</title>
        <!-- Bootstrap via CDN (Procedimento 3) -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </head>
    <body class="container">

        <%-- Define a acao: alterar (entidade presente) ou incluir (entidade nula) --%>
        <c:set var="acao" value="incluir"/>
        <c:if test="${produto != null}">
            <c:set var="acao" value="alterar"/>
        </c:if>

        <h1 class="my-4">
            <c:choose>
                <c:when test="${acao == 'alterar'}">Alterar Produto</c:when>
                <c:otherwise>Novo Produto</c:otherwise>
            </c:choose>
        </h1>

        <form action="ServletProdutoFC" method="post" class="form">

            <!-- Campo oculto com a acao -->
            <input type="hidden" name="acao" value="${acao}">

            <!-- Campo oculto com o id, apenas na alteracao -->
            <c:if test="${acao == 'alterar'}">
                <input type="hidden" name="id" value="${produto.id}">
            </c:if>

            <div class="mb-3">
                <label class="form-label">Nome</label>
                <input type="text" name="nome" class="form-control"
                       value="${produto.nome}" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Quantidade</label>
                <input type="number" name="quantidade" class="form-control"
                       value="${produto.quantidade}" min="0" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Preço de Venda</label>
                <input type="number" step="0.01" name="precoVenda" class="form-control"
                       value="${produto.precoVenda}" min="0" required>
            </div>

            <button type="submit" class="btn btn-primary">
                <c:choose>
                    <c:when test="${acao == 'alterar'}">Alterar</c:when>
                    <c:otherwise>Incluir</c:otherwise>
                </c:choose>
            </button>

            <a href="ServletProdutoFC?acao=listar" class="btn btn-secondary">Cancelar</a>

        </form>

    </body>
</html>
