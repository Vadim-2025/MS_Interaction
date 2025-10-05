package ru.netology.ordermicroservice.repository;

import org.springframework.stereotype.Repository;
import ru.netology.ordermicroservice.model.OrderItem;

import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class OrderItemsRepository {
    private final Map<Integer, OrderItem> orderItems = new ConcurrentHashMap<>();

    public OrderItemsRepository() {
        itemsRepositoryInit();
    }

    public List<OrderItem> getAllOrderItems() {
        return new ArrayList<>(orderItems.values());
    }

    public List<OrderItem> getOrderItemsById(int orderId) {
        return getAllOrderItems().stream()
                .filter(item -> item.getOrderId() == orderId)
                .collect(Collectors.toUnmodifiableList());
    }

    private void itemsRepositoryInit() {
        OrderItem oa1 = new OrderItem(1, 1, "Крупа гречневая", 1.800, 59.99);
        OrderItem oa2 = new OrderItem(2, 1, "Шампанское Российское 0,75 л", 3, 499.99);
        OrderItem oa3 = new OrderItem(3, 2, "Клавиатура USB", 1, 1649.99);
        OrderItem oa4 = new OrderItem(4, 3, "Пиво Kozel 0,5л", 6, 79.99);
        OrderItem oa5 = new OrderItem(5, 3, "Водка Столичная 0,5л", 2, 424.99);
        orderItems.put(1, oa1);
        orderItems.put(2, oa2);
        orderItems.put(3, oa3);
        orderItems.put(4, oa4);
        orderItems.put(5, oa5);
    }
}
