package br.senac.agencia.service;

import br.senac.agencia.dao.ReservaDAO;
import java.util.List;
import br.senac.agencia.model.ReservaView;

public class ReservaService {

    private final ReservaDAO reservaDAO = new ReservaDAO();

    public void cadastrar(int clienteId, int pacoteId, String data, String status) throws Exception {

        if (clienteId <= 0) {
            throw new Exception("Cliente inválido.");
        }

        if (pacoteId <= 0) {
            throw new Exception("Pacote inválido.");
        }

        if (data == null || data.isBlank()) {
            throw new Exception("Data da reserva é obrigatória.");
        }

        reservaDAO.inserir(clienteId, pacoteId, data, status);
    }

    public List<ReservaView> listar() throws Exception {
        return reservaDAO.listar();
    }

    public void excluir(int id) throws Exception {
        reservaDAO.excluir(id);
    }
}