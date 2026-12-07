/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.relatorio;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Cliente;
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
public class RelatorioClienteExcel {
      private List<Cliente> clientes;

    public RelatorioClienteExcel(
            List<Cliente> clientes) {
        this.clientes = clientes;
    }

    public void gerarRelatorio(
            HttpServletResponse response) throws IOException {

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Clientes");

        // Cabeçalho
        Row headerRow = sheet.createRow(0);

        headerRow.createCell(0).setCellValue("ID");
        headerRow.createCell(1).setCellValue("Nome");
        headerRow.createCell(2).setCellValue("CPF");
        headerRow.createCell(3).setCellValue("Telefone");
        headerRow.createCell(4).setCellValue("Endereço");


        // Dados dos funcionários
        int rowCount = 1;

        for (Cliente cliente : clientes) {

            Row row = sheet.createRow(rowCount++);

            row.createCell(0).setCellValue(
               cliente.getCodCliente());

            row.createCell(1).setCellValue(
                cliente.getNomeCliente());
            
            row.createCell(2).setCellValue(
                cliente.getCpfCliente());

            row.createCell(3).setCellValue(
                cliente.getTelefoneCliente());

            row.createCell(4).setCellValue(
                cliente.getEnderecoCliente());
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
            "attachment; filename=relatorio_clientes.xlsx");

        try (ServletOutputStream outputStream =
                response.getOutputStream()) {

            workbook.write(outputStream);

        } finally {
            workbook.close();
        }
    }
}
