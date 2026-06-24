package urlshortner.urlshortner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UrlshortnerApplication {

	public static void main(String[] args) {
		AppEnv appEnv = LoadEnv.loadEnv();
		System.out.println("EnvLoaded:= " + appEnv);
		SpringApplication.run(UrlshortnerApplication.class, args);
	}

}
