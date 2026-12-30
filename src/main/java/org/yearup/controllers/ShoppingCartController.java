package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
@PreAuthorize("isAuthenticated()")
@CrossOrigin
public class ShoppingCartController
{
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    @GetMapping("")
    public ShoppingCart getCart(Principal principal)
    {
        String userName = principal.getName();

        User user = userService.getByUserName(userName);
        int userId = user.getId();

        return shoppingCartService.getByUserId(userId);
    }

    @PostMapping("/products/{id}")
    public ResponseEntity<ShoppingCart> addToCart(Principal principal, @PathVariable int id )
    {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        ShoppingCart added = shoppingCartService.addItem(userId, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(added);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ShoppingCart> updateProductQuantity(Principal principal, @PathVariable int id, @RequestBody ShoppingCartItem cartItem)
    {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        ShoppingCart updatedCart = shoppingCartService.updateCart(userId, id, cartItem.getQuantity());

        if (updatedCart == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(updatedCart);
    }

    @DeleteMapping("")
    public ResponseEntity<ShoppingCart> deleteCartItems(Principal principal)
    {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        if (shoppingCartService.getByUserId(userId) == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);


        return ResponseEntity.ok(shoppingCartService.deleteCart(userId));
    }
}
