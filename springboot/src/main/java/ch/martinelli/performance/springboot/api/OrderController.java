package ch.martinelli.performance.springboot.api;

import ch.martinelli.performance.springboot.model.PurchaseOrder;
import ch.martinelli.performance.springboot.repository.PurchaseOrderRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("orders")
@RestController
class OrderController {

    private final PurchaseOrderRepository purchaseOrderRepository;

    OrderController(PurchaseOrderRepository purchaseOrderRepository) {
        this.purchaseOrderRepository = purchaseOrderRepository;
    }

    @GetMapping
    List<PurchaseOrder> getPurchaseOrders(@RequestParam int offset, @RequestParam int limit) {
        return purchaseOrderRepository.findAll(offset, limit);
    }
}
