public class Principal {
    public static void main(String[] args) {


        Livro hp = new Livro(
                "Harry Potter e o Prisioneiro de Askaban",
                "JK",
                220,
                "Ficção"
        );

        System.out.println(hp.getCriacao());
    }
}
