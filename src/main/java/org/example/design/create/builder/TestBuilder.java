package org.example.design.create.builder;

public class TestBuilder {
    public static void main(String[] args) {

        Product nike= new ProductBuilder(101, "Nike Shoe", 2999.0)
                .description("Lightweight running shoe")
                .discount(10.0)
                .rating(4.5)
                .seller("Nike Store")
                .build();


        Product adidas=new ProductBuilder(102, "Adidas Shoe", 1999.0)
                .build();// 👉 no optional fields

        Product puma = new ProductBuilder(103, "Puma Shoe", 2499.0)
                .discount(15.0)
                .build();   // 👉 only some optional fields


        System.out.println(nike);

        //  Build Product objects dynamically // real time in flipkart
       // discuss in FlipkartSearch  class




    }
}
