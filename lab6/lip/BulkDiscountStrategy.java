package lip;

public class BulkDiscountStrategy implements DiscountStrategry{
    private final int minimumquantity;
    private final double discountPercentage;
    public BulkDiscountStrategy(int minimumquantity,double discountPercentage){
           this.minimumquantity=minimumquantity;
           this.discountPercentage=discountPercentage;
    }
    @Override
    public double calculatePrice(CartItem item) {
        if(item.getquatity()>=this.minimumquantity)
        return  item.getquatity()*item.getProduct().getPrice()*(1-discountPercentage);
        else return item.getquatity()*item.getProduct().getPrice();
}
}