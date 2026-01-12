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
public class City implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cityid;
    private String cityname;
    
    @OneToMany(mappedBy = "city")
    private List<User> ulist=new ArrayList<>();
    
    
    @OneToMany(mappedBy = "city")
    private List<Business> blist=new ArrayList<>();
    
    @ManyToOne()
    @JoinColumn(name = "stateid")
    private State states;

    public State getStates() {
        return states;
    }

    public void setStates(State states) {
        this.states = states;
    }
  

    public Long getCityid() {
        return cityid;
    }

    public void setCityid(Long cityid) {
        this.cityid = cityid;
    }

    public String getCityname() {
        return cityname;
    }

    public void setCityname(String cityname) {
        this.cityname = cityname;
    }

    public List<Business> getBlist() {
        return blist;
    }

    public void setBlist(List<Business> blist) {
        this.blist = blist;
    }

    public List<User> getUlist() {
        return ulist;
    }

    public void setUlist(List<User> ulist) {
        this.ulist = ulist;
    }
    
    
    
    
    
    
}
