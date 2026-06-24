package com.saksham.bhfl_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.saksham.bhfl_api.dto.RequestDTO;
import com.saksham.bhfl_api.dto.ResponseDTO;
import com.saksham.bhfl_api.service.BfhlService;

@RestController
public class BfhlController {

    @Autowired
    private BfhlService service;

    @PostMapping("/bfhl")
    public ResponseEntity<ResponseDTO> process(
            @RequestBody RequestDTO request) {

        return ResponseEntity.ok(
                service.process(request)
        );
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}