package com.omni.requestProcessing.RequestProcessor.service;

import com.omni.requestProcessing.RequestProcessor.dto.RequestDto;
import com.omni.requestProcessing.RequestProcessor.dto.ResponseDto;

public interface RequestServiceInterface {
    public ResponseDto process(RequestDto request);
}
