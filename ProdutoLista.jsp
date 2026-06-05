<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="pt-br">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Lista de Produtos</title>
        <!-- Bootstrap via CDN (Procedimento 3) -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </head>
    <body class="container">

        <h1 class="my-4">Produtos</h1>

        <!-- Link para abertura do formulario de inclusao -->
        <a href="ServletProdutoFC?acao=formIncluir" class="btn btn-primary m-2">Novo Produto</a>

        <table class="table table-striped">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Nome</th>
                    <th>Quantidade</th>
                    <th>Preço</th>
                    <th>Ações</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="p" items="${produtos}">
                    <tr>
                        <td>${p.id}</td>
                        <td>${p.nome}</td>
                        <td>${p.quantidade}</td>
                        <td>
                            <fmt:formatNumber value="${p.precoVenda}" type="currency"
                                              currencySymbol="R$ "/>
                        </td>
                        <td>
                            <a href="ServletProdutoFC?acao=formAlterar&id=${p.id}"
                               class="btn btn-primary btn-sm">Alterar</a>
                            <a href="ServletProdutoFC?acao=excluir&id=${p.id}"
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('Confirma a exclusão do produto?');">Excluir</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

    </body>
</html>
