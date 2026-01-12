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
public class Posts implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postid;
    private String title;
    private String description;
    private String thumbnail;
    
    @ManyToOne
    @JoinColumn(name = "id")
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "businessid")
    private Business business;
    
    @OneToMany(mappedBy = "post")
    private List<Postlike> plklist=new ArrayList<>();
    
    @OneToMany(mappedBy = "post")
    private List<Comment> comlist= new ArrayList<>();

    public Long getPostid() {
        return postid;
    }

    public void setPostid(Long postid) {
        this.postid = postid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    

    public Business getBusiness() {
        return business;
    }

    public void setBusiness(Business business) {
        this.business = business;
    }

    public List<Postlike> getPlklist() {
        return plklist;
    }

    public void setPlklist(List<Postlike> plklist) {
        this.plklist = plklist;
    }

    public List<Comment> getComlist() {
        return comlist;
    }

    public void setComlist(List<Comment> comlist) {
        this.comlist = comlist;
    }

    
    
}
