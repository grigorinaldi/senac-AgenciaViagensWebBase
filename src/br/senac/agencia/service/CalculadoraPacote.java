package br.senac.agencia.service;

public class CalculadoraPacote {

    public double calcularPrecoComDesconto(double preco, double percentualDesconto) {

        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }

        if (percentualDesconto < 0 || percentualDesconto > 100) {
            throw new IllegalArgumentException("Desconto inválido.");
        }

        return preco - (preco * percentualDesconto / 100);
    }
}