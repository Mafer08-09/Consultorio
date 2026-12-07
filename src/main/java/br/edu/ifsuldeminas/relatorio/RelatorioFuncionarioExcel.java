/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.relatorio;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Funcionario;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


 

public class RelatorioFuncionarioExcel {
    

    private List<Funcionario> funcionarios;

    public RelatorioFuncionarioExcel(
            List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    public void gerarRelatorio(
            HttpServletResponse response) throws IOException {

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Funcionarios");

        // Cabeçalho
        Row headerRow = sheet.createRow(0);

        headerRow.createCell(0).setCellValue("ID");
        headerRow.createCell(1).setCellValue("Nome");
        headerRow.createCell(2).setCellValue("Salário");
        headerRow.createCell(3).setCellValue("Data nascimento");
        headerRow.createCell(4).setCellValue("Endereço");

        // Dados dos funcionários
        int rowCount = 1;

        for (Funcionario funcionario : funcionarios) {

            Row row = sheet.createRow(rowCount++);

            row.createCell(0).setCellValue(
                funcionario.getCodFun());

            row.createCell(1).setCellValue(
                funcionario.getNomeFun());
            
            row.createCell(2).setCellValue(
                funcionario.getCpfFun());

            row.createCell(3).setCellValue(
                funcionario.getDataNascimentoFun());

            row.createCell(4).setCellValue(
                funcionario.getEnderecoFun());
        }

        // Ajustar largura das colunas
        for (int i = 0; i < 4; i++) {
            sheet.autoSizeColumn(i);
        }

        // Configurar download
        response.setContentType(
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

        response.setHeader(
            "Content-Disposition",
            "attachment; filename=relatorio_funcionarios.xlsx");

        try (ServletOutputStream outputStream =
                response.getOutputStream()) {

            workbook.write(outputStream);

        } finally {
            workbook.close();
        }
    }
}
