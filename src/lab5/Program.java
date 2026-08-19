package lab5;

import java.util.LinkedList;
import java.util.Queue;

public class Program {
	static Queue<ShoppingBasket> baskets = new LinkedList<>();

	public static void main(String[] args) {
		ShoppingBasket basket1 = new ShoppingBasket();
		ShoppingBasket basket2 = new ShoppingBasket();

		ShoppingBasketItem item1 = new ShoppingBasketItem("Milk", 1, 8);
		ShoppingBasketItem item2 = new ShoppingBasketItem("Bread", 3, 5);

		basket1.add(item1);
		basket2.add(item2);
		baskets.add(basket1);
		baskets.add(basket2);
		
		processBaskets();
	}

	static void processBaskets() {
		while (!baskets.isEmpty()) {
			ShoppingBasket shopping = baskets.poll();
			for (ShoppingBasketItem item : shopping.shoppingBasket) {
				System.out.println(item.getDetails());
			}
		}
	}

}
