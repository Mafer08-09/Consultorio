/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.controlador;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.AvaliacaoFisicaDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.ClienteDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.AvaliacaoFisica;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Cliente;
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

/**
 *
 * @author 15644256650
 */

@WebServlet(WebConstantes.BASE_PATH+"/AvaliacaoFisicaControlador")
public class AvaliacaoFisicaControlador extends HttpServlet{
    private AvaliacaoFisica objAvaliacao = new AvaliacaoFisica();
    private AvaliacaoFisicaDao objAvaliacaoDao = new AvaliacaoFisicaDao();
    Cliente objCliente = new Cliente();
    ClienteDao objClienteDao = new ClienteDao();
    
    String codAvaliacaoFisica="", nomePaciente="", pesoPaciente="", alturaPaciente="", imcPaciente="",historicoPaciente="",
            atividadeDesPaciente="",opcao=""
            ,clienteAvaliacaoFisica="";
   
  
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        try{
             opcao = request.getParameter("opcao");
            if(opcao==null || opcao.isEmpty()){
                opcao="cadastrar";
            }
            codAvaliacaoFisica = request.getParameter("codAvaliacaoFisica");
            nomePaciente = request.getParameter("nomePaciente");
            pesoPaciente= request.getParameter("pesoPaciente");
            alturaPaciente= request.getParameter("alturaPaciente");
            imcPaciente= request.getParameter("imcPaciente");
            historicoPaciente= request.getParameter("historicoPaciente");
            atividadeDesPaciente= request.getParameter("atividadeDesPaciente");
            clienteAvaliacaoFisica= request.getParameter("clienteAvaliacaoFisica");
            
            switch(opcao){
                case "cadastrar": 
                    cadastrar(request,response);
                    break;
                case "enviarAlterar": 
                    enviarAlterar(request,response);
                    break;
                case "executarAlterar": 
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir": 
                    enviarExcluir(request,response);
                    break;
                case "executarExcluir": 
                    // Request recebe os dados do JavaScript e response envia Dados(resposta) para o JS
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: "+opcao);
            }
        }catch(NumberFormatException ex){//lida com os erros de conversão numérica
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos"+ex.getMessage());

        }
        catch(IllegalArgumentException ex){// Lida com os erros de parâmetros ausentes
           response.getWriter().println("Erro: um ou mais parâmetros ausentes."+ex.getMessage());
        }
            
}
     protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
         objAvaliacao.setNomePaciente(nomePaciente);
         objAvaliacao.setPesoPaciente(Double.valueOf(pesoPaciente));
         objAvaliacao.setAlturaPaciente(Double.valueOf(alturaPaciente));
         objAvaliacao.setImcPaciente(Double.valueOf(imcPaciente));
         objAvaliacao.setHistoricoPaciente(historicoPaciente);
         objAvaliacao.setAtividadeDesPaciente(atividadeDesPaciente);
         objAvaliacao.getCliente().setCodCliente(Integer.valueOf(clienteAvaliacaoFisica));
        
         objAvaliacaoDao.salvar(objAvaliacao);
          request.setAttribute("mensagem", "Avaliação Física cadastrada com sucesso");
          encaminharPagina(request, response);
     }

     protected void encaminharPagina(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         //Definição da listaCidade
         List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
         request.setAttribute("listaCliente", listaCliente);
         
         List<AvaliacaoFisica> listaAvaliacaoFisica = objAvaliacaoDao.buscarTodasAvaliacaoFisica();
         request.setAttribute("listaAvaliacaoFisica", listaAvaliacaoFisica);
         
         
         RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroAvaliacaoFisica.jsp");
         // Dispacho envia para o JS - servidor
         dispacher.forward(request, response);
     }
     
     protected void enviarAlterar(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         request.setAttribute("codAvaliacaoFisica", codAvaliacaoFisica);
         request.setAttribute("nomePaciente", nomePaciente);
         request.setAttribute("pesoPaciente", pesoPaciente);
         request.setAttribute("alturaPaciente", alturaPaciente);
         request.setAttribute("imcPaciente", imcPaciente);
         request.setAttribute("historicoPaciente", historicoPaciente);
         request.setAttribute("atividadeDesPaciente", atividadeDesPaciente);
         
         request.setAttribute("clienteAvaliacaoFisica", clienteAvaliacaoFisica);
         
         request.setAttribute("opcao", "executarAlterar");
         request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
         encaminharPagina(request, response);
     }
     
      protected void executarAlterar(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         
         objAvaliacao.setCodAvaliacaoFisica(Integer.valueOf(codAvaliacaoFisica));
         objAvaliacao.setNomePaciente(nomePaciente);
         objAvaliacao.setPesoPaciente(Double.valueOf(pesoPaciente));
         objAvaliacao.setAlturaPaciente(Double.valueOf(alturaPaciente));
         objAvaliacao.setImcPaciente(Double.valueOf(imcPaciente));
         objAvaliacao.setHistoricoPaciente(historicoPaciente);
         objAvaliacao.setAtividadeDesPaciente(atividadeDesPaciente);
         objAvaliacao.getCliente().setCodCliente(Integer.valueOf(clienteAvaliacaoFisica));
        
         
         objAvaliacaoDao.alterar(objAvaliacao);
         encaminharPagina(request, response);
     }
      protected void enviarExcluir(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         request.setAttribute("codAvaliacaoFisica", codAvaliacaoFisica);
         request.setAttribute("nomePaciente", nomePaciente);
         request.setAttribute("pesoPaciente", pesoPaciente);
         request.setAttribute("alturaPaciente", alturaPaciente);
         request.setAttribute("imcPaciente", imcPaciente);
         request.setAttribute("historicoPaciente", historicoPaciente);
         request.setAttribute("atividadeDesPaciente", atividadeDesPaciente);
         
         request.setAttribute("clienteAvaliacaoFisica", clienteAvaliacaoFisica);
         request.setAttribute("opcao", "executarExcluir");
         request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
         encaminharPagina(request, response);
     }
     
      protected void executarExcluir(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         objAvaliacao.setCodAvaliacaoFisica(Integer.valueOf(codAvaliacaoFisica));
         
         objAvaliacaoDao.excluir(objAvaliacao);
         request.setAttribute("mensagem", "Avaliação física excluída com sucesso");
         encaminharPagina(request, response);
      }
      
      protected void cancelar(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codAvaliacaoFisica", "0");
         request.setAttribute("nomePaciente", "");
         request.setAttribute("pesoPaciente", "0");
         request.setAttribute("alturaPaciente", "0");
         request.setAttribute("imcPaciente", "0");
         request.setAttribute("historicoPaciente", "");
         request.setAttribute("atividadeDesPaciente", "");
         request.setAttribute("clienteAvaliacaoFisica", "0");
         
         request.setAttribute("opcao", "cadastrar");
         encaminharPagina(request, response);
      }
}
