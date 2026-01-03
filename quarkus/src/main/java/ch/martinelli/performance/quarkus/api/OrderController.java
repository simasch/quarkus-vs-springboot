package ch.martinelli.performance.quarkus.api;

import ch.martinelli.performance.quarkus.model.PurchaseOrder;
import ch.martinelli.performance.quarkus.repository.PurchaseOrderRepository;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

import java.util.List;

@Path("/orders")
public class OrderController {

    private final PurchaseOrderRepository purchaseOrderRepository;

    public OrderController(PurchaseOrderRepository purchaseOrderRepository) {
        this.purchaseOrderRepository = purchaseOrderRepository;
    }

    @GET
    public List<PurchaseOrder> getPurchaseOrders(@QueryParam("offset") int offset, @QueryParam("limit") int limit) {
        return purchaseOrderRepository.findAll(offset, limit);
    }
}
