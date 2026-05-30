package com.spring.Springannotations;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class springMainApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context =
			    new AnnotationConfigApplicationContext(springBeanConfiguration.class);
		Patient p1=(Patient) context.getBean("patient1");
		System.out.println(p1.toDisplayData());
		Patient p2=(Patient) context.getBean("patient2");
		System.out.println(p2.toDisplayData());
		Patient p3=(Patient) context.getBean("patientThree");
		System.out.println(p3);
	}

}
