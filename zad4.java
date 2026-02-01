import java.util.*;
import java.util.stream.Collectors;

class OrderItem {
    private final String productName;
    private final String category;
    private final int quantity;
    private final double price;

    public OrderItem(String productName, String category, int quantity, double price) {
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
    }

    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
}

class Order {
    private final String orderId;
    private final String status;
    private final List<OrderItem> items;

    public Order(String orderId, String status, List<OrderItem> items) {
        this.orderId = orderId;
        this.status = status;
        this.items = items;
    }

    public String getOrderId() { return orderId; }
    public String getStatus() { return status; }
    public List<OrderItem> getItems() { return items; }
}

class ProductStats { 
    private final String name;
     private final long count;

     public ProductStats(String name, long count) { this.name = name; this.count = count; } 
     public String getName() { return name; } 
     public long getCount() { return count; } 
     @Override public String toString() { return name + " (" + count + ")"; } 
    }



public class zad4 {

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
                new Order("ORD001", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Mysz Logitech", "Elektronika", 2, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800)
                )),
                new Order("ORD002", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new Order("ORD003", "W TRAKCIE", Arrays.asList(
                        new OrderItem("Smartfon iPhone", "Elektronika", 1, 4500)
                )),
                new Order("ORD004", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 2, 1200),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Lampa LED", "Oświetlenie", 3, 120)
                )),
                new Order("ORD005", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800),
                        new OrderItem("Lampa LED", "Oświetlenie", 2, 120)
                )),
                new Order("ORD006", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 1, 150),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new Order("ORD007", "ANULOWANE", Arrays.asList(
                        new OrderItem("Tablet Samsung", "Elektronika", 1, 2200)
                )),
                new Order("ORD008", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Lampa LED", "Oświetlenie", 1, 120),
                        new OrderItem("Dywan", "Dekoracje", 1, 350)
                )),
                new Order("ORD009", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 3, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800)
                )),
                new Order("ORD010", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500),
                        new OrderItem("Dywan", "Dekoracje", 1, 350)
                ))
        );



        Map<String, List<ProductStats>> result =
        orders.stream()
                .filter(o -> o.getStatus().equals("ZREALIZOWANE"))
                .flatMap(o -> o.getItems().stream())
                .collect(Collectors.groupingBy(
                        OrderItem::getCategory,
                        Collectors.collectingAndThen(
                                Collectors.groupingBy(
                                        OrderItem::getProductName,
                                        Collectors.counting()
                                ),
                                map -> map.entrySet().stream()
                                        .map(e -> new ProductStats(e.getKey(), e.getValue()))
                                        .sorted((a, b) -> Long.compare(b.getCount(), a.getCount()))
                                        .limit(3)
                                        .toList()
                        )
                ));

        System.out.println(result);
    }
}

/*
**Oczekiwany wynik:**
```java
class ProductStats {
private String productName;
private long orderCount; // liczba zamówień zawierających ten produkt

// konstruktor, gettery, settery
}

Map<String, List<ProductStats>> result = {
"Elektronika" = [
ProductStats("Laptop Dell", 3),
ProductStats("Monitor Samsung", 3),
ProductStats("Mysz Logitech", 3)
],
"Meble" = [
ProductStats("Biurko Ikea", 3),
ProductStats("Krzesło Herman Miller", 3)
],
"Oświetlenie" = [
ProductStats("Lampa LED", 3)
],
"Dekoracje" = [
ProductStats("Dywan", 2)
]
}
```

**Wymagania:**
- Użyj Stream API (w tym `flatMap()` do spłaszczenia struktury)
- Filtruj zamówienia po statusie "ZREALIZOWANE"
- Wyciągnij wszystkie produkty ze wszystkich zamówień
- Pogrupuj produkty według kategorii
- Policz wystąpienia każdego produktu
- Dla każdej kategorii wybierz maksymalnie 3 najpopularniejsze produkty
- Sortuj produkty w kategorii według liczby zamówień malejąco
- Zwróć `Map<String, List<ProductStats>>`
*/