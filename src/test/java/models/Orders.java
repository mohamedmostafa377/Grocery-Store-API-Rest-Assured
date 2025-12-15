package models;

public class Orders {
    private String customerName;
    private String cartId;

    public Orders(String cartId,String customerName ) {
        this.cartId = cartId;
        this.customerName = customerName;

    }
    public Orders( String customerName) {

        this.customerName = customerName;
    }

    public String getCartId() {
        return cartId;
    }

    public void setCartId(String cartId) {
        this.cartId = cartId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }



}
