package cadastroee.servlets;

import cadastroee.controller.ProdutoFacadeLocal;
import cadastroee.model.Produto;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * Servlet de teste do Procedimento 1.
 *
 * Recupera os produtos via EJB e apresenta o resultado como uma lista HTML.
 * Declarado no web.xml (opcao "Add information to deployment descriptor"),
 * por isso nao usa a anotacao @WebServlet.
 */
public class ServletProduto extends HttpServlet {

    @EJB
    ProdutoFacadeLocal facade;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            List<Produto> produtos = facade.findAll();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset=\"UTF-8\">");
            out.println("<title>Teste ServletProduto</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Lista de Produtos (teste via EJB)</h1>");
            out.println("<ul>");
            for (Produto p : produtos) {
                out.println("<li>"
                        + p.getId() + " - "
                        + p.getNome() + " - qtd: "
                        + p.getQuantidade() + " - R$ "
                        + p.getPrecoVenda()
                        + "</li>");
            }
            out.println("</ul>");
            out.println("</body>");
            out.println("</html>");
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
        return "Servlet de teste que lista produtos via EJB";
    }
}
