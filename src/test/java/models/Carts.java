package models;

public class Carts {
    private String productId;
    private int quantity;

    public Carts(String productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public Carts(int quantity) {

        this.quantity = quantity;
    }


    public String getProductId() {

        return productId;
    }

    public void setProductId(String productId) {

        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {

        this.quantity = quantity;
    }
}
