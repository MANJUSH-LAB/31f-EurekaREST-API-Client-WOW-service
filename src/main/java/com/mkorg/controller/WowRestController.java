package com.mkorg.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WowRestController {

	@GetMapping(value="/wow/{name}")
	
	public String sayWow(@PathVariable("name") String name) {
		String msg ="wow, " +name+ ",Wow how are you ?";
		return msg;
	}
	
}
