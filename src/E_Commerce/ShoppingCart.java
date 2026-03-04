package E_Commerce;

import java.util.*;

public class ShoppingCart {
	 
    ArrayList<Products> products = new ArrayList<>();
    HashMap<Products, Integer> cart = new HashMap<>();
 
    public void addProduct(int id, String name, double price) {
        products.add(new Products(id, name, price));
    }
 
    public void addToCart(int id, int quantity) {
 
        for(Products p : products) {
 
            if(p.id == id) {
                cart.put(p, quantity);
            }
        }
    }
 
    public void displayCart() {
 
        double total = 0;
 
        for(Map.Entry<Products,Integer> e : cart.entrySet()) {
 
            Products p = e.getKey();
            int qty = e.getValue();
 
            double price = p.price * qty;
 
            System.out.println(p.name + " Qty:" + qty + " Price:" + price);
 
            total += price;
        }
 
        System.out.println("Total Price = " + total);
    }
 
    public static void main(String[] args) {
 
        ShoppingCart s = new ShoppingCart();
 
        s.addProduct(1,"Laptop",50000);
        s.addProduct(2,"Mouse",500);
        s.addProduct(3,"Keyboard",1000);
 
        s.addToCart(1,1);
        s.addToCart(2,2);
        s.addToCart(3,1);
 
        s.displayCart();
    }
}