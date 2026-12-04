
class Order {

    private int orderId;
    private double amount;
    private String pincode;
    private boolean stockAvailable;
    private boolean couponExpired;
    private String paymentMode;

    public Order(int orderId, double amount,
                 String pincode, boolean stockAvailable,
                 boolean couponExpired, String paymentMode) {

        this.orderId = orderId;
        this.amount = amount;
        this.pincode = pincode;
        this.stockAvailable = stockAvailable;
        this.couponExpired = couponExpired;
        this.paymentMode = paymentMode;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPincode() {
        return pincode;
    }

    public boolean isStockAvailable() {
        return stockAvailable;
    }

    public boolean isCouponExpired() {
        return couponExpired;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId +
               ", Amount: " + amount +
               ", Payment: " + paymentMode;
    }
}