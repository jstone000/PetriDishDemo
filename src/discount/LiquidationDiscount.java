package discount;

public class LiquidationDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        return amount - (amount * 0.75);

    }
}
