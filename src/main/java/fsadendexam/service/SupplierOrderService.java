package fsadendexam.service;

import fsadendexam.model.SupplierOrder;
import fsadendexam.repository.SupplierOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupplierOrderService {
    
    @Autowired
    private SupplierOrderRepository supplierOrderRepository;
    
    public SupplierOrder addSupplierOrder(SupplierOrder supplierOrder) {
        return supplierOrderRepository.save(supplierOrder);
    }
    
    public List<SupplierOrder> getAllSupplierOrders() {
        return supplierOrderRepository.findAll();
    }
}
