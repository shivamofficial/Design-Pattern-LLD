package org.example.design.create.builder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FlipkartSearch {
    public static void main(String[] args) {

        List<Map<String,Object>> dbResult=new ArrayList<>();

        Map<String,Object> nike= new HashMap<>();
        nike.put("id", 101);
        nike.put("name", "Nike Shoe");
        nike.put("price", 2999.0);
        nike.put("description", "Lightweight running shoe");
        nike.put("discount", 10.0);
        nike.put("rating", 4.5);
        nike.put("seller", "Nike Store");
        dbResult.add(nike);

        Map<String, Object> adidas = new HashMap<>();
        adidas.put("id", 102);
        adidas.put("name", "Adidas Shoe");
        adidas.put("price", 1999.0);
        dbResult.add(adidas); // no optional fields

        Map<String, Object> puma = new HashMap<>();
        puma.put("id", 103);
        puma.put("name", "Puma Shoe");
        puma.put("price", 2499.0);
        puma.put("discount", 15.0);
        puma.put("rating", 4.2);
        dbResult.add(puma);

        //  Build Product objects dynamically

        List<Product>products= new ArrayList<>();


        for(Map<String,Object> row:dbResult)
        {
            ProductBuilder builder=new ProductBuilder(
                    (int) row.get("id"),
                    (String) row.get("name"),
                    (double)row.get("price")

            );

            if (row.containsKey("description"))
                builder.description((String) row.get("description"));
            if (row.containsKey("discount"))
                builder.discount((double) row.get("discount"));
            if (row.containsKey("rating"))
                builder.rating((double) row.get("rating"));
            if (row.containsKey("seller"))
                builder.seller((String) row.get("seller"));
            products.add(builder.build());
        }
        // Print all products
        for (Product p : products) {
            System.out.println(p);
        }
    }
}
