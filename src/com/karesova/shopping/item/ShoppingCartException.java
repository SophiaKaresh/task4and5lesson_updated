package com.karesova.shopping.item;

public class ShoppingCartException extends RuntimeException {
   /* kdybych dala jen Exception bez Runtime je hlídaná a musí se napsat do metody za
    * závorku throws ShoppingCartException.. potom to hlídá try a catch při použití metody
    * u nehlídaných to try a catch nehlídá
    */
    public ShoppingCartException(String message) {
        super(message);
    }
}
