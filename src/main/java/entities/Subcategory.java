/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jenika
 */
@Entity
public class Subcategory implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long subcatid;
    private String subcatname;
        
    @ManyToOne()
    @JoinColumn(name = "catid")
    private Category cat;
    
    @OneToMany(mappedBy = "subcat")
    private List<Business> blist=new ArrayList<>();

    public Long getSubcatid() {
        return subcatid;
    }

    public void setSubcatid(Long subcatid) {
        this.subcatid = subcatid;
    }

    public String getSubcatname() {
        return subcatname;
    }

    public void setSubcatname(String subcatname) {
        this.subcatname = subcatname;
    }

    public Category getCat() {
        return cat;
    }

    public void setCat(Category cat) {
        this.cat = cat;
    }

    public List<Business> getBlist() {
        return blist;
    }

    public void setBlist(List<Business> blist) {
        this.blist = blist;
    }
    
    
    
}
