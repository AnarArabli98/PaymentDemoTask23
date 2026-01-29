package anararabli;

import anararabli.repository.PaymentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@SpringBootApplication
@Configuration
public class PaymentDemoHibernateApplication {

	 static void main(String[] args) {
		SpringApplication.run(PaymentDemoHibernateApplication.class, args);
	}

	@Bean
	CommandLineRunner runner(PaymentRepository repo) {
		return args -> {
			System.out.println("App ayağa qalxdı");
		};
	}
}
