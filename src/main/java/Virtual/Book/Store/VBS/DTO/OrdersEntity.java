package Virtual.Book.Store.VBS.DTO;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity 
@Table (name = "Orders")
@Data
public class OrdersEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id; 
    private String customerName;
    private java.sql.Date orderDate;
    private int totalQuantity;
    private double totalPrice;
    private String orderStatus;
}
