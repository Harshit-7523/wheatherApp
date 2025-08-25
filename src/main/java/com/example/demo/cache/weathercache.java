package com.example.demo.cache;

 
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.entity.Weather;

@Component
public class weathercache {
    
	List<Weather> l = new ArrayList();
   public void storeData(Weather w) { 
	   
	   System.out.println(" data is storeing is cache ");
	   
	     l.add(w);
	   
	   
   }
   
   
   
   // cache me data hai ya nhi ye method btaye ga :-----
   
   public boolean checkdataInDb(int cityId) {
	   
	   System.out.println("check data from cache");
	   
	   for (Weather w:l) {
		   
		   if(w.getCityID()==cityId) {
			   return true;
		   }
	   }
	   
	   return false;
	   
   }
   
   
   
   public Weather getdatafromcache(int cityID) {
	   
	   System.out.println("data is fatching from cache");
	   
	   for (Weather w:l) {
		   if(w.getCityID()==cityID) {
			   return w;
		   }
	   }
	   
	   return null;
   }
	
}
