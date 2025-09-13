package com.dao;


	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Repository;

	import com.Entity.MobileEntity;
	import com.Repository.MobileRepository;
	@Repository
	public class Mobiledao {
		@Autowired
		MobileRepository mr;

		public String getmob(List<MobileEntity> m) {
			mr.saveAll(m);
			return "saved Succesfully";
		}
		public List<MobileEntity> mo() {
			
			return mr.findAll();
		}

		public MobileEntity getid(int a) {
			return mr.findById(a).orElse(null);
		}
		public String del(int b) {
			mr.deleteById(b);
			return "Deleted Succecfully";
		}
        public String updating(MobileEntity a,int i) {
        	MobileEntity mobile=mr.findById(i).get();
        	mobile.setBrand(a.getBrand());
        	mobile.setPrice(a.getPrice());
        	mr.save(mobile);
        	return "Updated succesfully";
        }
		
        	
       
        }
		
		
	
	

