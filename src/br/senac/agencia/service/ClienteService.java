package br.senac.agencia.service;

import br.senac.agencia.dao.ClienteDAO;
import br.senac.agencia.model.Cliente;
import java.util.List;

public class ClienteService {

    private final ClienteDAO clienteDAO = new ClienteDAO();

    public void cadastrar(Cliente cliente) throws Exception {
        if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new Exception("Nome é obrigatório.");
        }

        if (cliente.getCpf() == null || cliente.getCpf().isBlank()) {
            throw new Exception("CPF é obrigatório.");
        }

        clienteDAO.inserir(cliente);
    }

    public List<Cliente> listar() throws Exception {
        return clienteDAO.listar();
    }
}