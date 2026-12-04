package com.java.prod_ready_feature.prod_ready_feature.clients.impl;

import com.java.prod_ready_feature.prod_ready_feature.advice.ApiResponse;
import com.java.prod_ready_feature.prod_ready_feature.clients.EmployeeClient;
import com.java.prod_ready_feature.prod_ready_feature.dto.EmployeeDTO;
import com.java.prod_ready_feature.prod_ready_feature.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
@Service
@RequiredArgsConstructor
public class EmployeeClientImpl implements EmployeeClient {

    private final RestClient restClient;  //injecting it here

    Logger log = LoggerFactory.getLogger(EmployeeClientImpl.class);

    @Override
    public List<EmployeeDTO> getAllEmployees(){

        log.trace("trace log");

        try {
            ApiResponse<List<EmployeeDTO>>employeeDTOList = restClient.get()
                    .uri("/employees")
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        log.error(new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFoundException("could not create the employees");
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });
            log.debug("Employee list retrieved");
            log.trace("Employee list retrieved in getAllEmployees", employeeDTOList.getData());
            return employeeDTOList.getData();

        }catch (Exception e){
            log.error("Exception occured in getAllEmployees", e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO getEmployeeById(Long employeeId) {
        log.trace("Trying to get employee by Id in getEmployeeById",  employeeId);
        try{
            ApiResponse<EmployeeDTO> employeeResponse = restClient.get()
                    .uri("employees/{employeeId}", employeeId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            return employeeResponse.getData();
        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO) {
        log.trace("Trying to get employee with information {}",  employeeDTO);
        try{
            ApiResponse<EmployeeDTO> employeeDTOApiResponse = restClient.post()
                    .uri("employees")
                    .body(employeeDTO)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        log.debug("4xxClient error occurred during createNewEmployee");
                        log.error(new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFoundException("could not create the employees");
                    })
                    .body(new ParameterizedTypeReference<>() {
                    });
            log.trace("Successfully created employee {}", employeeDTOApiResponse.getData());
            return employeeDTOApiResponse.getData();

        }catch(Exception e){
            log.error("Exception occured in createNewEmployee", e);w
            throw new RuntimeException(e);
        }
    }

}
