package model;

import java.util.Objects;

import static model.constants.Colour.COLOUR_RED;
import static model.constants.Discount.DISCOUNT_SIZE;
import static model.constants.Discount.DISCOUNT_SIZE_COLOUR;

public class Apple extends Food {
    private final String colour;

    public Apple(Integer amount, Double price, String colour, Boolean isVegetarian) {
        super(amount, price, isVegetarian);
        this.colour = colour;
    }

    @Override
    public Double getDiscount() {
        return Objects.equals(colour, COLOUR_RED) ?
                DISCOUNT_SIZE_COLOUR : DISCOUNT_SIZE;
    }
}

