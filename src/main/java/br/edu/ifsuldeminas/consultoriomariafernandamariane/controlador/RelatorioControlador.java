/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.controlador;


import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.RelatorioDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Relatorio;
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
@WebServlet(WebConstantes.BASE_PATH+"/RelatorioControlador")
public class RelatorioControlador extends HttpServlet{
    String codRelatorio="", descRelatorio="", opcao="";
    Relatorio objRelatorio = new Relatorio();
   RelatorioDao objRelatorioDao = new RelatorioDao();
@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    try{
        opcao = request.getParameter("opcao");
            if(opcao==null || opcao.isEmpty()){
                opcao="cadastrar";
            }
            codRelatorio = request.getParameter("codRelatorio");
         
            descRelatorio = request.getParameter("descRelatorio");
            
            switch(opcao){
                case "cadastrar":cadastrar(request,response);
                break;
                 case "enviarAlterar":confirmarAlterar(request,response);
                //response.getWriter().println("cheguei opção:"+opcao+ "Relatorio:" +nomeRelatorio+ "uf: "+ufRelatorio);
                break;
                case "executarAlterar":
                    executarAlterar(request,response);
                break;
                 case "enviarExcluir":
                     confirmarExcluir(request,response);
                //response.getWriter().println("cheguei opção:"+opcao+ "Relatorio:" +nomeRelatorio+ "uf: "+ufRelatorio);
                break;
                case "executarExcluir":
                    executarExcluir(request,response);
                break;
                 case "cancelar":
                    cancelar(request,response);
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
      protected void cadastrar (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
     objRelatorio.setCodRelatorio(Integer.MIN_VALUE);
          objRelatorio.setDescRelatorio(descRelatorio) ;
    objRelatorioDao.salvar(objRelatorio);
    request.setAttribute("mensagem", "Relatorio cadastrado com sucesso");
    encaminharPagina(request, response);}

protected void encaminharPagina (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
List<Relatorio> listaRelatorio = objRelatorioDao.buscarTodosRelatorios() ;
request.setAttribute("listaRelatorio", listaRelatorio) ;
RequestDispatcher dispacher = request.getRequestDispatcher ("/CadastroRelatorio.jsp");

dispacher.forward(request,response);

}
protected void confirmarAlterar (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
    request.setAttribute("codRelatorio", codRelatorio);
  request.setAttribute("descRelatorio", descRelatorio);
   request.setAttribute("opcao", "executarAlterar");
    request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
   encaminharPagina(request, response);

}
protected void executarAlterar (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
  objRelatorio.setCodRelatorio(Integer.valueOf(codRelatorio));
  objRelatorio.setDescRelatorio((descRelatorio));
  //objRelatorio.setPrecoRelatorio((precoRelatorio));
  objRelatorioDao.alterar(objRelatorio);
    encaminharPagina(request, response);
}
protected void confirmarExcluir (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
    request.setAttribute("codRelatorio", codRelatorio);
 request.setAttribute("descRelatorio", descRelatorio);
   request.setAttribute("opcao", "executarExcluir");
    request.setAttribute("mensagem", "Clique no botão salvar para excluir");
   encaminharPagina(request, response);

}
protected void executarExcluir (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
  objRelatorio.setCodRelatorio(Integer.valueOf(codRelatorio));
  //objRelatorio.setNomeRelatorio((nomeRelatorio));
  //objRelatorio.setUfRelatorio(ufRelatorio);
  objRelatorioDao.excluir(objRelatorio);
    encaminharPagina(request, response);
    
}
protected void cancelar (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
request.setAttribute ("codigoRelatorio", "0") ;
request.setAttribute("descRelatorio", "");
request.setAttribute ("opcao", "cadastrar") ;
encaminharPagina(request, response);
}}
    

