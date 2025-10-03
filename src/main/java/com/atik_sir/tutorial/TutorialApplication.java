package com.atik_sir.tutorial;

import com.atik_sir.tutorial.entity.EmployeeEntity;
import com.atik_sir.tutorial.repository.EmployeeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class TutorialApplication implements CommandLineRunner {

	private final EmployeeRepo employeeRepo;

	public static void main(String[] args) {
		SpringApplication.run(TutorialApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		//  Create new employee
		EmployeeEntity emp = new EmployeeEntity();

		emp.setName("hhsan Habib");

		// List (dept)
        emp.getDept().add("IT");
        emp.getDept().add("EXAM");
        emp.getDept().add("IT");
        emp.getDept().remove(1);// লিস্টের সকল মেথড এভাবে ব্যবাহর করা যাবে।

		// Set (phoneNumbers)
        emp.getPhoneNumbers().add("01991745219");
        emp.getPhoneNumbers().add("01991745214");
        emp.getPhoneNumbers().add("01991745215");
        emp.getPhoneNumbers().add("01991745219");

        //Map (Address)
        emp.getAddress().put("present","Dhaka");
        emp.getAddress().put("permanent","CTG");
        emp.getAddress().put("present","Cumilla");

		employeeRepo.save(emp); //ডেটাবেজে সেভ করা হয়েছে।

        System.out.println(emp.getName()); // কন্সলে প্রিন্ট করা হয়েছে।
        System.out.println(emp.getDept()); // কন্সলে প্রিন্ট করা হয়েছে।
        System.out.println(emp.getPhoneNumbers()); // কন্সলে প্রিন্ট করা হয়েছে।
        System.out.println(emp.getAddress()); // কন্সলে প্রিন্ট করা হয়েছে।

	}
}

