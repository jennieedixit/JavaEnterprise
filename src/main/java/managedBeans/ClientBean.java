/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managedBeans;

import ejbs.operationLocal;
import entities.Book;
import entities.Business;
import entities.Category;
import entities.City;
import entities.Comment;
import entities.Postlike;
import entities.Posts;
import entities.Review;
import entities.Save;
import entities.State;
import entities.Subcategory;
import entities.User;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.ValidatorException;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.http.Part;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.xml.crypto.Data;
import java.util.stream.Collectors;

@Named("clientBean")
@SessionScoped
public class ClientBean implements Serializable {
    @EJB operationLocal ol;
    
    private List<User> usrlist= new ArrayList<>();
    private Part file;
    private String countryCode;
    private String selectedCountry;
    @PersistenceContext
    private EntityManager em;
    private boolean userAlreadyReviewed = false;
    private Long catid;
    private Long stateid;
    
    @Inject
    userSessions usersession;
    
    private List<Business> top5;
    @PostConstruct
    public void init() {
        top5=ol.getTop5Businesses();
        ctlist=ol.getAllCity();
        stlist=ol.getAllState();
        catlist=ol.getAllCategory();
        sublist=ol.getAllSubcategory();
        bslist=ol.getAllBusiness();
    }

    public List<Business> getTop5() {
        return top5;
    }

    public void setTop5(List<Business> top5) {
        this.top5 = top5;
    }
    
    
    private Subcategory sub= new Subcategory();
    private Long subid;
    private List<Subcategory> sublist= new ArrayList<>();
    
    public List<Subcategory> getSubcategoryList(){
        return ol.getAllSubcategory();
    }
    
    private City city= new City();
    private Long ctid;
    private List<City> ctlist= new ArrayList<>();
    private List<State> stlist= new ArrayList<>();
    private List<Category> catlist= new ArrayList<>();
    
    public List<City> getCityList(){
        return ol.getAllCity();
    }
    
    private Posts post=new Posts();
    private Long postid;
    private List<Posts> postlist=new ArrayList<>();
    
    public List<Posts> getAllPostList(){
        return ol.getAllPost();
    }
    
    
    private Postlike pl= new Postlike();
    private Long plid;
    List<Postlike> pllist=new ArrayList<>();
        
    public List<Postlike> getpostLikeList(){
        return ol.getAllPostlike();
    }
    
    public List<Postlike> getAllPostLike(){
        return ol.getAllPostlike();
    }
    
    
    private Business busi= new Business();
    private Long bsid;
    private List<Business> bslist= new ArrayList<>();
    
    public List<Business> getBusinessList(){
        return ol.getAllBusiness();
    }
    
   
     private User user=new User();
     private Long id;
     private List<User> userlist= new ArrayList<>();

     public List<User> getAllUsers(){
         return ol.getAllUser();
     }
     
     public List<User> getUserList(){
       return ol.getAllUser();
   }
     
    private Comment cmt=new Comment();
    private Long cmtid;
    List<Comment> cmtlist=new ArrayList<>();
    
    public List<Comment> getCommentList(){
        return ol.getAllComment();
    }

    private Review reviews= new Review();
    private Long revid;
    List<Review> revlist= new ArrayList<>();
    
    public List<Review> getReviewList(){
        return ol.getAllReview();
    }

    public EntityManager getEm() {
        return em;
    }

    public List<State> getStlist() {
        return stlist;
    }

    public void setStlist(List<State> stlist) {
        this.stlist = stlist;
    }

    public Long getCatid() {
        return catid;
    }

    public void setCatid(Long catid) {
        this.catid = catid;
    }

    public Long getStateid() {
        return stateid;
    }

    public void setStateid(Long stateid) {
        this.stateid = stateid;
    }

    
    public List<Category> getCatlist() {
        return catlist;
    }

    public void setCatlist(List<Category> catlist) {
        this.catlist = catlist;
    }

    
    public void setEm(EntityManager em) {
        this.em = em;
    }
    
    public Review getReviews() {
        if (reviews == null) {
            reviews = new Review();
        }
        return reviews;
    }

