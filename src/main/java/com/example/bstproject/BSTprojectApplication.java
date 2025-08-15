package com.example.bstproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
		"com.example.bstproject",
		"com.example.bstproject.controller",
		"com.example.bstproject.model",
		"com.example.bstproject.repository",
		"com.example.bstproject.service"
})
public class BSTprojectApplication {
	public static void main(String[] args) {
		SpringApplication.run(BSTprojectApplication.class, args);
	}
}