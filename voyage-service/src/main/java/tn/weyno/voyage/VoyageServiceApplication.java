package tn.weyno.voyage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients   // active la détection des interfaces @FeignClient
public class VoyageServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(VoyageServiceApplication.class, args);
    }
}
