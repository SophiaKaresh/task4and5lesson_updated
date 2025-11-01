package com.karesova.shopping.item;

public enum Category {
    FOOD("jídlo"),
    CONSUMABLES("spotřební zboží"),
    OTHERS("ostatní"); //takto se dá vypsat, ale jen anglicky


    //atributy
    private String description;


    Category(String description){ //nemohu dát public... nazvu konsttruktor jen takto
      this.description = description;
    }

    public String getDescription(){
        return description;
    }

    @Override//přepsat
    public String toString() {
        return description; //tohle mi pomůže, že při vypsání dojde přímo k překladu -->
        // použije description
    }
}
