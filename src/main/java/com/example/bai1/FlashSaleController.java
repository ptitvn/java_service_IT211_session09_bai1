package com.example.bai1;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FlashSaleController {

    private final FlashSaleService flashSaleService;

    public FlashSaleController(FlashSaleService flashSaleService) {
        this.flashSaleService = flashSaleService;
    }

    @PostMapping("/apply-discount")
    public String applyDiscount(@RequestParam String userId, @RequestParam String code) {
        flashSaleService.applyDiscount(userId, code);
        return "Đã gọi applyDiscount cho user " + userId + " với mã " + code;
    }
}

