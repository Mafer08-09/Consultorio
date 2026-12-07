/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.relatorio;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.ConsultaDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Consulta;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.servico.WebConstantes;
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
@WebServlet(WebConstantes.BASE_PATH +
        "/RelatorioConsultaControlador")
public class RelatorioConsultaControlador extends HttpServlet {
     private ConsultaDao consultaDAO =
            new ConsultaDao();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Consulta> consultas =
                consultaDAO.buscarTodosConsultas();

        RelatorioConsultaExcel relatorio =
                new RelatorioConsultaExcel(consultas);

        relatorio.gerarRelatorio(response);
    }
}
