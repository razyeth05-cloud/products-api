package uk.ac.westminster.products_api.interfaces;

public interface Discountable {
    void applyDiscount(double rate);
    double getDiscountedPrice();
}

// Both classes compile even though their applyDiscount methods contain different code
// because the interface fixes only the method signature (name, parameters and return type),
// not the body, so each class can implement it with its own logic.