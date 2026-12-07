
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Servico;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ServicoDao extends GenericoDAO<Servico> {

    public void salvar(Servico objServico) {
        String sql = "insert into servico (nomeServico, descricaoServico, precoServico) values(?,?,?)";
        save(sql, objServico.getNomeServico(), objServico.getDescServico(), objServico.getPrecoServico());
    }

    public void alterar(Servico objServico) {
        String sql = "update servico set nomeServico=?, descricaoServico=?, precoServico=? where codServico=?";
        save(sql, objServico.getNomeServico(), objServico.getDescServico(), objServico.getPrecoServico(), objServico.getCodServico());
    }

    public void excluir(Servico objServico) {
        String sql = "delete from servico where codServico=?";
        save(sql, objServico.getCodServico());
    }

    public List<Servico> buscarTodosServicos() {
        String sql = "select * from servico";
        return buscarTodos(sql, new ServicoRowMapper());
    }

    public Servico buscarServicoPorId(int id) {
        String sql = "select * from servico where codServico=?";
        return buscarPorId(sql, new ServicoRowMapper(), id);
    }

    private static class ServicoRowMapper implements RowMapper<Servico> {

        @Override
        public Servico mapRow(ResultSet rs) throws SQLException {
            Servico objServico = new Servico();

            objServico.setCodServico(rs.getInt("codServico"));
            objServico.setNomeServico(rs.getString("nomeServico"));
            objServico.setDescServico(rs.getString("descricaoServico"));
            objServico.setPrecoServico(rs.getDouble("precoServico"));

            System.out.println("Mapeando o objeto: " + objServico.toString());

            return objServico;
        }
    }
}
