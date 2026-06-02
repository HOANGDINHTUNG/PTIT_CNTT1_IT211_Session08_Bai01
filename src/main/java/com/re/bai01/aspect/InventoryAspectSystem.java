package com.re.bai01.aspect;

import com.re.bai01.entity.InventoryLog;
import com.re.bai01.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class InventoryAspectSystem {
    private final InventoryLogRepository inventoryLogRepository;

    @Before("execution(* com.re.bai01.service.InventoryService.deleteProduct(..)) && args(username, role)")
    public void checkSecurityGate(String username , String role){
        if(!"ADMIN".equalsIgnoreCase(role)){
            throw new SecurityException("Security Alert: Người dùng '" +username+"' có quyền '"+role+"' không đuọc phép thực hiện xáo sản phẩm!");
        }
    }

    @AfterReturning("execution(* com.re.bai01.service.InventoryService.stock*(..)) && args(sku, quantity, username, role)")
    public void logInventoryActivity(JoinPoint joinPoint, String sku, Integer quantity, String username, String role){
        String methorName = joinPoint.getSignature().getName();
        String actionType = methorName.contains("In") ? "STOCK_IN" : "STOCK_OUT";

        String detailMessage = String.format("Mã sản phẩm: %s. Số lượng thay đổi: %d", sku, quantity);
        String formattedLog = String.format("[%s] - User: %s performed %s successfully. Quantity changed: %d",
                LocalDateTime.now(), username, actionType, quantity);

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action(actionType)
                .detail(formattedLog)
                .build();

        inventoryLogRepository.save(log);
        System.out.println("AOP Logging Success: " + formattedLog);
    }

    @Around("execution(* com.re.bai01.service.InventoryService.inspectInventory(..))")
    public Object trackPerformanceClock(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        try {
            // Chuyển quyền thực thi tiếp tục chạy xuống hàm gốc ở tầng Service
            return proceedingJoinPoint.proceed();
        } finally {
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            System.out.printf("--- [PERFORMANCE MONITOR] --- Method: %s | Execution Time: %d ms%n",
                    proceedingJoinPoint.getSignature().toShortString(), executionTime);
        }
    }
}
