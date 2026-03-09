import java.util.ArrayList;

public class ShoppingCart {

    ArrayList<Integer> items = new ArrayList<>();

    public void addItem(int price) {
        items.add(price);
    }

    public void removeItem(int price) {
        items.remove(Integer.valueOf(price));
    }

    public int calculateTotal() {
        int total = 0;

        for (int price : items) {
            total += price;
        }

        return total;
    }
} 
