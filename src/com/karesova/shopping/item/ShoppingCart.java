package com.karesova.shopping.item;

import java.io.*;
import java.math.BigDecimal;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ShoppingCart {
    private List<Item> items = new ArrayList<>();
    private String owner;

    public ShoppingCart(String owner){
        this.owner = owner;
    }

    public void addItem(Item item){
        items.add(item);
    }

    public Item getItem(int index){
        return items.get(index);
    }


    public List<Item> getAllItems(){
        return new ArrayList<>(items); //tímto new ArrayList mu dám kopii a neovlivní můj seznam - jinak bych nepoznala
        //co kdo měnil apod
    }

    public void sortItems(){
        items.sort(Comparator.comparing(Item :: getDescription));//aby věděl dle čeho řadit
    }

    public void sortItems(Comparator<Item> comparator){
        //items.sort(comparator); --> toto by bylo kdybych neměla Comparable v items
        items.sort(null);
    }

    // region Práce se soubory (region je, aby to šlo sbalit)
    public void loadContentFromFile(String fileName, String delimiter) throws ShoppingCartException {
        final int NUMBER_OF_PARTS_ON_LINE = 6;
        int lineNumber = 0;

        items.clear();//když načítám ze souboru, tak všechny ostatní položky vyhodím - pokud to chci

        try (Scanner scanner = new Scanner(new BufferedReader(new FileReader(fileName)))) {// umí převádět textové soubory
            // textových typů na objekty.. BufferedReader pomáhá k lepšímu čtení souboru
            while (scanner.hasNextLine()){//když je v souboru další řádek, tak ho vypiš
                lineNumber++;
                String line = scanner.nextLine();
                String[] parts = line.split(delimiter);//rozdělení řádků na bloky - pole textu(seznam),posloupnost souboru
                if (parts.length != NUMBER_OF_PARTS_ON_LINE){
                    throw new ShoppingCartException(
                            "Nesprávný počet položek na řádku číslo:  " + lineNumber + "\n" + line
                                    + "\nOčekáváno: " + NUMBER_OF_PARTS_ON_LINE + " , skutečně: " + parts.length);
                }
                Item item = parseLine(parts, lineNumber,line);//nová metoda protože nechci tak dlouhou jednu metodu
                addItem(item);
            }
        } catch(FileNotFoundException e){
            throw new ShoppingCartException(
                    "Soubor " + fileName +" nebyl nalezen\n" + e.getLocalizedMessage());//napíše
            //tam to e.getLocalizedMessage původní zprávu chyby, pro lepší pochopení
        }//u try jsou tady kulaté závorky, aby se soubor při chybě případně uzavřel
    }

    private Item parseLine(String[] parts, int lineNumber, String line) throws ShoppingCartException{
       String isOnStockString = parts[5].toLowerCase();
        if (!"ano".equals(isOnStockString) && ! "ne".equals(isOnStockString)){
            throw new ShoppingCartException("Chybná hodnota pro dostupnost na řádku číslo: "+
                    lineNumber + "\n" + line + "\n" + "\nOčekáváno: ano/ne, skutečně: " + parts[5]);
        }
        try {
            String description = parts[4];
            BigDecimal price = new BigDecimal(parts[1]);
            LocalDateTime reservationTime = LocalDateTime.parse(parts[0]);
            boolean isOnStock = "ano".equals(isOnStockString);
            int quantity = Integer.parseInt(parts[2]);
            Category category = Category.valueOf(parts[3].toUpperCase());

            return new Item(description, price, reservationTime, isOnStock, quantity, category);
        }catch (NumberFormatException e) {
            throw new ShoppingCartException("Chybný formát na řádku číslo: " + lineNumber
                    + "\n" + line + "\n" + e.getLocalizedMessage());
        } catch (DateTimeException e) {
            throw new ShoppingCartException("Chybný formát data na řádku číslo " + lineNumber +
                    "n" + line + "\n" + e.getLocalizedMessage());
        } catch(IllegalArgumentException e ){
            throw new ShoppingCartException("Chybná kategorie na řádku číslo: " + lineNumber +
                    "\n" + line + "\n" + e.getLocalizedMessage());
        }catch (Exception e){//kdybych na něco zapomněla, tak ať to raději napíše tuto chybu než nic
            throw new ShoppingCartException("Chyba při zpracování řádku číslo: "+lineNumber +
                    "\n" + line + "\n" + e.getLocalizedMessage());
        }
    }

    public void saveContentToFile(String fileName, String delimiter) throws ShoppingCartException{
        try(PrintWriter writer = new PrintWriter(new BufferedWriter(
                new FileWriter(fileName)))){
            for(Item item: items){
                String isOnStockString = item.isOnStock() ?"ano" : "ne";
                String line = item.getReservationTime() + delimiter +
                        item.getPrice() + delimiter + item.getQuantity()+
                        delimiter + item.getCategory().name() + delimiter + item.getDescription()+
                        delimiter+isOnStockString;
                writer.println((line));
            }
        }catch (IOException e){
            throw new ShoppingCartException("Chyba při načítání do souboru ! "+fileName+
                    ":\n"+e.getLocalizedMessage());
        }
    }


    //endregion
    @Override
    public String toString(){
        return "Košík zákazníka: " + owner + ":\n" + items;
    }
}
