package cadastroee.servlets;

import cadastroee.controller.ProdutoFacadeLocal;
import cadastroee.model.Produto;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Front Controller do Procedimento 2.
 *
 * Recebe o parametro "acao" (listar, incluir, alterar, excluir,
 * formIncluir, formAlterar), executa a regra correspondente via EJB e
 * encaminha (forward) para o JSP de apresentacao adequado.
 *
 * Declarado no web.xml, portanto sem anotacao @WebServlet.
 */
public class ServletProdutoFC extends HttpServlet {

    @EJB
    ProdutoFacadeLocal facade;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1) Captura da acao; sem parametro assume "listar".
        String acao = request.getParameter("acao");
        if (acao == null || acao.isEmpty()) {
            acao = "listar";
        }

        // 2) Define o JSP de destino conforme a acao.
        String destino;
        if (acao.equals("formIncluir") || acao.equals("formAlterar")) {
            destino = "ProdutoDados.jsp";
        } else {
            destino = "ProdutoLista.jsp";
        }

        // 3) Trata cada acao.
        switch (acao) {

            case "formAlterar": {
                Integer id = Integer.valueOf(request.getParameter("id"));
                Produto produto = facade.find(id);
                request.setAttribute("produto", produto);
                break;
            }

            case "formIncluir": {
                // Apenas abre o formulario em branco (produto nulo).
                break;
            }

            case "incluir": {
                Produto produto = new Produto();
                preencher(produto, request);
                facade.create(produto);
                request.setAttribute("produtos", facade.findAll());
                break;
            }

            case "alterar": {
                Integer id = Integer.valueOf(request.getParameter("id"));
                Produto produto = facade.find(id);
                preencher(produto, request);
                facade.edit(produto);
                request.setAttribute("produtos", facade.findAll());
                break;
            }

            case "excluir": {
                Integer id = Integer.valueOf(request.getParameter("id"));
                Produto produto = facade.find(id);
                facade.remove(produto);
                request.setAttribute("produtos", facade.findAll());
                break;
            }

            case "listar":
            default: {
                request.setAttribute("produtos", facade.findAll());
                break;
            }
        }

        // 4) Encaminha para o JSP de destino.
        request.getRequestDispatcher(destino).forward(request, response);
    }

    /**
     * Preenche os campos da entidade com os valores vindos do request.
     */
    private void preencher(Produto produto, HttpServletRequest request) {
        produto.setNome(request.getParameter("nome"));

        String quantidade = request.getParameter("quantidade");
        if (quantidade != null && !quantidade.isEmpty()) {
            produto.setQuantidade(Integer.valueOf(quantidade));
        }

        String precoVenda = request.getParameter("precoVenda");
        if (precoVenda != null && !precoVenda.isEmpty()) {
            // Aceita virgula como separador decimal (entrada em pt-BR).
            produto.setPrecoVenda(Float.valueOf(precoVenda.replace(",", ".")));
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Front Controller para o cadastro de produtos";
    }
}
