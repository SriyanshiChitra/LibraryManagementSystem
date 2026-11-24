package Virtual.Book.Store.VBS.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Virtual.Book.Store.VBS.DTO.InputOrderDTO;
import Virtual.Book.Store.VBS.DTO.OrdersEntity;
import Virtual.Book.Store.VBS.Service.OrderService;


@RestController 
@RequestMapping ("/orders")
public class OrdersController {
    
private final OrderService orderService;

    public OrdersController(OrderService orderService) {
        this.orderService = orderService;
    }

   @PostMapping 
    public String createOrder(@RequestBody InputOrderDTO order) {
        orderService.createOrder(order);
        return "Order created successfully";
       
    }

    @GetMapping("/OrderId/{orderId}")
    public OrdersEntity getOrderById(@PathVariable int orderId) {
        return orderService.getOrderById(orderId).orElse(null);
    }

    @GetMapping("/all")
    public List<OrdersEntity> getAllOrders(){
        return orderService.getAllOrders();
    }

    @GetMapping("customer/{customerName}")
    public Optional<OrdersEntity> getAllOrdersByCustomerName(@PathVariable String customerName){
        return orderService.getOrderByCustomerName(customerName);
    }
}
