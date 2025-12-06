package com.fintech.fintech.controllers;

import com.fintech.fintech.models.CustomResponseBody;
import com.fintech.fintech.models.Transfer;
import com.fintech.fintech.services.ProcessTransfer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class TransferController {

    private final ProcessTransfer processTransfer;

    public TransferController(ProcessTransfer processTransfer) {
        this.processTransfer = processTransfer;
    }

    @PostMapping("/transfer")
    public CustomResponseBody PerformTransfer(@RequestBody Transfer transfer){
        return processTransfer.performTransfer(transfer);
    }
}
