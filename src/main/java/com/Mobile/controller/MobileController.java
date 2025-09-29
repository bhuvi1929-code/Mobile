																																																																																																																																																																																package com.Mobile.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GlobalExceptionHandler.ColorNotFoundException;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.Mobile.Entity.MobileEntity;
import com.Mobile.Service.MobileService;

@RestController
@RequestMapping(value = "/mob/api")
public class MobileController {
	@Autowired
	MobileService ms;
	@PostMapping(value = "/postAll")
	public String postValue(@RequestBody List<MobileEntity> a) {
		return ms.postValue(a);
	} 
	
	@GetMapping(value = "/getAll")
	public List<MobileEntity> getValue() {
		return ms.getValue(); 
	} 
	
	@GetMapping(value = "/getId/{id}")
	public MobileEntity getid(@PathVariable int id) {
		return ms.getid(id);
		
	}
	
	@PutMapping(value = "/update/{a}")
	public String updateValue(@RequestBody MobileEntity m,@PathVariable Integer a) {
		return ms.updateValue(m,a);
	}
	
	@DeleteMapping(value = "/delete/{a}")
	public String deleteValue(@PathVariable Integer a) {
		return ms.deleteValue(a);
	}
	
	@PatchMapping(value = "/patch/{a}")
	public String patchValue(@RequestBody MobileEntity m,@PathVariable Integer a) {
		return ms.patchValue(m,a);
	}
	
	@DeleteMapping(value = "/deleteAll")
	public String deleteallValue() {
		return ms.deleteallValue();
	}
	
	
	@GetMapping(value="/getMaxInteger")
	public Integer getMax() {
		return ms.getMax();
	}
	
	@GetMapping(value="/getMaxInteger1") 
	public MobileEntity getMaxi() {
		return ms.getMaxInteger1();
	}
	
	@GetMapping(value="/getBrandSort")
	public List<MobileEntity> getBrand() {
		return ms.getBrandSort(); 
	}
	
	@GetMapping(value="/getColorCount")
	public Long getColor() {
		return ms.getColor(); 
	}
	
	@GetMapping(value = "/getMax1")
	public Integer getMax1() {
		return ms.getMax1();
	}
	
	@GetMapping(value = "/getMaxObj")
	public MobileEntity getMaxObj() {
		return ms.getMaxObj();
	}
	
	@GetMapping(value ="/getstartWithS")
	public MobileEntity getstartWithS() {
		return ms.getstartWithS();
	}
	
	
	@GetMapping(value ="/getBetween")
	public List<MobileEntity> getBetween()
	{
		return ms.getBetween();
	}
	
	@GetMapping(value = "/getName/{a}")
	public List<MobileEntity> getBrandName(@PathVariable String a) {
		return ms.getBrandName(a);
	}
	
	@GetMapping(value = "/getPrice/{a}")
	public List<MobileEntity> getPrice(@PathVariable Integer a) {
		return ms.getPrice(a);
	}
	
	@GetMapping(value = "/getName1/{a}")
	public List<MobileEntity> getBrandName1(@PathVariable String a) {
		return ms.getBrandName1(a);
	}
	
	@GetMapping(value = "/getBrand1")
	public List<String> getBrand1() {
		return ms.getBrand1();
	}
	
	@GetMapping(value = "/getBetweenPrice/{a}/{b}")
	public List<MobileEntity> getBetweenPrice(@PathVariable Integer a,@PathVariable Integer b)
	{
		return ms.getBetweenPrice(a,b);
	} 
	
	@GetMapping(value = "/getbrandname/{a}")
	public List<MobileEntity> getbrandname(@PathVariable String a) throws NameNotFoundException {
		return ms.getbrandname(a);
	}
	
	@GetMapping(value = "/getbrandcolor/{a}")
	public List<MobileEntity> getbrandcolor(@PathVariable String a) throws ColorNotFoundException {
		return ms.getbrandcolor(a);
	}
	
	
}
