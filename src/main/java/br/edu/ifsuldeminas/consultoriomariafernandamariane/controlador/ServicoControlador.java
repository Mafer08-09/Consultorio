/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.controlador;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.ServicoDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Servico;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.servico.WebConstantes;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author 16291070693
 */
@WebServlet(WebConstantes.BASE_PATH + "/ServicoControlador")
public class ServicoControlador extends HttpServlet {

    String codServico = "", nomeServico = "", descServico = "", precoServico = "", opcao = "";
    Servico objServico = new Servico();
    ServicoDao objServicoDao = new ServicoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codServico = request.getParameter("codServico");
            nomeServico = request.getParameter("nomeServico");
            descServico = request.getParameter("descServico");
            precoServico = request.getParameter("precoServico");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "enviarAlterar":
                    confirmarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir":
                    confirmarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }
        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos" + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros ausentes." + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objServico.setNomeServico(nomeServico);
        objServico.setDescServico(descServico);
        objServico.setPrecoServico(Double.valueOf(precoServico));
        objServicoDao.salvar(objServico);
        request.setAttribute("mensagem", "Servico cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Servico> listaServico = objServicoDao.buscarTodosServicos();
        request.setAttribute("listaServico", listaServico);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroServico.jsp");
        dispacher.forward(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codServico", codServico);
        request.setAttribute("nomeServico", nomeServico);
        request.setAttribute("descServico", descServico);
        request.setAttribute("precoServico", precoServico);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objServico.setCodServico(Integer.valueOf(codServico));
        objServico.setNomeServico(nomeServico);
        objServico.setDescServico(descServico);
        objServico.setPrecoServico(Double.valueOf(precoServico));
        objServicoDao.alterar(objServico);
        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codServico", codServico);
        request.setAttribute("nomeServico", nomeServico);
        request.setAttribute("descServico", descServico);
        request.setAttribute("precoServico", precoServico);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objServico.setCodServico(Integer.valueOf(codServico));
        objServico.setNomeServico(nomeServico);
        objServico.setDescServico(descServico);
        objServico.setPrecoServico(Double.valueOf(precoServico));
        objServicoDao.excluir(objServico);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codServico", "0");
        request.setAttribute("nomeServico", "");
        request.setAttribute("descServico", "");
        request.setAttribute("precoServico", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}