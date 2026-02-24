package beans;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import beans.config.config;
import beans.service.Servicio;

public class claseMain {
	public static void main(String[] args) {
		
	
	AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(config.class);
	
	Servicio servicio1 = context.getBean(Servicio.class);
	

}
}
