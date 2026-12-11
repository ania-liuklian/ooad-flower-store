package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/** Puts an item in a basket. */
public class BasketDecorator extends ItemDecorator {
    private static final double PRICE = 4;

    public BasketDecorator(Item item) {
        super(item);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + PRICE;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", in a basket";
    }
}
