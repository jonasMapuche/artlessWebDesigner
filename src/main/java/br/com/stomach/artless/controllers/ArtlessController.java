package br.com.stomach.artless.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.stomach.artless.models.Artless;
import br.com.stomach.artless.models.FrameworkRequest;
import br.com.stomach.artless.models.NameRequest;
import br.com.stomach.artless.models.RangeRequest;
import br.com.stomach.artless.services.HttpService;

@RestController
@RequestMapping("")
public class ArtlessController {
	
	@Autowired
    private HttpService _httpService;

    @GetMapping("/")
    public String index() {
        return "Spring Boot Web in Eclipse its work!";
    }

    @GetMapping("/genuine")
    public String getGenuine() throws Exception {
		try {
			return this._httpService.getGenuine();
		} catch (Exception e) {
			throw new Exception(e);
    	}
    }
    
    @GetMapping("/genuine/all")
    public List<Artless> getGenuineAll() throws Exception {
		try {
			String genuine = this._httpService.getGenuineAll();
			List<Artless> artless = this._httpService.getDeserialize(genuine);
			return artless;
			
		} catch (Exception e) {
			throw new Exception(e);
    	}
    }
    
    @PostMapping("/genuine/name")
    public List<Artless> postGenuineName(@RequestBody NameRequest name) throws Exception {
		try {
			String genuine = this._httpService.postGenuineName(name);
			List<Artless> artless = this._httpService.getDeserialize(genuine);
			return artless;
			
		} catch (Exception e) {
			throw new Exception(e);
    	}
    }
    
    @PostMapping("/genuine/framework")
    public List<Artless> postGenuineFramework(@RequestBody FrameworkRequest framework) throws Exception {
		try {
			List<Artless> artless = new ArrayList<>();
			framework.getFramework().forEach(value -> {
				String genuine = null;
				try {
					genuine = this._httpService.getGenuineFramework(value);
				} catch (Exception e) {
					e.printStackTrace();
				}
				List<Artless> ingenuous = new ArrayList<>();
				try {
					ingenuous = this._httpService.getDeserialize(genuine);
				} catch (Exception e) {
					e.printStackTrace();
				}
				ingenuous.forEach(item -> {
					artless.add(item);
				});
			});
			return artless;
			
		} catch (Exception e) {
			throw new Exception(e);
    	}
    }
    
    @PostMapping("/genuine/range")
    public List<Artless> postGenuineRange(@RequestBody RangeRequest range) throws Exception {
		try {
			String genuine = this._httpService.postGenuineRange(range);
			List<Artless> artless = this._httpService.getDeserialize(genuine);
			return artless;
		} catch (Exception e) {
			throw new Exception(e);
    	}
    }
}
