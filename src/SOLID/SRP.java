package SOLID;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Product {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}


    class CartItem{
        private final Product product;
        private final int quantity;

        public CartItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public Product getProduct() {
            return product;
        }

        public int getQuantity() {
            return quantity;
        }
        public int addQuanity(int quantity){
            quantity+=quantity;
        }
    }

    class ShoppingCart{   // it has a Task of adding,deleting products in the cart
        private final List<CartItem> items=new ArrayList<>();

        public void addProduct(Product product){
            for(CartItem item : items){
                if(item.getProduct().getName().equals(product)){
                    item.addQuanity(quantity);
                    return;
                }
                else items.add(new CartItem(product,quantity));
            }
        }

        public void deleteProduct(String productName){
            items.removeIf(cartItem -> cartItem.getProduct().getName().equals(productName));

        }
        public List<CartItem> getItems() {
            return Collections.unmodifiableList(items);
        }
    }

    class CartCalculator{
        private static final double GST_RATE = 0.18;
        public double calculateSubtotal(ShoppingCart cart) {
            double subtotal = 0;
            for (CartItem item : cart.getItems()) {
                subtotal += item.getProduct().getPrice() * item.getQuantity();
            }
            return subtotal;
        }

        public double calculateFinalTotal(ShoppingCart cart, String couponCode) {
            double amount = calculateSubtotal(cart);
            if ("SAVE10".equals(couponCode)) {
                amount *= 0.90;
            }
            return amount + (amount * GST_RATE);
        }

    }
     class ShoppingCartDB{
        public void save(ShoppingCart cart){
            // Database Logic

            System.out.println("Cart Saved into Database");
        }

     }

public class SRP {

    public static void main(String[] args) {
        ShoppingCart cart=new ShoppingCart();
        cart.addProduct(new Product("Harpic",100));
        cart.addProduct(new Product("Kitkat",100));
        CartCalculator cartCalculator=new CartCalculator();
        cartCalculator.calculateSubtotal(cart);
        cartCalculator.calculateFinalTotal(cart,"SAVE10");
        ShoppingCartDB repo=new ShoppingCartDB();
        repo.save(cart);


        System.out.println("EXIT..");

    }

}
