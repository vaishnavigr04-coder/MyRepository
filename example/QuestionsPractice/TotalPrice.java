package org.example.QuestionsPractice;

public class TotalPrice {

    public void total_price(String product,int MRP){

        double discount=0;

        if(MRP>=100){
            discount = MRP-(MRP*0.1);
            System.out.println("price= "+discount);
        }
        else if (MRP>=70&&MRP<100) {
            discount = MRP-(MRP*0.05);
            System.out.println("price= "+discount);
        }
        else{
            System.out.println("no discount applicable.");
        }
    }
}
