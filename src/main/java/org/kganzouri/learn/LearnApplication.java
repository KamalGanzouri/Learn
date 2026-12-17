package org.kganzouri.learn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.security.Security;

@SpringBootApplication
public class LearnApplication {

    //NOTE "OUR MSSQL Server use old ssl" and Java 25 only support TLSv1.2 so we change the config to deal wit TLSv1.1 also.
    static {
        Security.setProperty("jdk.tls.disabledAlgorithms",
                Security.getProperty("jdk.tls.disabledAlgorithms").replace("TLSv1.1, ", "").replace(", TLSv1.1", ""));
    }

    void main(String[] args) {
        SpringApplication.run(LearnApplication.class, args);
    }

}
