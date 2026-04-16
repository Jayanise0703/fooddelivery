package com.fooddelivery;
import org.junit.Test;
import java.util.Arrays;
import static org.junit.Assert.*;

public class OrderServiceTest {
    @Test
    public void testOrderPlacementSuccess() {
        OrderService service = new OrderService();
        Order order = service.placeOrder("John", Arrays.asList("Pizza"));
        assertEquals("Placed", order.getStatus());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOrderPlacementFailure() {
        OrderService service = new OrderService();
        service.placeOrder("", Arrays.asList("Burger"));
    }
}
public class orderservicetest {
}