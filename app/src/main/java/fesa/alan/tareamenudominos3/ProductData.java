package fesa.alan.tareamenudominos3;

import java.util.ArrayList;
import java.util.List;

public class ProductData {
    public static final String CATEGORY_PIZZAS = "Pizzas";
    public static final String CATEGORY_POLLO = "Pollo";
    public static final String CATEGORY_ADICIONALES = "Adicionales";
    public static final String CATEGORY_BEBIDAS = "Bebidas";

    public static List<ProductItem> getProductsByCategory(String category) {
        List<ProductItem> filtered = new ArrayList<>();
        for (ProductItem item : getAllProducts()) {
            if (item.getCategory().equals(category)) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    public static int getFallbackImage(String category) {
        if (CATEGORY_POLLO.equals(category)) {
            return R.drawable.pollo;
        }
        if (CATEGORY_ADICIONALES.equals(category)) {
            return R.drawable.adicionales;
        }
        if (CATEGORY_BEBIDAS.equals(category)) {
            return R.drawable.bebidas;
        }
        return R.drawable.pizza;
    }

    private static List<ProductItem> getAllProducts() {
        List<ProductItem> products = new ArrayList<>();

        products.add(new ProductItem("Pizza Pepperoni", "Pepperoni, queso y salsa de tomate.", CATEGORY_PIZZAS, "peperoni.png", R.drawable.peperoni));
        products.add(new ProductItem("Domino's Especial", "Especialidad de la casa con imagen de la practica.", CATEGORY_PIZZAS, "dominos_especial.png", R.drawable.dominos_especial));
        products.add(new ProductItem("Pizza Especial", "Opcion familiar con ingredientes variados.", CATEGORY_PIZZAS, "especial_casa.jpeg", R.drawable.especial_casa));
        products.add(new ProductItem("Pizza Clasica", "Pizza familiar con salsa y queso.", CATEGORY_PIZZAS, "pizza.jpg", R.drawable.pizza));

        products.add(new ProductItem("Pollo", "Piezas de pollo para acompanar tu pizza.", CATEGORY_POLLO, "pollo.jpg", R.drawable.pollo));
        products.add(new ProductItem("Pollo Crujiente", "Porcion crujiente para compartir.", CATEGORY_POLLO, "pollo_crujiente.jpg", R.drawable.pollo_crujiente));

        products.add(new ProductItem("Adicionales", "Complemento para agregar al pedido.", CATEGORY_ADICIONALES, "adicionales.jpg", R.drawable.adicionales));
        products.add(new ProductItem("Adicional de la casa", "Ideal como acompanamiento.", CATEGORY_ADICIONALES, "adicional_1.jpg", R.drawable.adicional_1));

        products.add(new ProductItem("Refresco", "Bebida fria para acompanar el menu.", CATEGORY_BEBIDAS, "bebidas.jpg", R.drawable.bebidas));
        products.add(new ProductItem("Coca Cola", "Bebida individual.", CATEGORY_BEBIDAS, "cocacola.png", R.drawable.cocacola));
        products.add(new ProductItem("Sprait", "Bebida individual segun nombre del archivo original.", CATEGORY_BEBIDAS, "sprait.png", R.drawable.sprait));

        return products;
    }
}