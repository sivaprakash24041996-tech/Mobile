
	package com.controller;

	import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RestController;

	import com.Entity.MobileEntity;
	import com.service.Mobileservice;
	import java.util.List;

	@RestController
	@RequestMapping(value ="/getDetails")
	public class Mobilecontroller {
		@Autowired
		Mobileservice ms;
		@PostMapping(value="/getmobile")
		public String getmob(@RequestBody List<MobileEntity> m) {
			return ms.getmob(m);	
	}
		@GetMapping(value="/getres")
		public List<MobileEntity> mo() {
			return ms.mo();
			
		}
		@GetMapping(value="/findres/{a}")
		public MobileEntity getid(@PathVariable int a) {
			return ms.getid(a);
		}
		@DeleteMapping(value="/finddel/{b}")
		public String del(@PathVariable int b) {
			return ms.del(b);
		}
		@PutMapping(value="/getupdate/{i}")
		public String updating(@RequestBody MobileEntity a,@PathVariable int i) {
			return ms.updating(a,i);
		}
	}
	

