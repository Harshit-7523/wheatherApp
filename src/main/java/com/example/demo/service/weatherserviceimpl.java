package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.cache.weathercache;
import com.example.demo.entity.Weather;
import com.example.demo.repo.weatherrepo;

@Service

public class weatherserviceimpl implements weatherservice {
	@Autowired
	weatherrepo weatherrepo;

	weathercache cache = new weathercache();

	@Override
	public void saveweatherdetails(Weather w) {
		// TODO Auto-generated method stub

		weatherrepo.save(w);
	}

	@Override
	public Weather getweatherdetails(int ID) {

		if (cache.checkdataInDb(ID)) {

			return cache.getdatafromcache(ID);

		}
          System.out.println("data fatching DB");
		Weather w = weatherrepo.findById(ID).get();

		cache.storeData(w);

		return w;
	}

}
