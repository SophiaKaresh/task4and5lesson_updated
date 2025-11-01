import com.karesova.shopping.item.Item;
import com.karesova.shopping.item.ShoppingCart;
import com.karesova.shopping.item.ShoppingCartException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;

public class Main {
    // běžně se do metod main nedávají dva mainy.. tohle je jen pro objasnění či se dělá třeba dočasně - do produkčního
    //kodu se takto zapomenuté metody nedávají
    final static String DELIMITER = ";";
    final static String FILE_NAME = "resources/cart.txt";

    public static void main(String[] args){
        ShoppingCart cart = new ShoppingCart("Jan Novák");
        try {
            cart.loadContentFromFile(FILE_NAME,DELIMITER);
            for (Item item : cart.getAllItems()){
                System.out.println(item);
            }

        } catch (ShoppingCartException e){
            System.err.println("Chyba při načítání souboru: " + e.getMessage());
        }

        //zkusíme přidat data:
        try{
            cart.addItem(new Item("Banán", BigDecimal.valueOf(12.5)));
        }catch(ShoppingCartException e){
            throw new RuntimeException("Chyba aplikace: " + e);
        }
        //zkusíme data zase uložit do souboru:
        try {
            cart.saveContentToFile(FILE_NAME,DELIMITER);
        } catch (ShoppingCartException e){
            System.err.println("Chyba při ukládání souboru: " + e.getMessage());
        }

    }




    //Hlídané a nehlídané výjimky
    public static void mainLesson4 (String[] args){
        Item item = new Item("Sample item",new BigDecimal(10.99));
        try {
            //pokud nastavím do atributu BigDecimal -, tak k dalšímu nastavení se už nedostanu
            item.setPrice(new BigDecimal(-15.34));
        } catch(ShoppingCartException e) {
            System.err.println("Chyba při nastavování ceny: " + e.getMessage());
        }
        System.out.println("Toto se vypíše určitě!");
        System.out.println("Kategorie položky: " + item.getCategory());

        ShoppingCart cart = new ShoppingCart("Jan Novák");
        try {
            cart.addItem(new Item("chléb", new BigDecimal(27.50)));
            cart.addItem(new Item("maso", new BigDecimal(400.50)));
            cart.addItem(new Item("rohlík", new BigDecimal(2.50)));
            cart.addItem(new Item("houska", new BigDecimal(1.50)));
            cart.addItem(new Item("banán", new BigDecimal(7.50)));
            System.out.println(cart);
            cart.sortItems();
            System.out.println("Po seřazení: ");
            System.out.println(cart);
            cart.sortItems(Comparator.comparing(Item::getPrice).reversed());
            System.out.println("Po seřazení podle ceny: "+cart);
        } catch(ShoppingCartException e){
            throw new RuntimeException();
        }
    }
}