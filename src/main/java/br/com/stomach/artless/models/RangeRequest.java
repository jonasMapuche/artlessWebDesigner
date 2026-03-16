package br.com.stomach.artless.models;

public class RangeRequest {
	public String date_in;
	public String date_out;
    
	public void setDate_in(String date_in) {
		this.date_in = date_in;
	}
	
	public String getDate_in() {
		return this.date_in;
	}
	
	public void setDate_out(String date_out) {
		this.date_out = date_out;
	}
	
	public String getDate_out() {
		return this.date_out;
	}
}