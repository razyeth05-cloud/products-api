package uk.ac.westminster.products_api.model;


// A PhysicalProduct IS-A Product because it represents a product with additional physical properties.
// A ShoppingCart is not a Product because it contains products rather than being a type of product.


import uk.ac.westminster.products_api.interfaces.Discountable;

public class PhysicalProduct extends Product implements Discountable {
    private double discountedPrice;
    private double weightKg;
    private String dimensions;

    public PhysicalProduct(){}

    public PhysicalProduct(Long id, String name, double price, double weightKg, String dimensions){
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    public double getWeightKg(){
        return weightKg;
    }

    public String getDimensions(){
        return dimensions;
    }

    @Override
    public String getSummary() {
        return "Physical: " + getName()
                + " | Weight: " + getWeightKg() + " kg";
    }

 //   The @Override annotation helps the compiler catch mistakes such as typos or incorrect method signatures,
    //   ensuring that the method correctly overrides one inherited from the parent class.

    @Override
    public void applyDiscount(double rate) {
        double capped = Math.min(rate, 0.20);
        discountedPrice = getPrice() * (1 - capped);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}
