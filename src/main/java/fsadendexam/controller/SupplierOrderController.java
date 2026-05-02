package fsadendexam.controller;

import fsadendexam.model.SupplierOrder;
import fsadendexam.service.SupplierOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class SupplierOrderController {
    
    @Autowired
    private SupplierOrderService supplierOrderService;
    
    @PostMapping
    public ResponseEntity<SupplierOrder> addSupplierOrder(@RequestBody SupplierOrder supplierOrder) {
        SupplierOrder savedOrder = supplierOrderService.addSupplierOrder(supplierOrder);
        return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<SupplierOrder>> getAllSupplierOrders() {
        List<SupplierOrder> orders = supplierOrderService.getAllSupplierOrders();
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }
}
