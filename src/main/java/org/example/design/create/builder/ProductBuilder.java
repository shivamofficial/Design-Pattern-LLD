package org.example.design.create.builder;

public class ProductBuilder {

    int id;
    String name;
    double price;

    // optional fields
    String description;
    double discount;
    double rating;
    String seller;

    public ProductBuilder(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }


    // Setter methods return the Builder itself (method chaining)


    public ProductBuilder description(String description)
    {
        this.description=description;
        return this;
    }

    public ProductBuilder discount(double discount)
    {
        this.discount=discount;
        return this;
    }



    public ProductBuilder rating(double rating) {
        this.rating = rating;
        return this;
    }

    public ProductBuilder seller(String seller) {
        this.seller = seller;
        return this;
    }

    public Product build()
    {
        return new Product(this);
    }


}
