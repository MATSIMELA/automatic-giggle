package pages;
import com.microsoft.playwright.Page;

public class HomePage {
    private final Page page;
    private final String inventoryContainer = ".inventory_list";
    private final String firstAddToCartBtn = "(//button[contains(text(),'ADD TO CART')])[1]";
    private final String cartIcon = ".shopping_cart_link";

    public HomePage(Page page) { this.page = page; }

    public boolean isInventoryDisplayed() { return page.isVisible(inventoryContainer); }

    public void addFirstItemToCart() { page.click(firstAddToCartBtn); }

    public void openCart() { page.click(cartIcon); }
}
