
package br.edu.ifsuldeminas.relatorio;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.ClienteDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Cliente;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.servico.WebConstantes;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(WebConstantes.BASE_PATH + "/RelatorioClienteControlador")
public class RelatorioClienteControlador extends HttpServlet {

    private ClienteDao clienteDAO = new ClienteDao();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Cliente> clientes = clienteDAO.buscarTodosClientes();

        RelatorioClienteExcel relatorio =
                new RelatorioClienteExcel(clientes);

        relatorio.gerarRelatorio(response);
    }
}
