package com.Mobile.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.GlobalExceptionHandler.ColorNotFoundException;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.Mobile.Dao.MobileDao;
import com.Mobile.Entity.MobileEntity;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MobileService {
	@Autowired
	MobileDao md;
	public String postValue(List<MobileEntity> a) {
		 return md.postValue(a);
	
	}
	
	public List<MobileEntity> getValue() {
		return md.getValue();
	}
	
	public MobileEntity getid(int id) {
		return md.getid(id);
	}
	
	public String updateValue(MobileEntity m,Integer a) {
		return md.updateValue(m,a);
	}
	
	public String deleteValue(Integer a) {
		return md.deleteValue(a);
	}
	
	public String patchValue(MobileEntity m,Integer a) {
		return md.patchValue(m,a);
	}
	
	public String deleteallValue() {
		return md.deleteallValue();
	}
	
	public Integer getMax() {
		List<MobileEntity> x = md.getValue();
		return x.stream().map(y -> y.getPrice()).max(Comparable::compareTo).get();
	}
	
	public MobileEntity getMaxInteger1() {
		List<MobileEntity> x = md.getValue();
		return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
	}
	
	public List<MobileEntity> getBrandSort() {
		List<MobileEntity> x = md.getValue();
		return x.stream().sorted(Comparator.comparing(MobileEntity::getBrand)).collect(Collectors.toList());
	}
	
	public Long getColor() {
    List<MobileEntity> x = md.getValue();
		return x.stream().map(y -> y.getColor()).count();
	}
	
	public Integer getMax1() {
		return md.getMax1();
	}
	
	public MobileEntity getMaxObj() {
		return md.getMaxObj();
	}
	
	public MobileEntity getstartWithS() {
		return md.getstartWithS();
	}
	
	public List<MobileEntity> getBetween()
	{
		return md.getBetween();
	}
	
	public List<MobileEntity> getBrandName(@PathVariable String a) {
		return md.getBrandName(a);
	}
	
	public List<MobileEntity> getPrice(@PathVariable Integer a) {
		return md.getPrice(a);
	}
	
	public List<MobileEntity> getBrandName1(@PathVariable String a) {
		return md.getBrandName1(a);
	}
	
	public List<String> getBrand1() {
		return md.getBrand1();
	}
	
	public List<MobileEntity> getBetweenPrice(@PathVariable Integer a,@PathVariable Integer b)
	{
		return md.getBetweenPrice(a,b);
	}
	
	public List <MobileEntity> getbrandname(String a) throws NameNotFoundException {
		List <MobileEntity> result = md.getBrandName(a);
		if(result.isEmpty()) {
			throw new NameNotFoundException ("Not Found");
		}
		else {
			return md.getbrandname(a);
		}
	}
	
	public List <MobileEntity> getbrandcolor(String a) throws ColorNotFoundException {
		List <MobileEntity> result = md.getbrandcolor(a);
		if(result.isEmpty()) { 
			throw new ColorNotFoundException ("Not Found");
		}
		else {
			return md.getbrandcolor(a);
		}
	}
	
}
