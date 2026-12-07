/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.controlador;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.CargoDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Cargo;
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
@WebServlet(WebConstantes.BASE_PATH+"/CargoControlador")
public class CargoControlador extends HttpServlet{
    String codigoCargo="", nomeCargo="", descricaoCargo="",cargaHorariaCargo="",opcao="";
    Cargo objCargo = new Cargo();
    CargoDao objCargoDao = new CargoDao();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        try{
             opcao = request.getParameter("opcao");
            if(opcao==null || opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoCargo = request.getParameter("codigoCargo");
            nomeCargo = request.getParameter("nomeCargo");
            descricaoCargo = request.getParameter("descricaoCargo");
            cargaHorariaCargo = request.getParameter("cargaHorariaCargo");
            
            switch(opcao){
                case "cadastrar": 
                    cadastrar(request,response);
                   // response.getWriter().println("cheguei opção: "+opcao+" Produto: "+nomeProduto+" Valor de Venda: "+valorVenda+" Valor de Compra: "+valorCompra+" Quantidade em Estoque: "+quantidadeEstoque);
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
         objCargo.setNomeCargo(nomeCargo);
         objCargo.setDescCargo(descricaoCargo);
         objCargo.setCargaHorCargo(Integer.valueOf(cargaHorariaCargo));
         objCargoDao.salvar(objCargo);
          request.setAttribute("mensagem", "Cargo cadastrado com sucesso");
          encaminharPagina(request, response);
     }

     protected void encaminharPagina(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         //Definição da listaProduto
         List<Cargo> listaCargo = objCargoDao.buscarTodosCargos();// listaProduto conecta com listaProduto no c: forEach no Cadastro Produto
         request.setAttribute("listaCargo", listaCargo);
         RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCargo.jsp");
         // Dispacho envia para o JS - servidor
         dispacher.forward(request, response);// ou response.sendRedirect(opcao);
     }
     
     protected void enviarAlterar(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         request.setAttribute("codigoCargo", codigoCargo);
         request.setAttribute("nomeCargo", nomeCargo);
         request.setAttribute("descricaoCargo", descricaoCargo);
         request.setAttribute("cargaHorariaCargo", cargaHorariaCargo);
         request.setAttribute("opcao", "executarAlterar");
         request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
         encaminharPagina(request, response);
     }
     
      protected void executarAlterar(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         objCargo.setCodCargo(Integer.valueOf(codigoCargo));
         objCargo.setNomeCargo(nomeCargo);
         objCargo.setDescCargo(descricaoCargo);
         objCargo.setCargaHorCargo(Integer.valueOf(cargaHorariaCargo));
         objCargoDao.alterar(objCargo);
         encaminharPagina(request, response);
     } 
      protected void enviarExcluir(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         request.setAttribute("codigoCargo", codigoCargo);
         request.setAttribute("nomeCargo", nomeCargo);
         request.setAttribute("descricaoCargo", descricaoCargo);
         request.setAttribute("cargaHorariaCargo", cargaHorariaCargo);
         request.setAttribute("opcao", "executarExcluir");
         request.setAttribute("mensagem", "Clique no botão salvar para excluir");
         encaminharPagina(request, response);
     }
     
      protected void executarExcluir(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         objCargo.setCodCargo(Integer.valueOf(codigoCargo));
         objCargoDao.excluir(objCargo);
         request.setAttribute("mensagem", "Cargo excluído com sucesso");
         encaminharPagina(request, response);
      }
      
      protected void cancelar(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         request.setAttribute("codigoCargo", "0");
         request.setAttribute("nomeCargo", "");
         request.setAttribute("descricaoCargo","");
         request.setAttribute("cargaHorariaCargo", "0");
         request.setAttribute("opcao", "cadastrar");
         encaminharPagina(request, response);
      }
}
