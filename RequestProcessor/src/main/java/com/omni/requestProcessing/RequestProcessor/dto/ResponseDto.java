package com.omni.requestProcessing.RequestProcessor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.LinkedHashMap;
import java.util.Map;

@Data
@AllArgsConstructor
public class ResponseDto {
    private String messages;
    private LinkedHashMap<String,String> responseFields;
}
