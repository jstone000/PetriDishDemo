package discount;

public class HalfOffDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        return amount - (amount * 0.50);
    }
}
