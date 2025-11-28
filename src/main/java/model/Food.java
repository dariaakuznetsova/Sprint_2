package model;

import static model.constants.Discount.DISCOUNT_SIZE;

public abstract class Food implements Discountable {
    protected Integer amount;
    protected Double price;
    protected Boolean isVegetarian;

    protected Food(int amount, double price, boolean isVegetarian) {
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    @Override
    public Double getDiscount() {
        return DISCOUNT_SIZE;
    }

    public Integer getAmount() {
        return amount;
    }

    public Double getPrice() {
        return price;
    }

    public Boolean getVegetarian() {
        return isVegetarian;
    }
}
