package com.spring.Springannotations;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan("com.spring.*")
@Configuration
public class springBeanConfiguration {
    
	@Bean("patient1")
	public Patient patientOne()
	{
		System.out.println("Patient one is executed");
		return new Patient();
	}
	@Bean("patient2")
	public Patient patientOn()
	{
		System.out.println("Patient two is executed");
		Patient p=new Patient();
		p.setContact("123");
		return p;
	}
	@Bean
	public Patient patientThree()
	{
		System.out.println("Patient three is executed");
		return new Patient();
	}
}
