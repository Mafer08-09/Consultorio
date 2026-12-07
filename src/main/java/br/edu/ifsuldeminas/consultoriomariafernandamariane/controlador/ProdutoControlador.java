/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.controlador;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.ProdutoDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Produto;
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
@WebServlet(WebConstantes.BASE_PATH+"/ProdutoControlador")
public class ProdutoControlador extends HttpServlet{
    String codigoProduto="", nomeProduto="", valorCompra="",valorVenda="",quantidadeEstoque="",opcao="";
    Produto objProduto = new Produto();
    ProdutoDao objProdutoDao = new ProdutoDao();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        try{
             opcao = request.getParameter("opcao");
            if(opcao==null || opcao.isEmpty()){
                opcao="cadastrar";
            }
            codigoProduto = request.getParameter("codigoProduto");
            nomeProduto = request.getParameter("nomeProduto");
            valorVenda = request.getParameter("valorVenda");
            valorCompra = request.getParameter("valorCompra");
            quantidadeEstoque = request.getParameter("quantidadeEstoque");
            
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
         objProduto.setCodigoProduto(Integer.valueOf(codigoProduto));
         objProduto.setNomeProduto(nomeProduto);
         objProduto.setValorVenda(Double.valueOf(valorVenda));
         objProduto.setValorCompra(Double.valueOf(valorCompra));
         objProduto.setQuantidadeEstoque(Integer.valueOf(quantidadeEstoque));
         objProdutoDao.salvar(objProduto);
          request.setAttribute("mensagem", "Produto cadastrado com sucesso");
          encaminharPagina(request, response);
     }

     protected void encaminharPagina(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         //Definição da listaProduto
         List<Produto> listaProduto = objProdutoDao.buscarTodosProdutos();// listaProduto conecta com listaProduto no c: forEach no Cadastro Produto
         request.setAttribute("listaProduto", listaProduto);
         RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroProduto.jsp");
         // Dispacho envia para o JS - servidor
         dispacher.forward(request, response);// ou response.sendRedirect(opcao);
     }
     
     protected void enviarAlterar(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         request.setAttribute("codigoProduto", codigoProduto);
         request.setAttribute("nomeProduto", nomeProduto);
         request.setAttribute("valorVenda", valorVenda);
         request.setAttribute("valorCompra", valorCompra);
         request.setAttribute("quantidadeEstoque", quantidadeEstoque);
         request.setAttribute("opcao", "executarAlterar");
         request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
         encaminharPagina(request, response);
     }
     
      protected void executarAlterar(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         objProduto.setCodigoProduto(Integer.valueOf(codigoProduto));
         objProduto.setNomeProduto(nomeProduto);
         objProduto.setValorVenda(Double.valueOf(valorVenda));
         objProduto.setValorCompra(Double.valueOf(valorCompra));
         objProduto.setQuantidadeEstoque(Integer.valueOf(quantidadeEstoque));
         objProdutoDao.alterar(objProduto);
         encaminharPagina(request, response);
     } 
      protected void enviarExcluir(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         request.setAttribute("codigoProduto", codigoProduto);
         request.setAttribute("nomeProduto", nomeProduto);
         request.setAttribute("valorVenda", valorVenda);
         request.setAttribute("valorCompra", valorCompra);
         request.setAttribute("quantidadeEstoque", quantidadeEstoque);
         request.setAttribute("opcao", "executarExcluir");
         request.setAttribute("mensagem", "Clique no botão salvar para excluir");
         encaminharPagina(request, response);
     }
     
      protected void executarExcluir(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         objProduto.setCodigoProduto(Integer.valueOf(codigoProduto));
         // objProduto.setNomeProduto(nomeProduto);
         // objProduto.setValorVenda(Double.valueOf(valorVenda));
         // objProduto.setValorCompra(Double.valueOf(valorCompra));
         // objProduto.setQuantidadeEstoque(Integer.valueOf(quantidadeEstoque));
         objProdutoDao.excluir(objProduto);
         request.setAttribute("mensagem", "Produto excluído com sucesso");
         encaminharPagina(request, response);
      }
      
      protected void cancelar(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
         request.setAttribute("codigoProduto", "0");
         request.setAttribute("nomeProduto", "");
         request.setAttribute("valorVenda", "0");
         request.setAttribute("valorCompra", "0");
         request.setAttribute("quantidadeEstoque", "0");
         request.setAttribute("opcao", "cadastrar");
         encaminharPagina(request, response);
      }
}
