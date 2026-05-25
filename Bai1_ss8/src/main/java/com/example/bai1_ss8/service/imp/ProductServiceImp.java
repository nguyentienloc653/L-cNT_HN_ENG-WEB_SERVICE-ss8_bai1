package com.example.bai1_ss8.service.imp;

import com.example.bai1_ss8.model.entity.Product;
import com.example.bai1_ss8.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@AllArgsConstructor
public class ProductServiceImp {
    private final ProductRepository productRepository;
    @Transactional
    public void stockIn(String sku, Integer quantity) {
        productRepository.findBySku(sku).ifPresentOrElse(
                existingProduct -> {
                    existingProduct.setQuantity(existingProduct.getQuantity() + quantity);
                    productRepository.save(existingProduct);
                },
                () -> {
                    Product product = new Product();
                    product.setSku(sku);
                    product.setQuantity(quantity);
                    product.setName(("Tên san phẩm" + sku));
                    product.setPrice(0.0);
                    productRepository.save(product);
                }
        );
    }

    @Transactional
    public void stockOut(String sku, Integer quantity) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("không tìm thấy mã sản phẩm SKU : "+ sku));

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Số luượng không còn" + sku);
        }

        product.setQuantity(product.getQuantity() - quantity);
        productRepository.save(product);
    }

    public Map<String, Object> inspectInventory() {
        long totalQuantity = productRepository.findAll().stream()
                .mapToLong(Product::getQuantity).sum();

        Double totaValue = productRepository.getTotalInventoryValue();
        if (totaValue == null) {
            totaValue = 0.0;
        }
        return Map.of(
                "totalQuantity", totalQuantity,
                "totalValue", totaValue
        );
    }

    @Transactional
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
