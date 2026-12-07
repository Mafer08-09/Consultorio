/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Produto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 15644256650
 */
public class ProdutoDao extends GenericoDAO<Produto>{
    public void salvar(Produto objProduto){
        String sql = "INSERT INTO produto(NOMEPRODUTO,VALORCOMPRA, VALORVENDA, QUANTESTOQUE) VALUES(?,?,?,?)";
        save(sql, objProduto.getNomeProduto(), objProduto.getValorCompra(), objProduto.getValorVenda(), objProduto.getQuantidadeEstoque()); // O save vem da classe mãe generico
    }
    
    public void alterar(Produto objProduto){
       String sql = "UPDATE produto SET NOMEPRODUTO=?,VALORCOMPRA=?, VALORVENDA=?, QUANTESTOQUE=? WHERE CODPRODUTO=?";
       save(sql, objProduto.getNomeProduto(), objProduto.getValorCompra(), objProduto.getValorVenda(), objProduto.getQuantidadeEstoque(), objProduto.getCodigoProduto()); 
    }
    
    public void excluir(Produto objProduto){
        String sql = "DELETE FROM produto WHERE CODPRODUTO=?";
        save(sql, objProduto.getCodigoProduto()); 
    }
    
    public List<Produto> buscarTodosProdutos(){
        String sql = "SELECT * FROM produto";
        return buscarTodos(sql, new ProdutoRowMapper());
    }
    
    public Produto buscarProdutoPorId(int id){
        String sql = "SELECT * FROM produto WHERE CODPRODUTO=?";
        return buscarPorId(sql, new ProdutoRowMapper(), id);                             
    }
    
    //Classe dentro da própria classe - Fazer isto para todas as classes do dao
    private static class ProdutoRowMapper implements RowMapper<Produto>{

        @Override
        public Produto mapRow(ResultSet rs) throws SQLException {
          Produto objProduto = new Produto();
          objProduto.setCodigoProduto(rs.getInt("CODPRODUTO"));
          objProduto.setNomeProduto(rs.getString("NOMEPRODUTO"));
          objProduto.setValorCompra(rs.getDouble("VALORCOMPRA"));
          objProduto.setValorVenda(rs.getDouble("VALORVENDA"));
          objProduto.setQuantidadeEstoque(rs.getInt("QUANTESTOQUE"));
          System.out.println(" Mapeando o objeto: "+objProduto.toString());
          
          return objProduto;
        }
        
    }
}
