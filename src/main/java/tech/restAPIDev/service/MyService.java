package tech.restAPIDev.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.restAPIDev.entity.db1.DataEntity;
import tech.restAPIDev.repository.db1.DataRepository;



@Service
public class MyService {
	
	@Autowired
	public DataRepository repository;
	
	public Map<Integer, Integer> readSales() {
		Map<Integer, Integer> map = new LinkedHashMap<>();
			map.put(2001, 2000);
			map.put(2002, 2005);
			map.put(2003, 2100);
			map.put(2004, 7000);
			map.put(2005, 1950);
			map.put(2006, 6000);
			map.put(2007, 5090);
			map.put(2008, 4000);
			
			return map;
	}
	
	public List<DataEntity> readAllResources() {
		return repository.findAll();
	}
}


