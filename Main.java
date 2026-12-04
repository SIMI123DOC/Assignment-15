
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

class Main {

    public static void main(String[] args) {

        List<Order> orders = new ArrayList<>();

        // Creating 10 orders
        orders.add(new Order(101, 1000, "629001", true, false, "UPI"));
        orders.add(new Order(102, 0, "629002", true, false, "CARD"));
        orders.add(new Order(103, 2000, "12345", true, false, "UPI"));
        orders.add(new Order(104, 1500, "629004", false, false, "COD"));
        orders.add(new Order(105, 3000, "629005", true, true, "CARD"));
        orders.add(new Order(106, 2500, "629006", true, false, "CASH"));
        orders.add(new Order(107, 500, "629007", true, false, "CARD"));
        orders.add(new Order(108, 800, "629008", true, false, "COD"));
        orders.add(new Order(109, 1200, "1234", true, false, "UPI"));
        orders.add(new Order(110, 400, "629010", true, true, "UPI"));

        // 1. Five Predicate rules

        Predicate<Order> amountValid =
                o -> o.getAmount() > 0;

        Predicate<Order> pincodeValid =
                o -> o.getPincode() != null &&
                     o.getPincode().matches("\\d{6}");

        Predicate<Order> stockAvailable =
                o -> o.isStockAvailable();

        Predicate<Order> couponExpired =
                o -> o.isCouponExpired();

        Predicate<Order> couponValid =
                couponExpired.negate();

        // Using OR
        Predicate<Order> upi =
                o -> "UPI".equals(o.getPaymentMode());

        Predicate<Order> card =
                o -> "CARD".equals(o.getPaymentMode());

        Predicate<Order> cod =
                o -> "COD".equals(o.getPaymentMode());

        Predicate<Order> paymentAllowed =
                upi.or(card).or(cod);

        // 2. Combining all conditions using AND

        Predicate<Order> validOrder =
                amountValid
                .and(pincodeValid)
                .and(stockAvailable)
                .and(couponValid)
                .and(paymentAllowed);

        // 3. Stream filter

        List<Order> validOrders =
                orders.stream()
                      .filter(validOrder)
                      .collect(Collectors.toList());

        System.out.println("VALID ORDERS");

        validOrders.forEach(System.out::println);

        // 4. Function - Get order amount

        Function<Order, Double> getAmount =
                o -> o.getAmount();

        // 5. UnaryOperator - Apply 10% discount

        UnaryOperator<Double> discount =
                amount -> amount * 0.90;

        // 6. BiFunction - Calculate tax

        double taxRate = 0.18;

        BiFunction<Double, Double, Double> calculateTax =
                (amount, rate) -> amount * rate;

        // 7. Calculate payable amount

        System.out.println("\nPAYABLE AMOUNT");

        for (Order o : validOrders) {

            double originalAmount = getAmount.apply(o);

            double discountedAmount =
                    discount.apply(originalAmount);

            double tax =
                    calculateTax.apply(discountedAmount, taxRate);

            double payable = discountedAmount + tax;

            System.out.println("Order ID: " + o.getOrderId());
            System.out.println("Original Amount: " + originalAmount);
            System.out.println("Discounted Amount: " + discountedAmount);
            System.out.println("Tax: " + tax);
            System.out.println("Payable Amount: " + payable);
            System.out.println();
        }

        // 8. Optional - Find order by ID

        System.out.println("OPTIONAL EXAMPLES");

        Optional<Order> result = findOrderById(orders, 101);

        // map()
        result.map(Order::getAmount)
              .ifPresent(amount ->
                  System.out.println("Order Amount: " + amount));

        // orElse()
        Order order = findOrderById(orders, 999)
                      .orElse(new Order(
                          0, 0, "000000",
                          false, true, "NONE"));

        System.out.println("orElse Order ID: " +
                           order.getOrderId());

        // orElseThrow()
        try {
            Order found = findOrderById(orders, 999)
                    .orElseThrow(() ->
                        new RuntimeException("Order not found"));

            System.out.println(found);

        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        // 9. Effectively final variable capture

        double minimumAmount = 500;

        Predicate<Order> highValueOrder =
                o -> o.getAmount() >= minimumAmount;

        System.out.println("\nHIGH VALUE ORDERS");

        orders.stream()
              .filter(highValueOrder)
              .forEach(System.out::println);

        // 10. Anonymous class replaced with lambda

        Runnable beforeLambda = new Runnable() {
            @Override
            public void run() {
                System.out.println("Order processing started");
            }
        };

        Runnable afterLambda = () ->
                System.out.println("Order processing started");

        afterLambda.run();
    }

    // findOrderById method

    static Optional<Order> findOrderById(
            List<Order> orders, int id) {

        return orders.stream()
                     .filter(o -> o.getOrderId() == id)
                     .findFirst();
    }
}