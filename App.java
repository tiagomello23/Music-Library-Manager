import javax.swing.JFrame;

public class App {
    public static void ItemInfo(Biblioteca item)
    {
        System.out.println("Item info: " + item.toString());
    }

    public static void main(String[] args) throws Exception {
        ItemInfo(new Biblioteca(10, 5));
        ItemInfo(new Publicacao(30, 2, "Livro", "Editora X"));
        ItemInfo(new Gravacao(20, 3, "Album", "CD"));
        ItemInfo(new Filme(50, 4, "Filme", "Blu-ray", "Diretor Y", 10, 07, 2025, "Distribuidor Z"));
        ItemInfo(new Software(40, 1, "Software", "DVD", 1, "Windows"));

        Janela janela = new Janela("Biblioteca");
        janela.setSize(500, 700);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);
        janela.setLocation(900, 200);
    }
}
