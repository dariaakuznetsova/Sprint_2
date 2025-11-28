package service;

import model.Food;

public class ShoppingCart {
    private Food[] items;

    public ShoppingCart(Food[] items) {
        this.items = items;
    }

    public Double getTotalSumFull() {
        double sumFull = 0.0;
        for (Food food : items) {
            sumFull += food.getPrice() * food.getAmount();
        }
        return sumFull;
    }

    public Double getTotalSumWithDiscount() {
        double sumWithDiscount = 0.0;
        for (Food food : items) {
            sumWithDiscount += (food.getPrice() - discountSum(food)) * food.getAmount();
        }
        return sumWithDiscount;
    }

    public Double getTotalSumVegetarian() {
        double sumVegetarian = 0.0;
        for (Food food : items) {
            if (food.getVegetarian()) {
                sumVegetarian += (food.getPrice() * food.getAmount());
            }
        }
        return sumVegetarian;
    }

        private double discountSum(Food food) {
        return food.getPrice() / 100 * food.getDiscount();
    }
}
