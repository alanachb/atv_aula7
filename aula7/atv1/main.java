import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Forma> formas = new ArrayList<>();

        formas.add(new Retangulo(5.0, 3.0));
        formas.add(new Circulo(4.0));
        formas.add(new Retangulo(2.0, 6.0));
        formas.add(new Circulo(2.5));

        double somaAreas = 0.0;
        for (Forma f : formas) {
            somaAreas += f.area();
        }

        System.out.println("Soma das áreas = " + somaAreas);
    }
}