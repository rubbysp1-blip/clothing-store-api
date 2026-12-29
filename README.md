# Debugging Clothing Store

This project involved debugging an existing application to
identify and resolve issues affecting its functionality.

## Features

- User can choose type of category to sort clothing options.
- Admin can update, delete and insert products (Admin Only).

## How to run it

1. Clone the repository and open it in IntelliJ
2. Add the database script 
3. Add DB_PASSWORD
4. Run `ECommerceApplication.java`

## Screenshots

![The home screen](images/category-list.jpg)

![Another screen](images/updated-product.png)

## Interesting code

This code is interesting to me because it made think about what 
arguments that were needed. Also made me pay more attention to 
what is written in the JSON body request is important and it has to match 
the annotation data type have to match.

```java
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
```

## Author

Ruby Santos, Year Up Java Academy