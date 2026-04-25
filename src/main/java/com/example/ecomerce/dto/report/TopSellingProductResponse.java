package com.example.ecommerce.dto.report;

public class TopSellingProductResponse {

    private Long productId;
    private String productName;
    private String category;
    private Long totalQuantitySold;

    public TopSellingProductResponse() {
    }

    public TopSellingProductResponse(Long productId, String productName, String category, Long totalQuantitySold) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.totalQuantitySold = totalQuantitySold;
    }

    public Long getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public Long getTotalQuantitySold() {
        return totalQuantitySold;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setTotalQuantitySold(Long totalQuantitySold) {
        this.totalQuantitySold = totalQuantitySold;
    }
}