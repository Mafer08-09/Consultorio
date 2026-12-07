/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.relatorio;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao.FuncionarioDao;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Funcionario;
import br.edu.ifsuldeminas.consultoriomariafernandamariane.servico.WebConstantes;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@WebServlet(WebConstantes.BASE_PATH +
        "/RelatorioFuncionarioControlador")

public class RelatorioFuncionarioControlador extends HttpServlet {
    

    private FuncionarioDao funcionarioDAO =
            new FuncionarioDao();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Funcionario> funcionarios =
                funcionarioDAO.buscarTodosFuncionarios();

        RelatorioFuncionarioExcel relatorio =
                new RelatorioFuncionarioExcel(funcionarios);

        relatorio.gerarRelatorio(response);
    }
}

