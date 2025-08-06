package lip;

public class BogoDiscountStrategy implements DiscountStrategry{

    @Override
    public double calculatePrice(CartItem item) {
        if(item.getquatity()%2==0) return item.getProduct().getPrice()*item.getquatity()/2;
                else return item.getProduct().getPrice()*(item.getquatity()+1)/2; 
}
}