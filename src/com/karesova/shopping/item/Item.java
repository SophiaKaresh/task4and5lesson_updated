package com.karesova.shopping.item;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Item implements Comparable<Item>{//říkám že tyhle položky se budou řadit a musím definovat dle čeho
    //implements method - override dole
    private String description;
    private BigDecimal price;
    private LocalDateTime reservationTime;
    private boolean isOnStock;
    private int quantity;
    private Category category;

    public Item(String description, BigDecimal price, LocalDateTime reservationTime, boolean isOnStock, int quantity, Category category) {
        this.description = description;
        setPrice(price);
        this.reservationTime = reservationTime;
        this.isOnStock = isOnStock;
        this.quantity = quantity;
        this.category = category;
    }

    public Item(String description, BigDecimal price) {
        this(description, price, LocalDateTime.now(), true, 1, Category.FOOD);//enum volám pomocí tečky
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        if(price == null){
            throw new NullPointerException("Cena nesmí být null! "+ price);
        }
        if (BigDecimal.ZERO.compareTo(price) > 0){
            throw new ShoppingCartException("Cena nesmí být záporná! Zadáno: " + price);
        }
        this.price = price;
    }

    public LocalDateTime getReservationTime() {
        return reservationTime;
    }

    public void setReservationTime(LocalDateTime reservationTime) {
        this.reservationTime = reservationTime;
    }

    public boolean isOnStock() {
        return isOnStock;
    }

    public void setOnStock(boolean onStock) {
        isOnStock = onStock;
    }

    public int getQuantity() {
        return quantity;
    }


    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return description + " (" + price + " Kč) v čase: " + reservationTime;
    }

    @Override
    public int compareTo(Item other) {
        return this.description.compareTo(other.description);
        // výchozí řazení je tak, že porovnám popis položky s popisem druhé položky --> je dle popisu
    }
}
