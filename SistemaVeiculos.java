package Lista11;

public class SistemaVeiculos {
    public static void main(String[] args) {

        Veiculo carro = new Carro("Hyundai", "HB20", 2025);
        Veiculo moto = new Moto("Yamaha", "YBR 150 Factor", 2019);
        Veiculo caminhao = new Caminhao("Mercedes", "L-1218 EL", 2021);

        carro.exibirDetalhes();
        carro.acelerar();
        System.out.println();

        moto.exibirDetalhes();
        moto.acelerar();
        System.out.println();

        caminhao.exibirDetalhes();
        caminhao.acelerar();
    }
}

