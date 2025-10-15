package com.trishacodes.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.trishacodes.demo.model.Employee;
import com.trishacodes.demo.model.Role;
import com.trishacodes.demo.repository.EmployeeRepository;
import com.trishacodes.demo.repository.RoleRepository;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(RoleRepository roleRepo, 
	                                EmployeeRepository empRepo, 
	                                PasswordEncoder passwordEncoder) {
		return args -> {
			// Only initialize if database is empty
			if (roleRepo.count() == 0) {
				// Create roles
				Role adminRole = new Role();
				adminRole.setName("ADMIN");
				adminRole.setDescription("Administrator");
				roleRepo.save(adminRole);

				Role empRole = new Role();
				empRole.setName("EMPLOYEE");
				empRole.setDescription("Regular Employee");
				roleRepo.save(empRole);

				// Create admin user
				Employee admin = new Employee();
				admin.setName("Admin User");
				admin.setEmail("admin@company.com");
				admin.setPassword(passwordEncoder.encode("admin123"));
				admin.setAge(30);
				admin.setAddress("Admin Office");
				admin.setContactNumber("1234567890");
				admin.setEmploymentStatus("ACTIVE");
				admin.setRole(adminRole);
				empRepo.save(admin);

				// Create employee user
				Employee employee = new Employee();
				employee.setName("Test Employee");
				employee.setEmail("employee@company.com");
				employee.setPassword(passwordEncoder.encode("emp123"));
				employee.setAge(25);
				employee.setAddress("Employee Office");
				employee.setContactNumber("0987654321");
				employee.setEmploymentStatus("ACTIVE");
				employee.setRole(empRole);
				empRepo.save(employee);

				System.out.println("✅ Database initialized with admin and employee users");
			}
		};
	}
}

/*package com.trishacodes.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
*/