    public void setReviews(Review reviews) {
        this.reviews = reviews;
    }
    
    public Long getRevid() {
        return revid;
    }

    public void setRevid(Long revid) {
        this.revid = revid;
    }
    public String getSelectedCountry() {
        return selectedCountry;
    }

    public void setSelectedCountry(String selectedCountry) {
        this.selectedCountry = selectedCountry;
    }
    public List<Review> getRevlist() {
        return revlist;
    }

    public void setRevlist(List<Review> revlist) {
        this.revlist = revlist;
    }
    
    public boolean isUserAlreadyReviewed() {
    return userAlreadyReviewed;
}

public void setUserAlreadyReviewed(boolean userAlreadyReviewed) {
    this.userAlreadyReviewed = userAlreadyReviewed;
}
    public Comment getCmt() {
        if (cmt == null) {
            cmt = new Comment();
        }
        return cmt;
    }

    public void setCmt(Comment cmt) {
        this.cmt = cmt;
    }

    public Long getCmtid() {
        return cmtid;
    }

    public void setCmtid(Long cmtid) {
        this.cmtid = cmtid;
    }

    public List<Comment> getCmtlist() {
        return cmtlist;
    }

    public void setCmtlist(List<Comment> cmtlist) {
        this.cmtlist = cmtlist;
    }
    
    
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<User> getUserlist() {
        return userlist;
    }

    public void setUserlist(List<User> userlist) {
        this.userlist = userlist;
    }
     
     
    public operationLocal getOl() {
        return ol;
    }

    public void setOl(operationLocal ol) {
        this.ol = ol;
    }

    public Business getBusi() {
        return busi;
    }

    public void setBusi(Business busi) {
        this.busi = busi;
    }

    public Long getBsid() {
        return bsid;
    }

    public void setBsid(Long bsid) {
        this.bsid = bsid;
    }

    public List<Business> getBslist() {
        return bslist;
    }

    public void setBslist(List<Business> bslist) {
        this.bslist = bslist;
    }

    public List<User> getUsrlist() {
        return usrlist;
    }

    public void setUsrlist(List<User> usrlist) {
        this.usrlist = usrlist;
    }
   
    
    public Subcategory getSub() {
        return sub;
    }

    public void setSub(Subcategory sub) {
        this.sub = sub;
    }

    public Long getSubid() {
        return subid;
    }

    public void setSubid(Long subid) {
        this.subid = subid;
    }

    public List<Subcategory> getSublist() {
        return sublist;
    }

    public void setSublist(List<Subcategory> sublist) {
        this.sublist = sublist;
    }
    
    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public Long getCtid() {
        return ctid;
    }

    public void setCtid(Long ctid) {
        this.ctid = ctid;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }
    
    public List<City> getCtlist() {
        return ctlist;
    }

    public void setCtlist(List<City> ctlist) {
        this.ctlist = ctlist;
    }

    public userSessions getUsersession() {
        return usersession;
    }

    public void setUsersession(userSessions usersession) {
        this.usersession = usersession;
    }
    
    public Part getFile() {
        return file;
    }

    public void setFile(Part file) {
        this.file = file;
    }

    public Posts getPost() {
        return post;
    }

    public void setPost(Posts post) {
        this.post = post;
    }

    public Long getPostid() {
        return postid;
    }

    public void setPostid(Long postid) {
        this.postid = postid;
    }

    public List<Posts> getPostlist() {
        return postlist;
    }

    public void setPostlist(List<Posts> postlist) {
        this.postlist = postlist;
    }
    
    
     // jakarta.servlet.http.Part
    public void validateImage(FacesContext context, UIComponent component, Object value) {

    // JSF-submitted value (MOST IMPORTANT)
    Part filePart = (Part) value;

    // also sync with bean field
    this.file = filePart;

    if (filePart == null || filePart.getSize() == 0) {
        throw new ValidatorException(
            new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "Image required",
                "Please upload an image"));
    }

    String fileName = filePart.getSubmittedFileName().toLowerCase();

