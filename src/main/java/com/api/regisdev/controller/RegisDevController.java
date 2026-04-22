package com.api.regisdev.controller;

import com.api.regisdev.dto.RegisDevRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class RegisDevController {

    @PostMapping("/regisDev")
    public ResponseEntity<RegisDevRequest> regisDev(@RequestBody RegisDevRequest request) {
        return ResponseEntity.ok(request);
    }
}
