package com.example.MultipleUsers.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class HomeController {
	
	@GetMapping("/public/hai")
	public String getMethodName3() {
		return "This is Public for EveryOne";
	}
	
	
	@GetMapping("/view")
	public String getMethodName() {
		return "This is only for Students";
	}
	@GetMapping("/uploads")
	public String getMethodName1() {
		return "This is only for Faculty and higher Authority";
	}
	
	@GetMapping("/settings")
	public String getMethodName2() {
		return "This is Only for  higher authority";
	}
	
	

}
