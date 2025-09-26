package com;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

	@GetMapping(value = "/getIntList")
	public Integer getIntlist(@RequestParam List<Integer> e) {
		int sum=0;
		for(int i=0;i<e.size();i++)
		{
			sum=sum+e.get(i);
		}
		return sum;
	}
}
