
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Cargo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CargoDao extends GenericoDAO<Cargo> {

    public void salvar(Cargo objCargo) {
        String sql = "insert into cargo (nomeCargo, descCargo, cargaHorCargo) values(?,?,?)";
        save(sql, objCargo.getNomeCargo(), objCargo.getDescCargo(), objCargo.getCargaHorCargo());
    }

    public void alterar(Cargo objCargo) {
        String sql = "update cargo set nomeCargo=?, descCargo=?, cargaHorCargo=? where codCargo=?";
        save(sql, objCargo.getNomeCargo(), objCargo.getDescCargo(), objCargo.getCargaHorCargo(), objCargo.getCodCargo());
    }

    public void excluir(Cargo objCargo) {
        String sql = "delete from cargo where codCargo=?";
        save(sql, objCargo.getCodCargo());
    }

    public List<Cargo> buscarTodosCargos() {
        String sql = "select * from cargo";
        return buscarTodos(sql, new CargoRowMapper());
    }

    /*
    public Cargo buscarCargoPorId(int id) {
        String sql = "select * from cargo where codCargo=?";
        return buscarPorId(sql, new CargoRowMapper(), id);
    }
    */

    private static class CargoRowMapper implements RowMapper<Cargo> {

        @Override
        public Cargo mapRow(ResultSet rs) throws SQLException {
            Cargo objCargo = new Cargo();

            objCargo.setCodCargo(rs.getInt("codCargo"));
            objCargo.setNomeCargo(rs.getString("nomeCargo"));
            objCargo.setDescCargo(rs.getString("descCargo"));
            objCargo.setCargaHorCargo(rs.getInt("cargaHorCargo"));

            System.out.println(" Mapeando o objeto: " + objCargo.toString());

            return objCargo;
        }
    }
}
