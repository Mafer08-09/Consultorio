/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.controlador;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.ClienteDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Cliente;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.servico.ConverteData;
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
 * @author 15644256650
 */
@WebServlet(WebConstantes.BASE_PATH + "/ClienteControlador")
public class ClienteControlador extends HttpServlet {

    String codCliente = "", nomeCliente = "", telefoneCliente = "", cpfCliente = "", enderecoCliente = "", opcao = "";
    Cliente objCliente = new Cliente();
    ClienteDao objClienteDao = new ClienteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codCliente = request.getParameter("codCliente");
            nomeCliente = request.getParameter("nomeCliente");
            telefoneCliente = request.getParameter("telefoneCliente");
            cpfCliente = request.getParameter("cpfCliente");
            enderecoCliente = request.getParameter("enderecoCliente");
            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request, response);
                    break;
                case "executarExcluir":
                    // Request recebe os dados do JavaScript e response envia Dados(resposta) para o JS
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }
        } catch (NumberFormatException ex) {//lida com os erros de conversão numérica
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos" + ex.getMessage());

        } catch (IllegalArgumentException ex) {// Lida com os erros de parâmetros ausentes
            response.getWriter().println("Erro: um ou mais parâmetros ausentes." + ex.getMessage());
        }

    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setNomeCliente(nomeCliente);
        objCliente.setCpfCliente(cpfCliente);
        objCliente.setTelefoneCliente(telefoneCliente);
        objCliente.setEnderecoCliente(enderecoCliente);
        objClienteDao.salvar(objCliente);
        request.setAttribute("mensagem", "Cliente cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //Definição da listaProduto
        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();// listaProduto conecta com listaProduto no c: forEach no Cadastro Produto
        request.setAttribute("listaCliente", listaCliente);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCliente.jsp");
        // Dispacho envia para o JS - servidor
        dispacher.forward(request, response);// ou response.sendRedirect(opcao);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCliente", codCliente);
        request.setAttribute("nomeCliente", nomeCliente);
        request.setAttribute("cpfCliente", cpfCliente);
        request.setAttribute("telefoneCliente", telefoneCliente);
        request.setAttribute("enderecoCliente", enderecoCliente);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setCodCliente(Integer.valueOf(codCliente));
        objCliente.setNomeCliente(nomeCliente);
        objCliente.setCpfCliente(cpfCliente);
        objCliente.setTelefoneCliente(telefoneCliente);
        objCliente.setEnderecoCliente(enderecoCliente);
        objClienteDao.alterar(objCliente);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCliente", codCliente);
        request.setAttribute("nomeCliente", nomeCliente);
        request.setAttribute("cpfCliente", cpfCliente);
        request.setAttribute("telefoneCliente", telefoneCliente);
        request.setAttribute("enderecoCliente", enderecoCliente);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setCodCliente(Integer.valueOf(codCliente));
        //objCliente.setNomeCliente(nomeCliente);
        //objCliente.setCpfCliente(cpfCliente);
        //objCliente.setTelefoneCliente(telefoneCliente);
        //objCliente.setEnderecoCliente(enderecoCliente);
        objClienteDao.excluir(objCliente);
        request.setAttribute("mensagem", "Cliente excluído com sucesso");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codCliente", "0");
        request.setAttribute("nomeCliente", "");
        request.setAttribute("cpfCliente", "");
        request.setAttribute("telefoneCliente", "");
        request.setAttribute("enderecoCliente", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
