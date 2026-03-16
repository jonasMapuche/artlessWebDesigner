package br.com.stomach.artless.models;

import java.time.LocalDate;
import java.util.List;

public class Artless {
	public List<String> name;
	public String framework;
	public LocalDate date_in;
	public LocalDate date_out;
	public String description;
	public Epigraph epigraph;
	
	public void setName(List<String> name) {
		this.name = name;
	}
	
	public List<String> getName() {
		return this.name;
	}
	
	public void setFramework(String framework) {
		this.framework = framework;
	}

	public String getFramework() {
		return this.framework;
	}

	public void setDate_in(LocalDate date_in) {
		this.date_in = date_in;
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
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getDescription() {
		return this.description;
	}
	
	public void setEpigraph(Epigraph epigraph) {
		this.epigraph = epigraph;
	}
	
	public Epigraph getEpigraph() {
		return this.epigraph;
	}
}
