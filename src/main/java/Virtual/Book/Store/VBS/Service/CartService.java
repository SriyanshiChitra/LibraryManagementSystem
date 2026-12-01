package Virtual.Book.Store.VBS.Service;

import Virtual.Book.Store.VBS.DTO.Cart;
import Virtual.Book.Store.VBS.DTO.CartDTO;

public class CartService {
    private final CartDTO cartDTO;

    public CartService(CartDTO cartDTO) {
        this.cartDTO = cartDTO;
    }

    public Cart getCartByCustomerId(int customerId) {
        return cartDTO.findByCustomerId(customerId);
    }

    public Cart saveCart(Cart cart) {
        return cartDTO.save(cart);
    }
}
