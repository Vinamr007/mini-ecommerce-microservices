package order_service.service;

import order_service.client.ProductClient;
import order_service.dto.Product;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ProductClient productClient;

    public OrderService(ProductClient productClient) {
        this.productClient = productClient;
    }

    public Product getProductDetails(int id) {
        return productClient.getProductById(id);
    }
}