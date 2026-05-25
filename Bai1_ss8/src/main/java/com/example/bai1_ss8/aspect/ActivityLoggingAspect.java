package com.example.bai1_ss8.aspect;

import com.example.bai1_ss8.model.entity.InventoryLog;
import com.example.bai1_ss8.repository.InventoryLogRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

@Aspect
@Component
@AllArgsConstructor
public class ActivityLoggingAspect {
    private final InventoryLogRepository inventoryLogRepository;

    @AfterReturning("execution(* com.example.bai1_ss8.service.imp.ProductServiceImp.stockIn(..))")
    public void logStockIn(JoinPoint joinPoint) {
        String sku = (String) joinPoint.getArgs()[0];
        Integer quantity = (Integer) joinPoint.getArgs()[1];
        logActivity("STOCK_IN", sku, quantity);
    }

    @AfterReturning("execution(* com.example.bai1_ss8.service.imp.ProductServiceImp.stockOut(..))")
    public void logStockOut(JoinPoint joinPoint) {
        String sku = (String) joinPoint.getArgs()[0];
        Integer quantity = (Integer) joinPoint.getArgs()[1];
        logActivity("STOCK_OUT", sku, quantity);
    }

    private void logActivity(String action, String sku, Integer quantity) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String username = request.getHeader("X-User");

        String detail = String.format("[%s] - User: %s performed %s successfully. Quantity changed: %d",
                LocalDateTime.now(), username, action, quantity);

        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction(action);
        log.setDetail(detail);

        inventoryLogRepository.save(log);
    }
}
