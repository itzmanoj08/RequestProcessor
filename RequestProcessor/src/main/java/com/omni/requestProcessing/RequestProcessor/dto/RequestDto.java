package com.omni.requestProcessing.RequestProcessor.dto;

import lombok.Data;

import java.util.List;

@Data
public class RequestDto {
    private List<Dto> fields;
}
