package org.openarcadia;
import javax.persistence.*;
@Embeddable
public class publication {
	private String publisher;
	private int year;
	public publication() {};
	public publication (String publisher, int year) {
		this.publisher = publisher;
		this.year = year;
	}
	public String getpublisher() {
		return publisher;
	}
	public void setpublisher(String publisher) {
		this.publisher=publisher;
	}
	public int getyear() {
		return year;
	}
	public void setyear(int year) {
		this.year=year;
	}
	

}
