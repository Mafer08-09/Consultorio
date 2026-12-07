/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.controlador;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.UsuarioDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Usuario;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.servico.WebConstantes;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author tulio
 */
@WebServlet(WebConstantes.BASE_PATH + "/LoginControlador")

public class LoginControlador extends HttpServlet {

    private UsuarioDao usuarioDAO;
    String opcao = "";
    String username = "";
    String password = "";
    String email = "";
    Usuario usuario;

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDao();

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
             opcao = request.getParameter("opcao");
             username = request.getParameter("username");
             password = request.getParameter("password");
             email = request.getParameter("email");

           
            usuario = usuarioDAO.buscarUsuarioPorNomeUsuario(username);

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "login":
                    login(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida" + opcao);
            }
        } catch (NumberFormatException e) {
            response.getWriter().println("Erro: um ou mais parâmetros não são numeros válidos");
        } catch (IllegalArgumentException e) {
            response.getWriter().println("Erro: " + e.getMessage());
        }

    }

    protected void login(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (usuario != null && BCrypt.checkpw(password, usuario.getSenhaHash())) {
            request.getSession().setAttribute("user", username);
            
            // Define mensagem e flag para o redirecionamento
            request.setAttribute("mensagem", "Login realizado com sucesso!");
            request.setAttribute("sucessoLogin", true);
            
            // Faz o forward para exibir a mensagem na tela de login antes do redirecionamento
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else {
            request.setAttribute("mensagem", "Usuário ou senha inválidos");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }

    }
    
     private void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        usuarioDAO.registrarUsuario(username, password, email);
        request.setAttribute("mensagem", "Usuário cadastrado com sucesso!");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
        dispatcher.forward(request, response);

    }
     @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    logout(request, response);
    
    }
       protected void logout(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
          HttpSession session = request.getSession(false); // Obter a sessão, não criar uma nova
        if (session != null) {
            session.invalidate(); // Encerra a sessão
             request.setAttribute("mensagem", "Sessão encerrada");
        }
        RequestDispatcher dispatcher = request.getRequestDispatcher("/login.jsp");
           dispatcher.forward(request, response);
        
       }
}