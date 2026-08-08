package br.senac.agencia.app;

import br.senac.agencia.model.Cliente;
import br.senac.agencia.model.Pacote;
import br.senac.agencia.service.ClienteService;
import br.senac.agencia.service.PacoteService;

public class Main {

    public static void main(String[] args) {

        try {
            ClienteService clienteService = new ClienteService();
            PacoteService pacoteService = new PacoteService();

            System.out.println("=== CLIENTES ===");
            for (Cliente c : clienteService.listar()) {
                System.out.println(c.getNome() + " - " + c.getCpf());
            }

            System.out.println("\n=== PACOTES ===");
            for (Pacote p : pacoteService.listar()) {
                System.out.println(p.getDestino() + " - R$ " + p.getPreco());
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}