package lab5;

import java.util.ArrayList;

public class ShoppingBasket {
	ArrayList<ShoppingBasketItem> shoppingBasket = new ArrayList<>();

	void add(ShoppingBasketItem item) {
		shoppingBasket.add(item);
	}
}
