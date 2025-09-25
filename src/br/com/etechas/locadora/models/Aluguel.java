package br.com.etechas.locadora.models;

public class Aluguel {
    private Carro carro;
    private Cliente cliente;
    private int dias;

    public Aluguel(Carro carro, Cliente cliente, int dias) {
        this.carro = carro;
        this.cliente = cliente;
        this.dias = dias;
    }

    public double calcularValor(){
        switch (carro.getCategoria()){
            case SUV : return 200 * dias;
            case LUXO: return 350 * dias;
            case SEDAN: return 150 * dias;
            case POPULAR: return  100 * dias;
            default:return 0;
        }
    }

    @Override
    public String toString() {
        return "Aluguel\n" +
                "===========================\n" +
                "carro - " + carro.getModelo()  + " ano " + carro.getAno() +
                " alugado por " + cliente.getNome() +
                " por " + dias + " dias.";
    }

    public Carro getCarro() {
        return carro;
    }

    public void setCarro(Carro carro) {
        this.carro = carro;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }
}
