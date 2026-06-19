package br.com.nandoaltz.batchtesteimpl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class BatchTesteImplApplication {

    public static void main(String[] args) {
        SpringApplication.run(BatchTesteImplApplication.class, args);
    }

}
