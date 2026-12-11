package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.List;

/** A bucket of packs. */
public class FlowerBucket implements Item {
    private final List<FlowerPack> packs = new ArrayList<>();

    public void add(FlowerPack pack) {
        if (pack == null) {
            throw new IllegalArgumentException("Pack cannot be null");
        }
        packs.add(pack);
    }

    /** Returns an unmodifiable copy of the packs. */
    public List<FlowerPack> getPacks() {
        return List.copyOf(packs);
    }

    /** Law of Demeter: ask each pack for its price instead of reaching into its flower. */
    @Override
    public double getPrice() {
        return packs.stream().mapToDouble(FlowerPack::getPrice).sum();
    }

    @Override
    public String getDescription() {
        return "Flower bucket";
    }
}
