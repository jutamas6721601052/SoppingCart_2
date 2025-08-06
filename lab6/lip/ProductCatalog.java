package lip;

import java.util.ArrayList;

public class ProductCatalog {
    ArrayList <Product> ProNameID;
    private void checkRep(){
    for (Product product : ProNameID) {
            if (product == null) {
                throw new IllegalStateException("Product in catalog cannot be null");
            }
        }
        for (int i = 0; i < ProNameID.size(); i++) {
            for (int j = i + 1; j < ProNameID.size(); j++) {
                if (ProNameID.get(i).equals(ProNameID.get(j))) {
                    throw new IllegalStateException("Duplicate product found in catalog");
                }
            }
        }
      }
    public void addProduct(Product product){
    ProNameID.add(product);
    checkRep();
    }
    public Product findByID(String productID){
    for(Product p : ProNameID){
       if(p.equals(productID)){
        return p;
       }
    }
    return null;
    //checkRep();
    }
}
