
package br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.dao;

import br.edu.ifsuldeminas.consultoriomariafernandamariane.modelo.entidade.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ClienteDao extends GenericoDAO<Cliente> {

    public void salvar(Cliente objCliente) {
        String sql = "insert into cliente (nomeCliente, cpfCliente, telefoneCliente, enderecoCliente) values(?,?,?,?)";
        save(sql, objCliente.getNomeCliente(), objCliente.getCpfCliente(), objCliente.getTelefoneCliente(), objCliente.getEnderecoCliente());
    }

    public void alterar(Cliente objCliente) {
        String sql = "update cliente set nomeCliente=?, cpfCliente=?, telefoneCliente=?, enderecoCliente=? where codCliente=?";
        save(sql, objCliente.getNomeCliente(), objCliente.getCpfCliente(), objCliente.getTelefoneCliente(), objCliente.getEnderecoCliente(), objCliente.getCodCliente());
    }

    public void excluir(Cliente objCliente) {
        String sql = "delete from cliente where codCliente=?";
        save(sql, objCliente.getCodCliente());
    }

    public List<Cliente> buscarTodosClientes() {
        String sql = "select * from cliente";
        return buscarTodos(sql, new ClienteRowMapper());
    }

    public Cliente buscarClientePorId(int id) {
        String sql = "select * from cliente where codCliente=?";
        return buscarPorId(sql, new ClienteRowMapper(), id);
    }

    private static class ClienteRowMapper implements RowMapper<Cliente> {

        @Override
        public Cliente mapRow(ResultSet rs) throws SQLException {
            Cliente objCliente = new Cliente();

            objCliente.setCodCliente(rs.getInt("codCliente"));
            objCliente.setNomeCliente(rs.getString("nomeCliente"));
            objCliente.setCpfCliente(rs.getString("cpfCliente"));
            objCliente.setTelefoneCliente(rs.getString("telefoneCliente"));
            objCliente.setEnderecoCliente(rs.getString("enderecoCliente"));

            System.out.println(" Mapeando o objeto: " + objCliente.toString());

            return objCliente;
        }
    }
}
