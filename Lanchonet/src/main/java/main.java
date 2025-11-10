/**
 *
 * @author josej
 */
public class main {
    public static void main(String[] args) {

        Item item1 = new Item("Maçã", 6.99, 1);
        Item item2 = new Item("Banana", 7.99, 2);
        Item item3 = new Item("Contra Filé", 23.99, 3);
        Item item4 = new Item("Coca Cola", 9.00, 4);

        carrinho c = new carrinho();

        c.adicionarItem(item2);
        c.adicionarItem(item1);
        c.adicionarItem(item3);
        c.adicionarItem(item4);

        System.out.println("Itens no Carrinho:");
        item1.apresentar();
        item2.apresentar();
        item3.apresentar();
        item4.apresentar();

        c.calcularPreco();
    }
}
