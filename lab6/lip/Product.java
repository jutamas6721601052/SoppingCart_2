package lip;
public  final class Product {
    private final String productID;
    private final String productName;
    private final double productPrice;
    private void checkRep(){
    if (productID == null || productID.isEmpty()) {
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        }
        if (productName == null || productName.isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or empty");
        }
        if (productPrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
    }
    public Product(String ID,String Name,double Price){
    this.productID=ID;
    this.productName=Name;
    this.productPrice=Price;
    checkRep();
    }
    public double getPrice(){
        return this.productPrice;
    }
    public String getId(){
        return this.productID;
    }
    public String getName(){
        return this.productName;
    }
    public boolean equals(Product obj){
    if (this == obj) return true;
        if (!(obj instanceof Product)) return false;
    Product other = (Product)obj;
        return productID.equals(other.productID);
    }
}
