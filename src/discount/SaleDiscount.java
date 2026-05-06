package discount;

public class SaleDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        return amount - (amount * 0.10);
    }
}
