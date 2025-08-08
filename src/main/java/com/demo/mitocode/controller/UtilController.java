package com.demo.mitocode.controller;

import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.LocaleResolver;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/util")
public class UtilController {
	
	@Autowired
	private LocaleResolver localResolver;
	
	@Autowired
	private HttpServletRequest httpServletRequest;
	
	@Autowired
	private HttpServletResponse httpServletResponse;
	
	@GetMapping("/changeLocale/{loc}")
	public ResponseEntity<Void> changeLocale(@PathVariable String loc){
		Locale userLocale = null;
		
		switch (loc) {
		case "en": {
			
			userLocale = Locale.ENGLISH;
			break;
		}
		default:
			userLocale = Locale.ROOT;
			break;
		}
		
		localResolver.setLocale(httpServletRequest, httpServletResponse, userLocale);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

}
