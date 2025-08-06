package lip;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart{
    List<CartItem> items = new ArrayList<>();
    PricingService pricingService;
    ProductCatalog productCatalog;
    public ShoppingCart() {
        this.items = new ArrayList<>();
        this.pricingService = new PricingService();
        this.productCatalog = new ProductCatalog();
        checkRep();
    }
    public ShoppingCart(PricingService pricingService, ProductCatalog productCatalog) {
        this.pricingService = pricingService;
        this.productCatalog = productCatalog;
        checkRep();
        
        }

    private void checkRep() {
        
        if (items == null) {
            throw new IllegalStateException("Items list cannot be null.");
        }
        for (int i = 0; i < items.size(); i++) {
            for (int j = i + 1; j < items.size(); j++) {
                if (items.get(i).getProduct().equals(items.get(j).getProduct())) {
            throw new IllegalStateException("Duplicate products found in shopping cart.");
            }
        }
    }
        for (CartItem item : items) {
            if (item == null || item.getProduct() == null || item.getquatity() <= 0) {
                throw new IllegalStateException("Invalid CartItem found in shopping cart.");
            }
        }
        if (pricingService == null || productCatalog == null) {
            throw new IllegalStateException("PricingService and ProductCatalog cannot be null.");
        }
}

    public void addItem(String productId, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        Product product = productCatalog.findByID(productId);
        if (product != null && quantity > 0) {
            CartItem existingItem = findItemInCart(product);
            if (existingItem != null) {
                existingItem.increaseQuantity(quantity);
            } else {
                items.add(new CartItem(product, quantity));
            }
        }
        checkRep();
    }

    public void removeItem(String productId) {
        Product product = productCatalog.findByID(productId);
        if (product != null) {
            CartItem itemToRemove = findItemInCart(product);
            if (itemToRemove != null) {
                items.remove(itemToRemove);
            } else {
                throw new IllegalArgumentException("Item not found in cart.");
            }
        }
    }

    public double getTotalPrice() {
        double total = 0.0;
        for (CartItem item : items) {
            total += pricingService.calculateItemPrice(item);
        }
        return total;
    }
    
    private CartItem findItemInCart(Product product) {
        for (CartItem item : items) {
            if (item.getProduct().equals(product)) {
                return item;
            }
        }
        return null;
    }
    public int getItemCount() {
        return items.size();
    }
    public void clearCart() {
        items.clear();
        checkRep(); 
    }
}
