package Lista11;

public class Carro extends Veiculo {

    public Carro(String marca, String modelo, int ano) {
        super(marca, modelo, ano);
    }

    @Override
    public void acelerar() {
        System.out.println(modelo + " " + marca + " Está acelerando de 0 a 100 km/h em 9.8 segundos.");
    }
}