package com.api.regisdev.controller;

import com.api.regisdev.dto.RegisDevRequest;
import com.api.regisdev.dto.RegisDevResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class RegisDevController {

    @PostMapping("/regisDev")
    public ResponseEntity<RegisDevResponse> regisDev(@RequestBody RegisDevRequest request) {

        RegisDevResponse regisDevResponse = new RegisDevResponse();

        regisDevResponse.setTipo("nombre usuario");
        regisDevResponse.setData( request.getData() );

        return ResponseEntity.ok(regisDevResponse);
    }
}
