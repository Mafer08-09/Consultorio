/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.controlador;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.FuncionarioDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Funcionario;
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
@WebServlet(WebConstantes.BASE_PATH + "/FuncionarioControlador")
public class FuncionarioControlador extends HttpServlet {

    String codFun = "", nomeFun = "", telefoneFun = "", cpfFun = "", enderecoFun = "", dataNascimentoFun = "", opcao = "";
    Funcionario objFuncionario = new Funcionario();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codFun = request.getParameter("codFun");
            nomeFun = request.getParameter("nomeFun");
            telefoneFun = request.getParameter("telefoneFun");
            cpfFun = request.getParameter("cpfFun");
            enderecoFun = request.getParameter("enderecoFun");
            dataNascimentoFun = request.getParameter("dataNascimentoFun");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "enviarAlterar":
                    confirmarAlterar(request, response);
                    //response.getWriter().println("cheguei opção:"+opcao+ "Funcionario:" +nomeFuncionario+ "uf: "+ufFuncionario);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir":
                    confirmarExcluir(request, response);
                    //response.getWriter().println("cheguei opção:"+opcao+ "Funcionario:" +nomeFuncionario+ "uf: "+ufFuncionario);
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
        } catch (NumberFormatException ex) {//lida com os erros de conversão numérica
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos" + ex.getMessage());

        } catch (IllegalArgumentException ex) {// Lida com os erros de parâmetros ausentes
            response.getWriter().println("Erro: um ou mais parâmetros ausentes." + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setCodFun(Integer.SIZE);
        objFuncionario.setNomeFun(nomeFun);
        objFuncionario.setTelefoneFun(telefoneFun);
        objFuncionario.setCpfFun(telefoneFun);
        objFuncionario.setEnderecoFun(enderecoFun);
        objFuncionario.setDataNascimentoFun(dataNascimentoFun);
        objFuncionarioDao.salvar(objFuncionario);
        request.setAttribute("mensagem", "Funcionario cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroFuncionario.jsp");
        dispacher.forward(request, response);

    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codFun", codFun);
        request.setAttribute("nomeFun", nomeFun);
        request.setAttribute("telefoneFun", telefoneFun);
        request.setAttribute("cpfFun", cpfFun);
        request.setAttribute("enderecoFun", enderecoFun);
        request.setAttribute("dataNascimentoFun", dataNascimentoFun);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);

    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setCodFun(Integer.valueOf(codFun));
        objFuncionario.setNomeFun((nomeFun));
        objFuncionario.setTelefoneFun((telefoneFun));
        objFuncionario.setCpfFun((cpfFun));
        objFuncionario.setEnderecoFun((enderecoFun));
        objFuncionario.setDataNascimentoFun(dataNascimentoFun);
        objFuncionarioDao.alterar(objFuncionario);
        encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codFun", codFun);
        request.setAttribute("nomeFun", nomeFun);
        request.setAttribute("telefoneFun", telefoneFun);
        request.setAttribute("cpfFun", cpfFun);
        request.setAttribute("dataNascimentoFun", dataNascimentoFun);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);

    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setCodFun(Integer.valueOf(codFun));
        objFuncionario.setNomeFun(nomeFun);
        objFuncionario.setTelefoneFun(telefoneFun);
        objFuncionario.setCpfFun(cpfFun);
        objFuncionario.setEnderecoFun(enderecoFun);
        objFuncionario.setDataNascimentoFun(dataNascimentoFun);
        objFuncionarioDao.excluir(objFuncionario);
        encaminharPagina(request, response);

    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codFun", "0");
        request.setAttribute("nomeFun", "");
        request.setAttribute("telefoneFun", "");
        request.setAttribute("cpfFun", "");
        request.setAttribute("enderecoFun", "");
        request.setAttribute("dataNascimentoFun", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
