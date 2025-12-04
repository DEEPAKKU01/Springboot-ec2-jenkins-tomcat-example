package com.rit.springboot_ec2_jenkins_tomcat_war_example;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	
	@RequestMapping("/war")
	public String war() {
		
		return  " this is war jenkins tomcat test";
	}
	
	@RequestMapping("/test")
	public String test () {
		
		return"<body bgcolor=blue>this is jenkins automation test example</body>";
		
	}

}
