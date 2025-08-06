package lip;

import java.util.ArrayList;

public class PricingService {
   ArrayList<String> sku;
   ArrayList<DiscountStrategry> discountstrategy;
   public PricingService(){
    sku=new ArrayList<>();
    discountstrategy=new ArrayList<>();
   }
   public void addStrategy(String productId,DiscountStrategry promotion){
   if(!sku.equals(productId)){
   sku.add(productId);
   discountstrategy.add(promotion);
   }
   }
   public double calculateItemPrice(CartItem item){
   int index = sku.indexOf(item.getProduct().getId());
        if (index != -1) {
            DiscountStrategry strategy = discountstrategy.get(index);
            return strategy.calculatePrice(item);
        } else {
            return item.getProduct().getPrice()*item.getquatity();

        }
   }
   } 

