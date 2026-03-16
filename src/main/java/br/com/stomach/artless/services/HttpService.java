package br.com.stomach.artless.services;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import br.com.stomach.artless.models.Artless;
import br.com.stomach.artless.models.NameRequest;
import br.com.stomach.artless.models.RangeRequest;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
public class HttpService {

	boolean _error_on = true;
	boolean _error_off = false;
	private RestClient _restClient = null;
	private String _url_genuine = "http://localhost:8090/"; 

    public HttpService() {
        this._restClient = RestClient.create();
    }

    public String getGenuine() throws Exception {
    	try {
    		if (this._error_off) throw new Exception("Error get genuine!");
	    	String address = this._url_genuine;
	    	String result = this._restClient.get()
	                .uri(address)
	                .retrieve()
	                .body(String.class);
	    	return result;
    	} catch (Exception e) {
    		throw new Exception(e);
    	}
    }
    
    public String getGenuineAll() throws Exception {
    	try {
    		if (this._error_off) throw new Exception("Error get genuine!");
	    	String address = this._url_genuine + "all";
	    	String result = this._restClient.get()
	                .uri(address)
	                .retrieve()
	                .body(String.class);
	    	return result;
    	} catch (Exception e) {
    		throw new Exception(e);
    	}
    }
    
    public List<Artless> getDeserialize(String json) throws Exception {
    	try {
    		if (this._error_off) throw new Exception("Error get deserialize!");
    		ObjectMapper objectMapper = new ObjectMapper();
    		
    		List<Artless> artless = objectMapper.readValue(
    			    json, 
    			    new TypeReference<List<Artless>>(){}
    			);
    		return artless;
    	} catch (Exception e) {
    		throw new Exception(e);
    	}
    }
    
    public String postGenuineName(NameRequest name) throws Exception {
    	try {
    		if (this._error_off) throw new Exception("Error post genuine name!");
	    	String address = this._url_genuine + "name";
	    	String result = this._restClient.post()
	            .uri(address)
	            .contentType(MediaType.APPLICATION_JSON)
	            .body(name)
	            .retrieve()
	            .body(String.class);
    		return result;
    	} catch (Exception e) {
    		throw new Exception(e);
    	}
    }
    
    public String getGenuineFramework(String framework) throws Exception {
    	try {
    		if (this._error_off) throw new Exception("Error get genuine framework!");
	    	String address = this._url_genuine + "framework?name=" + framework;
	    	String result = this._restClient.get()
	                .uri(address)
	                .retrieve()
	                .body(String.class);
	    	return result;
    	} catch (Exception e) {
    		throw new Exception(e);
    	}
    }
    
    public String postGenuineRange(RangeRequest range) throws Exception {
    	try {
    		if (this._error_off) throw new Exception("Error post genuine name!");
	    	String address = this._url_genuine + "range";
	    	String result = this._restClient.post()
	            .uri(address)
	            .contentType(MediaType.APPLICATION_JSON)
	            .body(range)
	            .retrieve()
	            .body(String.class);
    		return result;
    	} catch (Exception e) {
    		throw new Exception(e);
    	}
    }
}
