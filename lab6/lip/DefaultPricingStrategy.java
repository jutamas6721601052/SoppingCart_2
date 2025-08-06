package lip;

public class DefaultPricingStrategy implements DiscountStrategry{


    @Override
    public double calculatePrice(CartItem item){
    return item.getquatity()*item.getProduct().getPrice();
        //return item.increaseQuantity()*
}
}