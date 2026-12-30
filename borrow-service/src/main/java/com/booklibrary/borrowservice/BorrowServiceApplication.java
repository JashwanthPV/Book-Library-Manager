package com.booklibrary.borrowservice;
import org.springframework.boot.*;import org.springframework.boot.autoconfigure.SpringBootApplication;import org.springframework.context.annotation.Bean;import org.springframework.web.client.RestClient;
@SpringBootApplication public class BorrowServiceApplication{public static void main(String[] args){SpringApplication.run(BorrowServiceApplication.class,args);}@Bean RestClient bookClient(){return RestClient.builder().baseUrl("http://localhost:8084").build();}}
