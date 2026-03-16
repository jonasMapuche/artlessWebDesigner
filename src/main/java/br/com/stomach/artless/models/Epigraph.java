package br.com.stomach.artless.models;

import java.time.LocalDate;

public class Epigraph {
	public String name;
	public LocalDate date_in;
	public LocalDate date_out;
	public String title;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return this.name;
	}
	
	public void setDate_in(LocalDate datein) {
		this.date_in = datein;
	}
	
	public LocalDate getDate_in() {
		return this.date_in;
	}
	
	public void setDate_out(LocalDate date_out) {
		this.date_out = date_out;
	}
	
	public LocalDate getDate_out() {
		return this.date_out;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public String getTitle() {
		return this.title;
	}

}
