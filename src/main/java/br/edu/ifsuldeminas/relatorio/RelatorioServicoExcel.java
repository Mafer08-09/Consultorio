/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.relatorio;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Servico;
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
public class RelatorioServicoExcel {
     private List<Servico> servicos;

    public RelatorioServicoExcel(
            List<Servico> servicos) {
        this.servicos = servicos;
    }

    public void gerarRelatorio(
            HttpServletResponse response) throws IOException {

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Servicos");

        // Cabeçalho
        Row headerRow = sheet.createRow(0);

        headerRow.createCell(0).setCellValue("ID");
        headerRow.createCell(1).setCellValue("Nome");
        headerRow.createCell(2).setCellValue("Descrição");
        headerRow.createCell(3).setCellValue("Preço");

        // Dados dos funcionários
        int rowCount = 1;

        for (Servico servico : servicos) {

            Row row = sheet.createRow(rowCount++);

            row.createCell(0).setCellValue(
                servico.getCodServico());

            row.createCell(1).setCellValue(
                servico.getNomeServico());
            
            row.createCell(3).setCellValue(
                servico.getDescServico());

            row.createCell(2).setCellValue(
                servico.getPrecoServico());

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
            "attachment; filename=relatorio_servicos.xlsx");

        try (ServletOutputStream outputStream =
                response.getOutputStream()) {

            workbook.write(outputStream);

        } finally {
            workbook.close();
        }
    }
}
