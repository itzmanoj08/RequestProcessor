package com.omni.requestProcessing.RequestProcessor;

import com.omni.requestProcessing.RequestProcessor.dto.Dto;
import com.omni.requestProcessing.RequestProcessor.dto.RequestDto;
import com.omni.requestProcessing.RequestProcessor.dto.ResponseDto;
import com.omni.requestProcessing.RequestProcessor.service.RequestServiceImp;
import com.omni.requestProcessing.RequestProcessor.service.RequestServiceInterface;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class RequestProcessorApplicationTests {

    private static RequestServiceInterface service;

    @Autowired
    private TestRestTemplate templete;
	@BeforeAll
    public static void beforeAll() {
        service=new RequestServiceImp();
	}

    @Test
    public void testWithMain(){
        assertDoesNotThrow(()->RequestProcessorApplication.main(new String[]{}));
    }
// for service
    @Test
    public void testWithValidFields(){
        Dto dto1=new Dto("fullName","Ravi");
        Dto dto2=new Dto("Email","abc@gmail.com");

        RequestDto requestDto=new RequestDto();
        requestDto.setFields(Arrays.asList(dto1,dto2));

        ResponseDto response=service.process(requestDto);
        assertNotNull(response);
        assertEquals("Ravi",response.getResponseFields().get("fullName"));
        assertEquals("abc@gmail.com",response.getResponseFields().get("Email"));
        assertEquals("Processed 2 fields",response.getMessages());
    }
    //for controller

    @Test
    public void testWithValidInput(){
        Dto dto1 = new Dto("fullName", "Ravi");
        Dto dto2 = new Dto("Email", "abc@gmail.com");

        RequestDto request = new RequestDto();
        request.setFields(Arrays.asList(dto1, dto2));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<RequestDto> entity = new HttpEntity<>(request, headers);
        ResponseEntity<ResponseDto> response =
                templete.exchange("/requestBody/submit", HttpMethod.POST, entity, ResponseDto.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Processed 2 fields", response.getBody().getMessages());
        assertEquals("Ravi", response.getBody().getResponseFields().get("fullName"));
        assertEquals("abc@gmail.com", response.getBody().getResponseFields().get("Email"));
    }

}
