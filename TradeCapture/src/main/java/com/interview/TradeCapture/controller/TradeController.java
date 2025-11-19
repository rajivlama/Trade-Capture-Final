package com.interview.TradeCapture.controller;

import com.interview.TradeCapture.service.TradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradeService tradeService;

    @Autowired
    public TradeController(TradeService tradeService) {
        this.tradeService = tradeService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("file")MultipartFile file) {
        this.tradeService.processFile(file);

        return ResponseEntity.ok("File processed successfully");
    }

    @PostMapping("/json")
    public ResponseEntity<String> json(@RequestBody String json) throws Exception {
        this.tradeService.processJson(json);

        return ResponseEntity.ok("JSON processed successfully");
    }

}
