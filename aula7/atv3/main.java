import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Arroz", 20.0, 2));
        produtos.add(new Produto("Feijão", 8.5, 5));
        produtos.add(new Produto("Macarrão", 4.0, 3));

        for (Produto p : produtos) {
            System.out.println(p); 
        }
    }
}