    if (!(fileName.endsWith(".jpg") || fileName.endsWith(".png"))) {
        throw new ValidatorException(
            new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "Invalid image",
                "Only JPG and PNG files are allowed"));
    }
}

    public void prepareAdd() {
        busi = new Business(); // Reset business object
        file = null;           // Reset uploaded file
        subid = null;          // Reset selected subcategory
        ctid = null;           // Reset selected city
    }
    public String save() {
        
        Subcategory s1=ol.getAllSubcategoryById(subid);
        busi.setSubcat(s1);

        City c1=ol.getAllCityById(ctid);
        busi.setCity(c1);

        busi.setUser(ol.getuserbyusername(usersession.getUsername()));
        
        try {
                // **** 1. Choose a permanent folder OUTSIDE Payara ****
                String uploadRoot = "D:/Uploads";   // CHANGE THIS PATH as needed

                // Create the folder if it does not exist
                Path uploadDir = Paths.get(uploadRoot);
                if (!Files.exists(uploadDir)) {
                    Files.createDirectories(uploadDir);
                }

                // **** 2. Handle file upload ****
                if (file != null && file.getSize() > 0) {

                    // original user file name
                    String submitted = Paths.get(file.getSubmittedFileName())
                                            .getFileName().toString();

                    // unique name to avoid collisions
                    String unique = UUID.randomUUID().toString() + "_" + submitted;

                    // where to save the uploaded file
                    Path target = uploadDir.resolve(unique);

                    // copy stream -> file
                    try (InputStream in = file.getInputStream()) {
                        Files.copy(in, target, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    }

                    // store only filename in DB
                    busi.setThumbnail(unique);
                }

                // **** 3. Save book to database ****
                if (busi.getBusinessid() == null) {
                    ol.addBusiness(busi);
                    busi=null;
                } else {
                    ol.updateBusiness(busi);
                }

                // **** 4. Reset page state ****
                bslist=ol.getAllBusiness();
                busi=new Business();
                file = null;
                
                return "myprofile?faces-redirect=true";

            } 
        catch (Exception ex) {
                ex.printStackTrace();
                return null;
            }
        }
   
    public String loadUpd(Long uid){
        busi=ol.getAllBusinessById(uid);
        if(busi.getSubcat()!=null && busi.getCity()!=null){
            subid=busi.getSubcat().getSubcatid();
            ctid=busi.getCity().getCityid();
        }
        sublist=ol.getAllSubcategory();
        ctlist=ol.getAllCity();
        return "updbusiness";
    }
    
    public String updbusiness(){
        Subcategory s=ol.getAllSubcategoryById(subid);
        City c=ol.getAllCityById(ctid);
        busi.setSubcat(s);
        busi.setCity(c);
        try {
                // **** 1. Choose a permanent folder OUTSIDE Payara ****
                String uploadRoot = "D:/Uploads";   // CHANGE THIS PATH as needed

                // Create the folder if it does not exist
                Path uploadDir = Paths.get(uploadRoot);
                if (!Files.exists(uploadDir)) {
                    Files.createDirectories(uploadDir);
                }

                // **** 2. Handle file upload ****
                if (file != null && file.getSize() > 0) {

                    // original user file name
                    String submitted = Paths.get(file.getSubmittedFileName())
                                            .getFileName().toString();

                    // unique name to avoid collisions
                    String unique = UUID.randomUUID().toString() + "_" + submitted;

                    // where to save the uploaded file
                    Path target = uploadDir.resolve(unique);

                    // copy stream -> file
                    try (InputStream in = file.getInputStream()) {
                        Files.copy(in, target, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    }

                    // store only filename in DB
                    busi.setThumbnail(unique);
                }

                // **** 3. Save book to database ****
                if (busi.getBusinessid() == null) {
                    ol.addBusiness(busi);
                } else {
                    ol.updateBusiness(busi);
                }

                // **** 4. Reset page state ****
                bslist=ol.getAllBusiness();
                busi=new Business();
                file = null;
                busi=null;
                return "mybusiness.jsf?faces-redirect=true";

            } 
        catch (Exception ex) {
                ex.printStackTrace();
                return null;
            }
    }
    
    public String deletebusiness(Long did){
        ol.removeBusiness(did);
        return "mybusiness.jsf?faces-redirect=true";
    }
    
    public String loadDetails(Long bid){
        busi=ol.getAllBusinessById(bid);
        hasSavedPost=ol.hasSaved(bid, ol.getuserbyusername(usersession.getUsername()).getId());
        bsid=bid;
        loadBusinessReviews(bid);
        Long uid = usersession.getU().getId();
        userAlreadyReviewed = ol.hasUserReviewed(bid,uid);
        
        return "businessdetails?faces-redirect=true";
    }
    
    public String loadOtherProfile(Long uid){
        user=ol.getUserById(uid);
        if(user.getUsername().equals(usersession.getUsername())){
            return "myprofile?faces-redirect=true";
        }
        else{
            return "otherprofile?faces-redirect=true";
        }
    }
   
    public String loadUpdProfile(Long uid){
        user=ol.getUserById(uid);
        if(user.getId()!=null && user.getCity()!=null){
            ctid=user.getCity().getCityid();
        }
        ctlist=ol.getAllCity();
        return "updprofile";
        
    }
    
    public String updprofile(){
        City c=ol.getAllCityById(ctid);
        user.setCity(c);
        ol.updateUser(user);
        try {
                // **** 1. Choose a permanent folder OUTSIDE Payara ****
                String uploadRoot = "D:/Uploads";   // CHANGE THIS PATH as needed

                // Create the folder if it does not exist
                Path uploadDir = Paths.get(uploadRoot);
                if (!Files.exists(uploadDir)) {
                    Files.createDirectories(uploadDir);
                }

                // **** 2. Handle file upload ****
                if (file != null && file.getSize() > 0) {

                    // original user file name
                    String submitted = Paths.get(file.getSubmittedFileName())
                                            .getFileName().toString();

                    // unique name to avoid collisions
                    String unique = UUID.randomUUID().toString() + "_" + submitted;

                    // where to save the uploaded file
                    Path target = uploadDir.resolve(unique);

                    // copy stream -> file
                    try (InputStream in = file.getInputStream()) {
                        Files.copy(in, target, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    }

                    // store only filename in DB
                    user.setPhoto(unique);
                }

                // **** 3. Save book to database ****
                ol.updateUser(user);

        // 🔥 VERY IMPORTANT: Refresh session user
                user = ol.getUserById(user.getId());

                // **** 4. Reset page state ****
                
                
                return "/myprofile?faces-redirect=true";

            } 
        catch (Exception ex) {
                ex.printStackTrace();
                return null;
            }
    }
    
    public String loadAddBusiness(){
        
        return "addbusiness";
    }
    
    public String loadMyBusiness(){
        return "mybusiness";
    }
    public String loadPosts(){
        post= new Posts();
        return "addposts";
    }
    
public List<Business> getMyBusinessList() {

    String loggedUsername = usersession.getUsername();

    return ol.getAllBusiness()
             .stream()
             .filter(b -> b.getUser() != null &&
                          b.getUser().getUsername().equals(loggedUsername))
             .collect(Collectors.toList());
}

    public String save1() {
        
        Business selectedBusiness = ol.getAllBusinessById(bsid);
        post.setBusiness(selectedBusiness);
        post.setUser(ol.getuserbyusername(usersession.getUsername()));
        
        try {
                // **** 1. Choose a permanent folder OUTSIDE Payara ****
                String uploadRoot = "D:/Uploads";   // CHANGE THIS PATH as needed

                // Create the folder if it does not exist
                Path uploadDir = Paths.get(uploadRoot);
                if (!Files.exists(uploadDir)) {
                    Files.createDirectories(uploadDir);
                }

                // **** 2. Handle file upload ****
                if (file != null && file.getSize() > 0) {

                    // original user file name
                    String submitted = Paths.get(file.getSubmittedFileName())
                                            .getFileName().toString();

                    // unique name to avoid collisions
                    String unique = UUID.randomUUID().toString() + "_" + submitted;

                    // where to save the uploaded file
                    Path target = uploadDir.resolve(unique);

                    // copy stream -> file
                    try (InputStream in = file.getInputStream()) {
                        Files.copy(in, target, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    }

                    // store only filename in DB
                    post.setThumbnail(unique);
                }

                // **** 3. Save book to database ****
                if (post.getPostid() == null) {
                    ol.addPost(post);
                    post=null;
                } else {
                    ol.updatePost(post);
                    post=null;
                }

                // **** 4. Reset page state ****
                postlist=ol.getAllPost();
                post=new Posts();
                file = null;
                
                return "myposts.jsf?faces-redirect=true";

            } 
        catch (Exception ex) {
                ex.printStackTrace();
                return null;
            }
        }
    
        boolean hasLikedPost;
        boolean hasSavedPost;
    public boolean isHasLikedPost() {
        return hasLikedPost;
    }
    

    public void setHasLikedPost(boolean hasLikedPost) {
        this.hasLikedPost = hasLikedPost;
    }

    public boolean isHasSavedPost() {
        return hasSavedPost;
    }

    public void setHasSavedPost(boolean hasSavedPost) {
        this.hasSavedPost = hasSavedPost;
    }
    
    
        
        public String loadPostDetail(Long pid){
            post=ol.getAllPostById(pid);
            hasLikedPost=ol.hasLiked(pid, ol.getuserbyusername(usersession.getUsername()).getId());            
            this.cmt = new Comment();  
            return "postdetail?faces-redirect=true";
        }
        
        public String addcmt(Long pid,Long uid){
            ol.addComment(cmt.getComments(), ol.getAllPostById(pid).getPostid(),uid);
            this.cmtlist=ol.getCommentsByPost(pid);
            cmt=null;
            return "postdetail?faces-redirect=true";
        }
        
        public List<Posts> getBusinessPosts() {
    if (busi == null || busi.getBusinessid() == null) {
        return new ArrayList<>();
    }
    return ol.getPostsByBusinessId(busi.getBusinessid());
    }

    public String deletePost(Long did){
        ol.removePost(did);
        return "myposts?faces-redirect=true";
    }
        
        

        

    public Postlike getPl() {
        return pl;
    }

    public void setPl(Postlike pl) {
        this.pl = pl;
    }

    public Long getPlid() {
        return plid;
    }

    public void setPlid(Long plid) {
        this.plid = plid;
    }

    public List<Postlike> getPllist() {
        return pllist;
    }

    public void setPllist(List<Postlike> pllist) {
        this.pllist = pllist;
    }
        
     public String addlike(Long pid){
         ol.addPostlike(pid,usersession.getU().getId());
         this.post=ol.getAllPostById(pid);
         hasLikedPost=true;
         return "postdetail";
     }
     
     public String delLike(Long pid){
         ol.removerPostlike(pid,usersession.getU().getId());
         this.post=ol.getAllPostById(pid);
         hasLikedPost=false;
         return "postdetail";
     }
     
     public int getLikeCount(){
         if(getpostLikeList()==null) return 0;
         
         return (int) getpostLikeList().stream()
                 .filter(l->Objects.equals(l.getPost().getPostid(), post.getPostid()))
                 .count();
     }
     
     private Save saves=new Save();
     private Long svid;
     List<Save> svlist= new ArrayList<>();
     
     public List<Save> getSaveList(){
         return ol.getAllSave();
     }

    public Save getSaves() {
        return saves;
    }

    public void setSaves(Save saves) {
        this.saves = saves;
    }

    

    public Long getSvid() {
        return svid;
    }

    public void setSvid(Long svid) {
        this.svid = svid;
    }

    public List<Save> getSvlist() {
        return svlist;
    }

    public void setSvlist(List<Save> svlist) {
        this.svlist = svlist;
    }
     
     
    public String addSave(Long bid){
        ol.addSave(bid,usersession.getU().getId());
        this.busi=ol.getAllBusinessById(bid);
        hasSavedPost=true;
        return "businessdetails?faces-redirect=true";
    }
    
    public String delSave(Long bid){
        ol.removeSave(bid,usersession.getU().getId());
        this.busi=ol.getAllBusinessById(bid);
        hasSavedPost=false;
        return "businessdetails?faces-redirect=true";
    }
       

     public int getSaveCount(){
         if(getSaveList()==null) return 0;
         
         return (int) getSaveList().stream()
                 .filter(l->Objects.equals(l.getBusiness().getBusinessid(), busi.getBusinessid()))
                 .count();
     }
     
//     public String loadSaveDetail(Long bid){
//            sv=ol.getAllSaveById(bid);
//            hasSavedPost=ol.hasSaved(bid, ol.getuserbyusername(usersession.getUsername()).getId());
//            return "businessdetails?faces-redirect=true";
//        }
    public String addrev(Long bid) {
        reviews.setBusiness(ol.getAllBusinessById(bid));
        reviews.setUser(usersession.getU());
        reviews.setDatetime(new Date().toString());
        ol.addReviewSir(reviews);
        this.revlist = ol.getReviewsByBusiness(bid);
        reviews=null;
        userAlreadyReviewed=true;
        return "businessdetails?faces-redirect=true";
    }



    // 1️⃣ Date must not be past
public void validateFutureDate(FacesContext context, UIComponent comp, Object value) {
    LocalDate selectedDate = ((Date) value).toInstant()
            .atZone(ZoneId.systemDefault())
            .toLocalDate();

    if (selectedDate.isBefore(LocalDate.now())) {
        throw new ValidatorException(
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                        "Date cannot be in the past", null));
    }
}
     

public boolean contactExists(String contact) {
    Long count = em.createQuery(
        "SELECT COUNT(b) FROM Business b WHERE b.contactno = :contact",
        Long.class)
        .setParameter("contact", contact)
        .getSingleResult();

    return count > 0;
}

public void validateContact(FacesContext context,
                            UIComponent component,
                            Object value) {

    if (value == null) return;

    String number = value.toString().trim();

    // 1️⃣ Pattern check (6–9 + 10 digits)
    if (!number.matches("^[6-9][0-9]{9}$")) {
        throw new ValidatorException(
            new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "Enter valid 10-digit mobile number starting with 6–9",
                null
            )
        );
    }

    // 2️⃣ Uniqueness check (DB)
    if (contactExists(number)) {
        throw new ValidatorException(
            new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "This contact number is already registered",
                null
            )
        );
    }
}


private boolean emailExists(String email) {
    String jpql = "SELECT COUNT(u) FROM Business u WHERE LOWER(u.email) = :email";
    Long count = em.createQuery(jpql, Long.class)
                   .setParameter("email", email.toLowerCase())
                   .getSingleResult();
    return count > 0;
}

public void validateEmail(FacesContext context, UIComponent component, Object value) throws ValidatorException {
    String email = value.toString();

    if (emailExists(email)) {
        throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, 
            "This email is already registered", null));
    }
}


    public String deleteComm(Long did,Long pid){
        ol.removeComment(did);
         post=ol.getAllPostById(pid);
            hasLikedPost=ol.hasLiked(pid, ol.getuserbyusername(usersession.getUsername()).getId());
            this.cmt = new Comment();  
        return "postdetail?faces-redirect=true";
    }
    
    
    public List<Integer> generateStars(int rating) {
    return java.util.stream.IntStream.range(0, rating)
            .boxed()
            .collect(Collectors.toList());
}

    
    public void loadBusinessReviews(Long bid) {
    this.revlist = ol.getReviewsByBusiness(bid);
}

    
    public List<Subcategory> getAllSubList(){
        return ol.getAllSubcategory();
    }
     
    public String searchBySubcat(){
        bslist=ol.getbusibysubcat(subid);
        return "allbusiness?faces-redirect=true";
    }
    public String searchByCity(){
        bslist=ol.getbusibycity(ctid);
        return "allbusiness?faces-redirect=true";
    }
    
    public String reset(){
        bslist=ol.getAllBusiness();
        return "allbusiness?faces-redirect=true";
    }
}
