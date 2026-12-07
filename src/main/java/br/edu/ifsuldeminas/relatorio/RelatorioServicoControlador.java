
package br.edu.ifsuldeminas.relatorio;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.ServicoDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Servico;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.servico.WebConstantes;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(WebConstantes.BASE_PATH + "/RelatorioServicoControlador")
public class RelatorioServicoControlador extends HttpServlet {

    private ServicoDao servicoDAO = new ServicoDao();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Servico> servicos = servicoDAO.buscarTodosServicos();

        RelatorioServicoExcel relatorio =
                new RelatorioServicoExcel(servicos);

        relatorio.gerarRelatorio(response);
    }
}
