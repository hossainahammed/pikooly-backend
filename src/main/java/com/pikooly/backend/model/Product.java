package com.pikooly.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Product Entity:
 * In Spring Boot JPA, the @Entity annotation maps this Java class
 * directly to a database table named "products".
 */
@Entity
@Table(name = "products")
public class Product {

    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    private String category;
    private Double price;
    private Double originalPrice;
    private Double rating;
    private Integer reviews;
    private String tag;
    private String img;

    @Column(length = 1000)
    private String desc;

    private Boolean isSameDay;
    private String relation;

    // Default No-Arg Constructor (Required by JPA/Hibernate to instantiate the object)
    public Product() {
    }

    // All-Args Constructor for convenient data seeding
    public Product(String id, String name, String category, Double price, Double originalPrice,
                   Double rating, Integer reviews, String tag, String img, String desc,
                   Boolean isSameDay, String relation) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.originalPrice = originalPrice;
        this.rating = rating;
        this.reviews = reviews;
        this.tag = tag;
        this.img = img;
        this.desc = desc;
        this.isSameDay = isSameDay;
        this.relation = relation;
    }

    // Getters and Setters (Standard Java encapsulation)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(Double originalPrice) {
        this.originalPrice = originalPrice;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Integer getReviews() {
        return reviews;
    }

    public void setReviews(Integer reviews) {
        this.reviews = reviews;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public Boolean getIsSameDay() {
        return isSameDay;
    }

    public void setIsSameDay(Boolean isSameDay) {
        this.isSameDay = isSameDay;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }
}
