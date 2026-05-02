package fsadendexam.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "supplier_orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplierOrder {
    
    @Id
    @Column(name = "supplier_order_id")
    private String supplierOrderId;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "order_date")
    private LocalDate orderDate;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "amount")
    private Double amount;
}
