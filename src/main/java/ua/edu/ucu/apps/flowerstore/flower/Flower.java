package ua.edu.ucu.apps.flowerstore.flower;

/** A single flower: sepal length, colour, price and type. */
public class Flower {
    private final FlowerType flowerType;
    private double sepalLength;
    private FlowerColor color;
    private double price;

    public Flower() {
        this(FlowerType.ROSE);
    }

    public Flower(FlowerType flowerType) {
        this.flowerType = flowerType;
    }

    /** Copy constructor. */
    public Flower(Flower other) {
        this.flowerType = other.flowerType;
        this.sepalLength = other.sepalLength;
        this.color = other.color;
        this.price = other.price;
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public void setSepalLength(double sepalLength) {
        if (sepalLength < 0) {
            throw new IllegalArgumentException("Sepal length cannot be negative: " + sepalLength);
        }
        this.sepalLength = sepalLength;
    }

    /** Returns the hex code of the colour, or null if no colour has been set. */
    public String getColor() {
        return color == null ? null : color.toString();
    }

    public void setColor(FlowerColor color) {
        if (color == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        this.price = price;
    }

    public FlowerType getFlowerType() {
        return flowerType;
    }
}
