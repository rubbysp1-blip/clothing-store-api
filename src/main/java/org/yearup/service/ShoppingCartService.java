package org.yearup.service;

import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ShoppingCartService
{

    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        List<CartItem> shoppingCarts = shoppingCartRepository.findByUserId(userId);

        ShoppingCart shoppingCart = new ShoppingCart();
        Map<Integer, ShoppingCartItem> cartItem = new HashMap<>();

        for (CartItem cart : shoppingCarts) {
            ShoppingCartItem shoppingCartItem = new ShoppingCartItem();
            shoppingCartItem.setProduct(productService.getById(cart.getProductId()));
            shoppingCartItem.setQuantity(cart.getQuantity());
            cartItem.put(cart.getProductId(), shoppingCartItem);
        }

        shoppingCart.setItems(cartItem);
        return shoppingCart;
    }

    // add additional methods here
    public ShoppingCart addItem(int userId, int productId){
        CartItem cartItem = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        Product existingProduct = productService.getById(productId);
        if(existingProduct == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }

        if (cartItem != null) {

            cartItem.setQuantity(cartItem.getQuantity() + 1);

        } else {
            cartItem = new CartItem();

            cartItem.setQuantity(1);
            cartItem.setUserId(userId);
            cartItem.setProductId(productId);
        }
        shoppingCartRepository.save(cartItem);
        return getByUserId(userId);

    }

    public ShoppingCart updateCart(int userId, int productId, int quantity)
    {
        CartItem cartItem = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if(quantity < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid request");
        }

        if(cartItem != null){
            cartItem.setQuantity(quantity);
            shoppingCartRepository.save(cartItem);
        }
        return getByUserId(userId);
    }

    @Transactional
    public ShoppingCart deleteCart(int userId)
    {
        shoppingCartRepository.deleteByUserId(userId);
        return getByUserId(userId);
    }
}
