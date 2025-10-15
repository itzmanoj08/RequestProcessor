package com.omni.requestProcessing.RequestProcessor.controller;

import com.omni.requestProcessing.RequestProcessor.dto.RequestDto;
import com.omni.requestProcessing.RequestProcessor.dto.ResponseDto;
import com.omni.requestProcessing.RequestProcessor.service.RequestServiceInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/requestBody")
public class RequestController {

    private final RequestServiceInterface service;

    public RequestController(RequestServiceInterface service) {
        this.service = service;
    }

    @PostMapping("/submit")
    public ResponseEntity<ResponseDto> submit(@RequestBody RequestDto dto){
        ResponseDto response=service.process(dto);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
