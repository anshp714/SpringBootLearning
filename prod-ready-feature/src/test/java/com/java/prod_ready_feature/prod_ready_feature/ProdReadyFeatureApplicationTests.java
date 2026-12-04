package com.java.prod_ready_feature.prod_ready_feature;

import com.java.prod_ready_feature.prod_ready_feature.clients.EmployeeClient;
import com.java.prod_ready_feature.prod_ready_feature.dto.EmployeeDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)

class ProdReadyFeatureApplicationTests {
	@Autowired
	private EmployeeClient employeeClient;

//	@Test
//	void getAllEmployeesTest()
//	{
//		List<EmployeeDTO> employeeDTOList = employeeClient.getAllEmployees();
//		System.out.println(employeeDTOList);
//	}
//
//	@Test
//	void getEmployeeByIdTest()
//	{
//		EmployeeDTO employeeDTO = employeeClient.getEmployeeById(1L);
//		System.out.println(employeeDTO);
//	}

//	@Test
//	void createNewEmployeeTest()
//	{
//		EmployeeDTO employeeDTO  = new EmployeeDTO(null, "Ansh", "ansh@gmail.com", 20,
//				"USER", 50000.00, LocalDate.of(2026,11,26), true);
//
//		EmployeeDTO savedEmployeeDTO = employeeClient.createNewEmployee(employeeDTO);
//		System.out.println(savedEmployeeDTO);
//	}

}
