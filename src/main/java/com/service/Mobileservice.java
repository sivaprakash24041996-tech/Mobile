package com.service;

import java.util.List;

import com.Entity.MobileEntity;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import com.dao.Mobiledao;
	@Service
	public class Mobileservice {
		@Autowired
		Mobiledao ms;

		public String getmob(List<MobileEntity> m) {
			return ms.getmob(m);
		}
		public List<MobileEntity> mo() {
			// TODO Auto-generated method stub
			return ms.mo();
		}
		public MobileEntity getid(int a) {
			return ms.getid(a);
		}
		public String del(int b) {
			// TODO Auto-generated method stub
			return ms.del(b);
		}
		public String updating(MobileEntity a, int i) {
			// TODO Auto-generated method stub
			return ms.updating(a,i);
		}
		
		}
		
	
	


