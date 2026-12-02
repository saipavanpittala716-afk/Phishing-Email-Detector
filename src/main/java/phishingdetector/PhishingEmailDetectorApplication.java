package phishingdetector;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PhishingEmailDetectorApplication {

    public static void main(String[] args) {
        SpringApplication.run(
            PhishingEmailDetectorApplication.class, args
        );
    }
}
