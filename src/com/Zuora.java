package com;

import java.util.HashMap;
import java.util.List;

public class Zuora {
//electronic
    //Laptop
        //Macbook

    //Client--> 2 things
    //1. List the product including. catalogId,--> output as list of product,
    //Catalog - category(Latop,) and Product(Macbook, Lenova)
    //2. Get the bread style product --> Electron/Laptop/macbook
    // given a ProductId--> style

//1. java Classes
//Data Model :
//category: id, categoryname,subcategory
// Product: id, Name, quantity, price,


//
static HashMap<String, Category> categories = new HashMap<>();

class ProductCatalog{
    //Lsit product catalog. Input will be catrgory,subcategory and product details --> return categoryId, and ProductId


    public HashMap<String, Category> createProdctCatalog(){

        return categories;
    }
}

    public static void main(String arg[]){
    //int categoryId, String categoryName, Product product, Category subCategory) {
    Product p1 = new Product(101, "mac");
    Product p2 = new Product(102, "lenova");

    Category subCat = new Category(1001,"laptop",p1, null );
        subCat.addProduct(p1);
        subCat.addProduct(p2);

    Category cat = new Category(1002,"electronic",null,subCat);

    //1. List product catalog
    String client1= "client1";
    categories.put(client1, cat);

    //Client1 category
    Category clientCategory =  categories.get("client1");
    //

    //Get the product details - 101
    //Product inputProdct = new Product(101,null);
    String category = clientCategory.getCategoryName();
    String Subcategory = clientCategory.subCategory.getCategoryName();
    Product getProduct = clientCategory.subCategory.getProduct(101);

    }
}
class Category{
    int categoryId;
    String categoryName;
    Product product;

    Category subCategory;

    HashMap<Integer, Product> products = new HashMap<>();

    void addProduct(Product product){
        products.put(product.getProductId(), product);

    }
    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Product getProduct(int productId) {
        return products.get(productId);
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Category getSubCategory() {
        return subCategory;
    }

    public void setSubCategory(Category subCategory) {
        this.subCategory = subCategory;
    }




    public Category(int categoryId, String categoryName, Product product, Category subCategory) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.product = product;
        this.subCategory = subCategory;
    }



}
class Product{
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String productName) {
        ProductName = productName;
    }

    public Product(int productId, String productName) {
        this.productId = productId;
        ProductName = productName;
    }

    int productId;
    String ProductName;
}
