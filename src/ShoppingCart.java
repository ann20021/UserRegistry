import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;


public class ShoppingCart {

    public static record CartItem (String category, String title, BigDecimal price, int quantity){

    }

    public static BigDecimal calculateTotal (List<CartItem> items, Map<String, BigDecimal> categoryDiscounts){

        if ((items == null)||(items.isEmpty())){
            return BigDecimal.ZERO;
        }

        BigDecimal total = BigDecimal.ZERO;

        for(CartItem item:items) {

            //как понять у чего вызывается метод, а у чего нет
            if ((item == null)||(item.quantity() <= 0)||(item.price() == null)){
                continue;
            }

            BigDecimal discount = categoryDiscounts == null
                    ? BigDecimal.ZERO
                    : categoryDiscounts.getOrDefault(item.category(), BigDecimal.ZERO);

            //что делает метод мультиплай умножает цену на количество? не проще руками через * написать?
            BigDecimal basePrice = item.price().multiply(BigDecimal.valueOf(item.quantity()));

            BigDecimal discountedPrice = basePrice.multiply(BigDecimal.ONE.subtract(discount));

            total = total.add(discountedPrice);
        }

        //тоже неизвестная конструкция через раундингмод
        return total.setScale(2, RoundingMode.HALF_UP);
    }



    public static void main(String[] args){

        //я правильно думаю, что стоит создавать динамические списки?
        List <CartItem> items = Arrays.asList(
                new CartItem("Products","Milk", new BigDecimal("75"), 1),
                new CartItem("Books","House", new BigDecimal("150"), 1),
                null,
                new CartItem("Toys","Cat", new BigDecimal("15"), 2),
                new CartItem("Products",null, new BigDecimal("50"), 3),
                new CartItem("Books","Toys", new BigDecimal("250"), -1)
        );

        Map<String, BigDecimal> categoryDiscount = Map.of(
          "Products", new BigDecimal("0.05"),
          "Books", new BigDecimal("0.20")
        );

        System.out.println(calculateTotal(items, categoryDiscount));
    }

}
