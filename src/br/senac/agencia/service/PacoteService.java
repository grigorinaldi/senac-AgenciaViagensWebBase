package br.senac.agencia.service;

import br.senac.agencia.dao.PacoteDAO;
import br.senac.agencia.model.Pacote;
import java.util.List;

public class PacoteService {

    private final PacoteDAO pacoteDAO = new PacoteDAO();

    public void cadastrar(Pacote pacote) throws Exception {
        if (pacote.getDestino() == null || pacote.getDestino().isBlank()) {
            throw new Exception("Destino é obrigatório.");
        }

        if (pacote.getPreco() <= 0) {
            throw new Exception("Preço deve ser maior que zero.");
        }

        pacoteDAO.inserir(pacote);
    }

    public List<Pacote> listar() throws Exception {
        return pacoteDAO.listar();
    }
}