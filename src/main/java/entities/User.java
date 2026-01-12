package entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "USERS")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "USER_ID")
    private Long id;

    @Column(name = "USERNAME", unique = true, nullable = false, length = 100)
    private String username;

    @Column(name = "PASSWORD", nullable = false, length = 255)
    private String password;

    @Column(name = "EMAIL", length = 150)
    private String email;

    @Column(name = "ENABLED")
    private boolean enabled = true;

    private String contact;
    private String photo;
    private String gender;
    private String bio;
    
    
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserRole> roles = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "cityid")
    private City city;
    
    @OneToMany(mappedBy = "user")
    private List<Business> blist= new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private List<Review> rlist=new ArrayList<>();
    
    @OneToMany(mappedBy = "user")
    private List<Save> slist=new ArrayList<>();
    
    @OneToMany(mappedBy = "user")
    private List<Posts> plist=new ArrayList<>();
    
    @OneToMany(mappedBy = "user")
    private List<Postlike> plklist= new ArrayList<>();
    
    @OneToMany(mappedBy = "user")
    private List<Comment> comlist= new ArrayList<>();

    public User() {}

    // convenience constructor
    public User(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.enabled = true;
    }

    // helper to add role
    public void addRole(String roleName) {
        UserRole ur = new UserRole(this, roleName);
        roles.add(ur);
    }

    // helper to remove role
    public void removeRole(String roleName) {
        roles.removeIf(r -> r.getRoleName().equals(roleName));
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public List<UserRole> getRoles() { return roles; }
    public void setRoles(List<UserRole> roles) {
        this.roles = roles;
        // ensure bi-directional
        for (UserRole r : roles) {
            r.setUser(this);
        }
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public List<Business> getBlist() {
        return blist;
    }

    public void setBlist(List<Business> blist) {
        this.blist = blist;
    }

    public List<Review> getRlist() {
        return rlist;
    }

    public void setRlist(List<Review> rlist) {
        this.rlist = rlist;
    }

    public List<Save> getSlist() {
        return slist;
    }

    public void setSlist(List<Save> slist) {
        this.slist = slist;
    }

    public List<Posts> getPlist() {
        return plist;
    }

    public void setPlist(List<Posts> plist) {
        this.plist = plist;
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

    
    
    @Override
    public String toString() {
        return "User{" + "id=" + id + ", username=" + username + '}';
    }
}