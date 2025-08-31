package com.ofss.demo.controller;

import com.ofss.demo.beans.BillResponse;
import com.ofss.demo.service.BillService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bill")
public class BillController {

    private final BillService billService;

    public BillController(BillService billService) {
        this.billService = billService;
    }

    // ✅ Endpoint: Get bill summary
    @GetMapping("/summary")
    public BillResponse getBillSummary(
            @RequestParam int customerId,
            @RequestParam int year,
            @RequestParam int month,
            @RequestParam(defaultValue = "false") boolean useExtract) {
        return billService.getBillSummary(customerId, year, month, useExtract);
    }
}
