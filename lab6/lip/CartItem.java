package lip;

public abstract class CartItem {
    private final Product product;
    private int quantity;
    private void checkRep(){
    if(product==null) throw new RuntimeException("The product is null.");
    if(quantity>0) throw new RuntimeException("The quantity is less than 0.");
    }
    public CartItem(Product product,int quantity){
    this.product=product;
    increaseQuantity(quantity);
    checkRep();
    }
    public void increaseQuantity(int amount){
    this.quantity=amount;
    checkRep();
    }
}
