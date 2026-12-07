/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.relatorio;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Consulta;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author 16291070693
 */
public class RelatorioConsultaExcel {
    
    private List<Consulta> consultas;

    public RelatorioConsultaExcel(
            List<Consulta> consultas) {
        this.consultas = consultas;
    }

    public void gerarRelatorio(
            HttpServletResponse response) throws IOException {

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Consultas");

        // Cabeçalho
        Row headerRow = sheet.createRow(0);

        headerRow.createCell(0).setCellValue("ID");
        headerRow.createCell(1).setCellValue("Data");
        headerRow.createCell(2).setCellValue("Hora");
        headerRow.createCell(3).setCellValue("Convênio");

        // Dados dos funcionários
        int rowCount = 1;

        for (Consulta consulta : consultas) {

            Row row = sheet.createRow(rowCount++);

            row.createCell(0).setCellValue(
                consulta.getCodConsulta());

            row.createCell(1).setCellValue(
                consulta.getDataConsultaFormantado());
            
            row.createCell(2).setCellValue(
                consulta.getHoraConsulta());

            row.createCell(3).setCellValue(
                consulta.getConvenio());

          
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
            "attachment; filename=relatorio_consultas.xlsx");

        try (ServletOutputStream outputStream =
                response.getOutputStream()) {

            workbook.write(outputStream);

        } finally {
            workbook.close();
        }
    }
}
