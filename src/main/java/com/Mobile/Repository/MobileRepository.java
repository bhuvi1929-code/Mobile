package com.Mobile.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Mobile.Entity.MobileEntity;

public interface MobileRepository extends JpaRepository<MobileEntity, Integer> {
	@Query(value = "SELECT max(price) FROM mobiletable",nativeQuery=true)
	public Integer getMax1();

	@Query(value = "SELECT * FROM mobiletable Where price=(SELECT max(price) FROM mobiletable)",nativeQuery=true)
	public MobileEntity getMaxObj();
	
	@Query(value= "SELECT * FROM mobiletable WHERE brand LIKE 'S%'",nativeQuery=true)
	MobileEntity getstartWithS();
	
	@Query(value=" SELECT * FROM mobiletable WHERE price BETWEEN 25000 and 70000",nativeQuery=true)
	List<MobileEntity> getBetween();
	
	@Query(value= "SELECT * FROM mobiletable WHERE brand = ?1",nativeQuery=true)
	public List<MobileEntity> getBrandName(String a);
	
	@Query(value= "SELECT * FROM mobiletable WHERE price = ?1",nativeQuery=true)
	public List<MobileEntity> getPrice(Integer a);
	
	@Query(value = "SELECT e FROM MobileEntity e WHERE e.brand = ?1")
	public List<MobileEntity> getBrandName1(String a);
	
	@Query(value = "SELECT e.brand FROM MobileEntity e")
	public List<String> getBrand1();
	
	@Query(value= "SELECT e FROM MobileEntity e WHERE e.price  BETWEEN  ?1 and ?2")
	List <MobileEntity> getBetweenPrice(Integer a, Integer b);
	
	@Query(value = "Select * from mobiletable where brand = ?1",nativeQuery=true)
	public List<MobileEntity> getbrandname(String a);
	
	@Query(value = "Select * from mobiletable where color = ?1",nativeQuery=true)
	public List<MobileEntity> getbrandcolor(String a);
}
