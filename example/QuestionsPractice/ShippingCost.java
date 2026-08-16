package org.example.QuestionsPractice;

public class ShippingCost {
    public void Ship_cost(int amount){
        if(amount>=100){
            System.out.println("No shipping cost applied.");
        } else if (amount>50 && amount<99) {
            System.out.println("Shipping cost is $5.");
        } else {
            System.out.println("Shipping cost is $10.");
        }
    }
}
