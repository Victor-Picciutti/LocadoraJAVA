package br.com.etechas.locadora.tests;

import br.com.etechas.locadora.enums.CategoriaCarro;
import br.com.etechas.locadora.models.Aluguel;
import br.com.etechas.locadora.models.Carro;
import br.com.etechas.locadora.models.Cliente;

public class Principal {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Ana", "12345678799","1188956858");
        Cliente cliente2 = new Cliente("Joao", "98765432111", "11548784848");

        Carro carro1 = new Carro("EZH9302", "Argo", 2022, CategoriaCarro.POPULAR,true);
        Aluguel aluguel = new Aluguel(carro1, cliente1, 3);
        System.out.println(aluguel + "\nValor total: R$ " + aluguel.calcularValor());
    }
}
