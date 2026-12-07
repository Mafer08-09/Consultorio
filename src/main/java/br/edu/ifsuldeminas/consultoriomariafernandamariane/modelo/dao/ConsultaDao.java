
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Consulta;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class ConsultaDao extends GenericoDAO<Consulta> {

    public void salvar(Consulta objConsulta) {
        String sql = "insert into consulta (horaConsulta, convenio, dataConsulta, codCliente) values(?,?,?,?)";
        save(sql, objConsulta.getHoraConsulta(), objConsulta.getConvenio(), objConsulta.getDataConsulta(), objConsulta.getCliente().getCodCliente());
    }

    public void alterar(Consulta objConsulta) {
        String sql = "update consulta set horaConsulta=?, convenio=?, dataConsulta=?, codCliente=? where codConsulta=?";
        save(sql, objConsulta.getHoraConsulta(), objConsulta.getConvenio(), objConsulta.getDataConsulta(), objConsulta.getCliente().getCodCliente(), objConsulta.getCodConsulta());
    }

    public void excluir(Consulta objConsulta) {
        String sql = "delete from consulta where codConsulta=?";
        save(sql, objConsulta.getCodConsulta());
    }

    public List<Consulta> buscarTodosConsultas() {
        String sql = "select * from consulta";
        return buscarTodos(sql, new ConsultaRowMapper());
    }

    public Consulta buscarConsultaPorId(int id) {
        String sql = "select * from consulta where codConsulta=?";
        return buscarPorId(sql, new ConsultaRowMapper(), id);
    }

    public List<Consulta> buscarTodosConsulta() {
        String sql = "select * from consulta";
        return buscarTodos(sql, new ConsultaRowMapper());
    }

    private static class ConsultaRowMapper implements RowMapper<Consulta> {

        ClienteDao clienteDao = new ClienteDao();

        @Override
        public Consulta mapRow(ResultSet rs) throws SQLException {
            Consulta objConsulta = new Consulta();

            objConsulta.setCodConsulta(rs.getInt("codConsulta"));
            objConsulta.setHoraConsulta(rs.getString("horaConsulta"));
            objConsulta.setConvenio(rs.getString("convenio"));
            objConsulta.setDataConsulta(rs.getDate("dataConsulta").toLocalDate());
            objConsulta.setCliente(clienteDao.buscarClientePorId(rs.getInt("codCliente")));

            System.out.println("Mapeando o objeto: " + objConsulta.toString());

            return objConsulta;
        }
    }
}
