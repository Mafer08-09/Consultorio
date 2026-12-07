/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.controlador;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.ClienteDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.ConsultaDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Cliente;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Consulta;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.servico.WebConstantes;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;


   @WebServlet(WebConstantes.BASE_PATH + "/ConsultaControlador")
public class ConsultaControlador extends HttpServlet {
    private Consulta objConsulta = new Consulta();
    private ConsultaDao objConsultaDao = new ConsultaDao();
    private Cliente objCliente = new Cliente();
    private ClienteDao objClienteDao = new ClienteDao();
           
    private String codConsulta = "", horaConsulta = "", convenio = "", dataConsulta = "", codCliente = "", opcao = "";


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codConsulta = request.getParameter("codConsulta");
            horaConsulta = request.getParameter("horaConsulta");
            convenio = request.getParameter("convenio");
            dataConsulta = request.getParameter("dataConsulta");
            codCliente = request.getParameter("codCliente");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response); //método
                    //response.getWriter().println("cheguei opção: "+opcao+" Consulta: " +nomeConsulta + " uf: " + ufConsulta);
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
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção Inválida: " + opcao);
            }

        } catch (NumberFormatException ex) { //lida com os erros de conversão numérica
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos. " + ex.getMessage());
        } catch (IllegalArgumentException ex) { //lida com os erros de parametros ausentes
            response.getWriter().println("Erro: um ou mais parâmetros ausentes. " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objConsulta.setCodConsulta(Integer.SIZE);
        objConsulta.setConvenio(convenio);
        objConsulta.setHoraConsulta(horaConsulta);
        objConsulta.setDataConsulta(LocalDate.parse(dataConsulta));
        objConsulta.getCliente().setCodCliente(Integer.valueOf(codCliente));
        
        objConsultaDao.salvar(objConsulta);
        request.setAttribute("mensagem", "Consulta cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Consulta> listaConsulta = objConsultaDao.buscarTodosConsultas();
        request.setAttribute("listaConsulta", listaConsulta);
        
        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
        request.setAttribute("listaCliente", listaCliente);       
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroConsulta.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codConsulta", codConsulta);
       request.setAttribute("horaConsulta", horaConsulta);
         request.setAttribute("convenio", convenio);
         request.setAttribute("dataConsulta", dataConsulta);
        request.setAttribute("codCliente", codCliente);
        
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objConsulta.setCodConsulta(Integer.valueOf(codConsulta));
         objConsulta.setHoraConsulta(horaConsulta);
        objConsulta.setConvenio(convenio);
       
        objConsulta.setDataConsulta(LocalDate.parse(dataConsulta));
        objConsulta.getCliente().setCodCliente(Integer.valueOf(codCliente));
        objConsultaDao.alterar(objConsulta);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codConsulta", codConsulta);
         request.setAttribute("horaConsulta", horaConsulta);
         request.setAttribute("convenio", convenio);
         request.setAttribute("dataConsulta", dataConsulta);
         request.setAttribute("codCliente", codCliente);
       
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);


    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objConsulta.setCodConsulta(Integer.valueOf(codConsulta));
        objConsultaDao.excluir(objConsulta);
        request.setAttribute("mensagem", "Consulta excluir!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         request.setAttribute("codConsulta", "0");
         request.setAttribute("horaConsulta", "");
         request.setAttribute("convenio", "");
         request.setAttribute("dataConsulta", "");
          request.setAttribute("codCliente", 0);
         encaminharPagina(request, response);
      }
}