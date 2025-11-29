package ru.zhukovskytechnologies.zhu4ok;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Zhu4okApplication {

    public static void main(String[] args) {
        SpringApplication.run(Zhu4okApplication.class, args);

        System.out.println("=========================================");
        System.out.println("🚀 Zhu4ok Server запущен!");
        System.out.println("📍 Порт: 8080");
        System.out.println("📍 Контекст: /zhu4ok");
        System.out.println("🏢 ZhukovskyTechnologies");
        System.out.println("=========================================");
    }
}