package org.openarcadia;

import javax.persistence.*;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookId;
    @Column
    private String bookName;
    
    @Embedded
    private publication p;
    	
    
    private publication getpublication() {
    	return p;
    }
    
    public void setpublisher(publication p) {
    	this.p=p;
    }
    

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }
    public void setBookName(String bookName) {
        this.bookName = bookName;
    }
}
