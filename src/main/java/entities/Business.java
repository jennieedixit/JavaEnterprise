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
public class Business implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long businessid;
    private String title;
    private String thumbnail;
    private String description;
    private String establishdate;
    private String regdate;
    private String contactno;
    private String email;
    private String website;
    private String address;

    @ManyToOne
    @JoinColumn(name = "subcatid")
    private Subcategory subcat;
    
    @ManyToOne
    @JoinColumn(name = "cityid")
    private City city;
    
    @ManyToOne
    @JoinColumn(name = "id")
    private User user;
    
    
    @OneToMany(mappedBy = "business")
    private List<Businessimage> bilist= new ArrayList<>();
        
    @OneToMany(mappedBy = "business")
    private List<Review> rlist=new ArrayList<>();
    
    @OneToMany(mappedBy = "business")
    private List<Service> slist=new ArrayList<>();
    
    @OneToMany(mappedBy = "business")
    private List<Save> savelist=new ArrayList<>();
    
    @OneToMany(mappedBy = "business")
    private List<Posts> plist=new ArrayList<>();

    public Long getBusinessid() {
        return businessid;
    }

    public void setBusinessid(Long businessid) {
        this.businessid = businessid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEstablishdate() {
        return establishdate;
    }

    public void setEstablishdate(String establishdate) {
        this.establishdate = establishdate;
    }

    public String getRegdate() {
        return regdate;
    }

    public void setRegdate(String regdate) {
        this.regdate = regdate;
    }

    public String getContactno() {
        return contactno;
    }

    public void setContactno(String contactno) {
        this.contactno = contactno;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Subcategory getSubcat() {
        return subcat;
    }

    public void setSubcat(Subcategory subcat) {
        this.subcat = subcat;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    
    public List<Businessimage> getBilist() {
        return bilist;
    }

    public void setBilist(List<Businessimage> bilist) {
        this.bilist = bilist;
    }

    public List<Review> getRlist() {
        return rlist;
    }

    public void setRlist(List<Review> rlist) {
        this.rlist = rlist;
    }

    public List<Service> getSlist() {
        return slist;
    }

    public void setSlist(List<Service> slist) {
        this.slist = slist;
    }

    public List<Save> getSavelist() {
        return savelist;
    }

    public void setSavelist(List<Save> savelist) {
        this.savelist = savelist;
    }

    public List<Posts> getPlist() {
        return plist;
    }

    public void setPlist(List<Posts> plist) {
        this.plist = plist;
    }

    
    

    
}
