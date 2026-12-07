
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioDao extends GenericoDAO<Funcionario> {

    public void salvar(Funcionario objFuncionario) {
        String sql = "insert into funcionario (nomeFun, telefoneFun, cpfFun, enderecoFun, dataNascimentoFun) values(?,?,?,?,?)";
        save(sql, objFuncionario.getNomeFun(), objFuncionario.getTelefoneFun(), objFuncionario.getCpfFun(), objFuncionario.getEnderecoFun(), objFuncionario.getDataNascimentoFun());
    }

    public void alterar(Funcionario objFuncionario) {
        String sql = "update funcionario set nomeFun=?, telefoneFun=?, cpfFun=?, enderecoFun=?, dataNascimentoFun=? where codFun=?";
        save(sql, objFuncionario.getNomeFun(), objFuncionario.getTelefoneFun(), objFuncionario.getCpfFun(), objFuncionario.getEnderecoFun(), objFuncionario.getDataNascimentoFun(), objFuncionario.getCodFun());
    }

    public void excluir(Funcionario objFuncionario) {
        String sql = "delete from funcionario where codFun=?";
        save(sql, objFuncionario.getCodFun());
    }

    public List<Funcionario> buscarTodosFuncionarios() {
        String sql = "select * from funcionario";
        return buscarTodos(sql, new FuncionarioRowMapper());
    }

    public Funcionario buscarFuncionarioPorId(int id) {
        String sql = "select * from funcionario where codFun=?";
        return buscarPorId(sql, new FuncionarioRowMapper(), id);
    }

    private static class FuncionarioRowMapper implements RowMapper<Funcionario> {

        @Override
        public Funcionario mapRow(ResultSet rs) throws SQLException {
            Funcionario objFuncionario = new Funcionario();

            objFuncionario.setCodFun(rs.getInt("codFun"));
            objFuncionario.setNomeFun(rs.getString("nomeFun"));
            objFuncionario.setTelefoneFun(rs.getString("telefoneFun"));
            objFuncionario.setCpfFun(rs.getString("cpfFun"));
            objFuncionario.setEnderecoFun(rs.getString("enderecoFun"));
            objFuncionario.setDataNascimentoFun(rs.getString("dataNascimentoFun"));

            System.out.println("Mapeando o objeto: " + objFuncionario.toString());

            return objFuncionario;
        }
    }
}
