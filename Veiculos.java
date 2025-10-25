// Autor: Jesus Eduardo Pereira Lima
// Webquest 2 – Programação II – UPE
// Tema: Modelando o Mundo Real com Orientação a Objetos em Java

// INFELIZMENTE EU ESTAVA EM UMA EQUIPE, MAS PESSOAS DO GRUPO AO QUE PARECE DESISTIRAM OU FORAM PARA OUTROS GRUPOS E FIQUEI SOZINHO, AGRADECERIA MUITO SE PODER ACEITAR MEU TRABALHO INDIVIDUAL.

import java.util.ArrayList;

class Veiculo {
    // Atributos privados
    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private double valor;

    // Construtor
    public Veiculo(String placa, String marca, String modelo, int ano, double valor) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valor = valor;
    }

    // Getters e Setters
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    // Método para calcular IPVA padrão (4%)
    public double calcularIpva() {
        return valor * 0.04;
    }

    // Método para exibir dados do veículo
    public String exibirDados() {
        return String.format("Placa: %s | Marca: %s | Modelo: %s | Ano: %d | Valor: %.2f | IPVA: %.2f",
                placa, marca, modelo, ano, valor, calcularIpva());
    }
}

// Classe Carro herda de Veiculo
class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String placa, String marca, String modelo, int ano, double valor, int numeroPortas) {
        super(placa, marca, modelo, ano, valor);
        this.numeroPortas = numeroPortas;
    }

    public int getNumeroPortas() { return numeroPortas; }
    public void setNumeroPortas(int numeroPortas) { this.numeroPortas = numeroPortas; }

    // IPVA para carro: 3.5%
    @Override
    public double calcularIpva() {
        return getValor() * 0.035;
    }

    @Override
    public String exibirDados() {
        return super.exibirDados() + " | Portas: " + numeroPortas;
    }
}

// Classe Moto herda de Veiculo
class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String placa, String marca, String modelo, int ano, double valor, int cilindradas) {
        super(placa, marca, modelo, ano, valor);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() { return cilindradas; }
    public void setCilindradas(int cilindradas) { this.cilindradas = cilindradas; }

    // IPVA para moto: 2.5%
    @Override
    public double calcularIpva() {
        return getValor() * 0.025;
    }

    @Override
    public String exibirDados() {
        return super.exibirDados() + " | Cilindradas: " + cilindradas;
    }
}

// Classe Caminhao herda de Veiculo
class Caminhao extends Veiculo {
    private double capacidadeCarga;

    public Caminhao(String placa, String marca, String modelo, int ano, double valor, double capacidadeCarga) {
        super(placa, marca, modelo, ano, valor);
        this.capacidadeCarga = capacidadeCarga;
    }

    public double getCapacidadeCarga() { return capacidadeCarga; }
    public void setCapacidadeCarga(double capacidadeCarga) { this.capacidadeCarga = capacidadeCarga; }

    // IPVA para caminhão: 2% até 5t, 3% acima de 5t
    @Override
    public double calcularIpva() {
        return getValor() * (capacidadeCarga <= 5 ? 0.02 : 0.03);
    }

    @Override
    public String exibirDados() {
        return super.exibirDados() + " | Capacidade de carga: " + capacidadeCarga + " toneladas";
    }
}

// Classe principal
public class Concessionaria {
    public static void main(String[] args) {
        // Lista de veículos
        ArrayList<Veiculo> veiculos = new ArrayList<>();

        // Adicionando carros
        veiculos.add(new Carro("ABC1234", "Toyota", "Corolla", 2020, 80000, 4));
        veiculos.add(new Carro("DEF5678", "Honda", "Civic", 2019, 75000, 4));
        veiculos.add(new Carro("GHI9012", "Ford", "Focus", 2021, 85000, 4));

        // Adicionando motos
        veiculos.add(new Moto("JKL3456", "Yamaha", "Fazer", 2022, 25000, 250));
        veiculos.add(new Moto("MNO7890", "Honda", "CG 160", 2023, 18000, 160));

        // Adicionando caminhões
        veiculos.add(new Caminhao("PQR1234", "Volvo", "FH", 2020, 200000, 6));
        veiculos.add(new Caminhao("STU5678", "Mercedes", "Axor", 2018, 180000, 4.5));

        // Exibindo todos os veículos
        for (Veiculo v : veiculos) {
            System.out.println(v.exibirDados());
        }
    }
}