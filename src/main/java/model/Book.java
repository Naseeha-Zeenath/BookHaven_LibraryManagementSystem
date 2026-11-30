package model;

import java.time.Year;

public class Book {

    private Integer id;
    private String title;
    private String isbn;
    private Integer year;
    private Integer quantity;
    private Integer availableQty;

    private Integer authorId;

    private String authorName;
    private String categoryName;

    public Book(Integer categoryId, String categoryName, String authorName, Integer authorId, Integer availableQty, Integer quantity, Integer year, String isbn, String title, Integer id) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.authorName = authorName;
        this.authorId = authorId;
        this.availableQty = availableQty;
        this.quantity = quantity;
        this.year = year;
        this.isbn = isbn;
        this.title = title;
        this.id = id;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Book() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getAvailableQty() {
        return availableQty;
    }

    public void setAvailableQty(Integer availableQty) {
        this.availableQty = availableQty;
    }

    public Integer getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Integer authorId) {
        this.authorId = authorId;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }
    private Integer categoryId;
}
