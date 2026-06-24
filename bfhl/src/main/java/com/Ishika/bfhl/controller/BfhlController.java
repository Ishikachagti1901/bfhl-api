package com.Ishika.bfhl.controller;

import com.Ishika.bfhl.dto.RequestDTO;
import com.Ishika.bfhl.dto.ResponseDTO;
import com.Ishika.bfhl.service.BfhlService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    @Autowired
    private BfhlService bfhlService;

    @PostMapping
    public ResponseEntity<ResponseDTO> process(
            @RequestBody RequestDTO request) {

        return ResponseEntity.ok(
                bfhlService.processData(request)
        );
    }
}
