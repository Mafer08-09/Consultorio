
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.AvaliacaoFisica;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AvaliacaoFisicaDao extends GenericoDAO<AvaliacaoFisica> {

    public void salvar(AvaliacaoFisica objAvaliacao) {
        String sql = "insert into avaliacaofisica "
                + "(nomePaciente, pesoPaciente, alturaPaciente, imcPaciente, "
                + "historicoPaciente, atividadeDesPaciente, cliCodCliente) "
                + "values(?,?,?,?,?,?,?)";

        save(sql, objAvaliacao.getNomePaciente(),
                objAvaliacao.getPesoPaciente(),
                objAvaliacao.getAlturaPaciente(),
                objAvaliacao.getImcPaciente(),
                objAvaliacao.getHistoricoPaciente(),
                objAvaliacao.getAtividadeDesPaciente(),
                objAvaliacao.getCliente().getCodCliente());
    }

    public void alterar(AvaliacaoFisica objAvaliacao) {
        String sql = "update avaliacaofisica set "
                + "nomePaciente=?, pesoPaciente=?, alturaPaciente=?, "
                + "imcPaciente=?, historicoPaciente=?, "
                + "atividadeDesPaciente=?, cliCodCliente=? "
                + "where codAvaliacaoFisica=?";

        save(sql, objAvaliacao.getNomePaciente(),
                objAvaliacao.getPesoPaciente(),
                objAvaliacao.getAlturaPaciente(),
                objAvaliacao.getImcPaciente(),
                objAvaliacao.getHistoricoPaciente(),
                objAvaliacao.getAtividadeDesPaciente(),
                objAvaliacao.getCliente().getCodCliente(),
                objAvaliacao.getCodAvaliacaoFisica());
    }

    public void excluir(AvaliacaoFisica objAvaliacao) {
        String sql = "delete from avaliacaofisica where codAvaliacaoFisica=?";
        save(sql, objAvaliacao.getCodAvaliacaoFisica());
    }

    public List<AvaliacaoFisica> buscarTodasAvaliacaoFisica() {
        String sql = "select * from avaliacaofisica";
        return buscarTodos(sql, new AvaliacaoFisicaRowMapper());
    }

    public AvaliacaoFisica buscarAvaliacaoFisicaPorId(int id) {
        String sql = "select * from avaliacaofisica where codAvaliacaoFisica=?";
        return buscarPorId(sql, new AvaliacaoFisicaRowMapper(), id);
    }

    private static class AvaliacaoFisicaRowMapper implements RowMapper<AvaliacaoFisica> {

        ClienteDao clienteDao = new ClienteDao();

        @Override
        public AvaliacaoFisica mapRow(ResultSet rs) throws SQLException {
            AvaliacaoFisica objAvaliacao = new AvaliacaoFisica();

            objAvaliacao.setCodAvaliacaoFisica(rs.getInt("codAvaliacaoFisica"));
            objAvaliacao.setNomePaciente(rs.getString("nomePaciente"));
            objAvaliacao.setPesoPaciente(rs.getDouble("pesoPaciente"));
            objAvaliacao.setAlturaPaciente(rs.getDouble("alturaPaciente"));
            objAvaliacao.setImcPaciente(rs.getDouble("imcPaciente"));
            objAvaliacao.setHistoricoPaciente(rs.getString("historicoPaciente"));
            objAvaliacao.setAtividadeDesPaciente(rs.getString("atividadeDesPaciente"));

            objAvaliacao.setCliente(
                    clienteDao.buscarClientePorId(rs.getInt("cliCodCliente"))
            );

            return objAvaliacao;
        }
    }
}
