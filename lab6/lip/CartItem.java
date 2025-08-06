package lip;

public class CartItem {
    private final Product product;
    private int quantity;
    public Object productPrice;
    private void checkRep(){
    if(product==null) throw new RuntimeException("The product is null.");
    if(quantity>0) throw new RuntimeException("The quantity is less than 0.");
    }
    public CartItem(Product product,int quantity){
    this.product=product;
    this.quantity=quantity;
    checkRep();
    }
    public Product getProduct(){
        return this.product;
    }
    public int getquatity(){
        return this.quantity;
    }
    public void increaseQuantity(int amount){
    this.quantity+=amount;
    checkRep();
    }
}
