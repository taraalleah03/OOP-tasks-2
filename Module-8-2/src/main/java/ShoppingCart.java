import java.util.HashMap;

public class ShoppingCart {

    HashMap<String, Double> items;
    double total;

    public ShoppingCart() {
        items = new HashMap<>();
    }

    public void addItem(String item, double price) {
        items.put(item, price);
    }

    public int getItemCount() {
        return items.size();
    }

    public void removeItem(String item) {
        items.remove(item);
    }

    public double calculateTotal() {
        total = 0.0;
        for (Double price : items.values()) {
            total += price;
        }
        return total;
    }
}
