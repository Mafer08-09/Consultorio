
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Relatorio;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class RelatorioDao extends GenericoDAO<Relatorio> {

    public void salvar(Relatorio objRelatorio) {
        String sql = "insert into relatorio (descRelatorio) values(?)";
        save(sql, objRelatorio.getDescRelatorio());
    }

    public void alterar(Relatorio objRelatorio) {
        String sql = "update relatorio set descRelatorio=? where codRelatorio=?";
        save(sql, objRelatorio.getDescRelatorio(), objRelatorio.getCodRelatorio());
    }

    public void excluir(Relatorio objRelatorio) {
        String sql = "delete from relatorio where codRelatorio=?";
        save(sql, objRelatorio.getCodRelatorio());
    }

    public List<Relatorio> buscarTodosRelatorios() {
        String sql = "select * from relatorio";
        return buscarTodos(sql, new RelatorioRowMapper());
    }

    public Relatorio buscarRelatorioPorId(int id) {
        String sql = "select * from relatorio where codRelatorio=?";
        return buscarPorId(sql, new RelatorioRowMapper(), id);
    }

    private static class RelatorioRowMapper implements RowMapper<Relatorio> {

        @Override
        public Relatorio mapRow(ResultSet rs) throws SQLException {
            Relatorio objRelatorio = new Relatorio();

            objRelatorio.setCodRelatorio(rs.getInt("codRelatorio"));
            objRelatorio.setDescRelatorio(rs.getString("descRelatorio"));

            System.out.println("Mapeando o objeto: " + objRelatorio.toString());

            return objRelatorio;
        }
    }
}
