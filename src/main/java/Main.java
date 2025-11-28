import model.Apple;
import model.Food;
import model.Meat;
import service.ShoppingCart;

import static model.constants.Colour.COLOUR_GREEN;
import static model.constants.Colour.COLOUR_RED;

public class Main {
    public static void main(String[] args) {
        Food meat = new Meat(5, 100.0, false);
        Food redApple = new Apple(10, 50.0, COLOUR_RED, true);
        Food greenApple = new Apple(8, 60.0, COLOUR_GREEN, true);

        Food[] items = {meat, redApple, greenApple};

        ShoppingCart shoppingCart = new ShoppingCart(items);

        System.out.printf("Общая сумма товаров без скидки: %s%n", shoppingCart.getTotalSumFull());
        System.out.printf("Сумма с учётом скидки: %s%n", shoppingCart.getTotalSumWithDiscount());
        System.out.printf("Сумма вегетарианских продуктов: %s%n", shoppingCart.getTotalSumVegetarian());
    }
}