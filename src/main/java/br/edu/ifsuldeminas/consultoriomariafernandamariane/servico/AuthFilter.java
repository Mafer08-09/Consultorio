/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.servico;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 *
 * @author tulio
 */
@WebFilter(urlPatterns = {"/*"})
/*Um filtro em Java EE é uma classe Java que pode ser usada para interceptar solicitações a um aplicativo antes que elas cheguem a 
um servlet ou JSP. Isso é útil para verificar se um usuário está logado antes de permitir acesso a páginas restritas.*/
public class AuthFilter implements Filter {

    public AuthFilter() {
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Configuração de inicialização do filtro, se necessário.
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Obter o caminho da requisição
        String path = httpRequest.getRequestURI().substring(httpRequest.getContextPath().length());

        // Páginas e recursos liberados SEM necessidade de login
        boolean isPublico = path.equals("/") 
                || path.equalsIgnoreCase("/home.jsp")
                || path.equalsIgnoreCase("/login.jsp")
                || path.equalsIgnoreCase("/index.jsp")
                || path.equalsIgnoreCase("/menu.jsp")
                || path.equalsIgnoreCase("/CadastroUsuario.jsp")
                || path.equalsIgnoreCase(WebConstantes.BASE_PATH + "/LoginControlador")
                || path.startsWith("/public/")
                || path.startsWith("/css/")
                || path.startsWith("/img/")
                || path.startsWith("/js/")
                || path.contains("/estilo/");

        if (isPublico) {
            chain.doFilter(request, response); // Continuar sem bloquear essas requisições
        } else {
            // Verifica se o usuário está logado na sessão
            if (httpRequest.getSession().getAttribute("user") == null) {
                // Usuário NÃO está logado: Redireciona para a página de login
                httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
            } else {
                // Usuário está logado: Permite o acesso
                chain.doFilter(request, response);
            }
        }
    }

    @Override
    public void destroy() {
        // Recursos de limpeza do filtro, se necessário.
    }
}