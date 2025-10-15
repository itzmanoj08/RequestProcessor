package com.omni.requestProcessing.RequestProcessor.service;

import com.omni.requestProcessing.RequestProcessor.dto.Dto;
import com.omni.requestProcessing.RequestProcessor.dto.RequestDto;
import com.omni.requestProcessing.RequestProcessor.dto.ResponseDto;
import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;

@Service
public class RequestServiceImp implements RequestServiceInterface{


    @Override
    public ResponseDto process(RequestDto request) {
        LinkedHashMap<String,String> map=new LinkedHashMap<>();

        for(Dto dto : request.getFields()){
            map.put(dto.getFieldName(),dto.getFieldValue());
        }
        return new ResponseDto("Processed "+request.getFields().size()+" fields",map);
    }
}
