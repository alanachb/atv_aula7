public class Main {
    
    public static void testarMovimento(Veiculo v) {
        v.mover();
    }

    public static void main(String[] args) {

        Veiculo v1 = new Carro();
        Veiculo v2 = new Bicicleta();

        testarMovimento(v1);
        testarMovimento(v2);

        testarMovimento(new Carro());
        testarMovimento(new Bicicleta());
    }
}