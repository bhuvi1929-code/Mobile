package com.Mobile.Dao;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.Mobile.Entity.MobileEntity;
import com.Mobile.Repository.MobileRepository;


@Repository
public class MobileDao {
	@Autowired
	MobileRepository mr;
	public String postValue(List<MobileEntity> a) {
		mr.saveAll(a);
		 return "Saved Successfully";
	}
	
	public List<MobileEntity> getValue() {
		return mr.findAll();
	}
	
	public MobileEntity getid(int id) {
		return mr.findById(id).orElse(null);
	}
	
	public String updateValue(MobileEntity m,Integer a) { 
		MobileEntity x = mr.findById(a).get();
		x.setBrand(m.getBrand());
		x.setPrice(m.getPrice());
		x.setColor(m.getColor());
		x.setSize(m.getSize());
		mr.save(x);
		return "Updated Successfully";
		
	}
	
	public String deleteValue(Integer a) {
		mr.deleteById(a);
		return "Deleted Successfully"; 
	}
	
	public String patchValue(MobileEntity m,Integer a) {
		MobileEntity x = mr.findById(a).get();
		x.setBrand(m.getBrand());
		mr.save(x);
		return "Changed Successfully";
	}
	
	public String deleteallValue() {
		mr.deleteAll();
		return "Deleted Successfully"; 
	}
	
	public Integer getMax1() {
		return mr.getMax1();
	}
	
	
	public MobileEntity getMaxObj() {
		return mr.getMaxObj();
	}
	
	public MobileEntity getstartWithS() {
		return mr.getstartWithS();
	}
	
	public List<MobileEntity> getBetween()
	{
		return mr.getBetween();
	}
	
	public List<MobileEntity> getBrandName(@PathVariable String a) {
		return mr.getBrandName(a);
	}
	
	public List<MobileEntity> getPrice(@PathVariable Integer a) {
		return mr.getPrice(a);
	}
	
	public List<MobileEntity> getBrandName1(@PathVariable String a) {
		return mr.getBrandName1(a);
	}
	
	public List<String> getBrand1() {
		return mr.getBrand1();
	}
	
	public List<MobileEntity> getBetweenPrice(@PathVariable Integer a,@PathVariable Integer b)
	{
		return mr.getBetweenPrice(a,b);
	}
	
	public List<MobileEntity> getbrandname(String a) {
		return mr.getbrandname(a);
	}
	
	public List<MobileEntity> getbrandcolor(String a) {
		return mr.getbrandcolor(a);
	}
	
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	