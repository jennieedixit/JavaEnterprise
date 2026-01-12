/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejbs;

import entities.Business;
import entities.Businessimage;
import entities.Category;
import entities.City;
import entities.Comment;
import entities.Postlike;
import entities.Posts;
import entities.Review;
import entities.Save;
import entities.Service;
import entities.State;
import entities.Subcategory;
import entities.User;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Jenika
 */
@Stateless
public class operation implements operationLocal {
    @PersistenceContext(name = "my_pu")
    EntityManager em;

    @Override
    public void addState(State st) {
        em.persist(st);
    }

    @Override
    public void removeState(Long id) {
        State temp=em.find(State.class, id);
        em.remove(temp);
    }

    @Override
    public void updateState(State st) {
        em.merge(st);
    }

    @Override
    public State getAllStateById(Long id) {
        return em.find(State.class, id);
    }
    

    @Override
    public List<State> getAllState() {
        return em.createQuery("SELECT st FROM State st").getResultList();
    }

    @Override
    public void addCity(City ct) {
        em.persist(ct);
    }

    @Override
    public void removeCity(Long id) {
        City temp=em.find(City.class, id);
        em.remove(temp);
    }

    @Override
    public void updateCity(City ct) {
        em.merge(ct);
    }

    @Override
    public City getAllCityById(Long id) {
        return em.find(City.class, id);
    }

    @Override
    public List<City> getAllCity() {
        return em.createQuery("SELECT ct FROM City ct").getResultList();
    }

    @Override
    public void addCategory(Category c) {
        em.persist(c);
    }

    @Override
    public void removeCategory(Long id) {
        Category temp=em.find(Category.class, id);
        em.remove(temp);
    }

    @Override
    public void updateCategory(Category c) {
        em.merge(c);
    }

    @Override
    public Category getAllCategoryById(Long id) {
        return em.find(Category.class, id);
    }

    @Override
    public List<Category> getAllCategory() {
        return em.createQuery("SELECT c FROM Category c").getResultList();
    }

    @Override
    public void addSubcategory(Subcategory s) {
        em.persist(s);
    }

    @Override
    public void removeSubcategory(Long id) {
        Subcategory temp=em.find(Subcategory.class, id);
        em.remove(temp);
    }

    @Override
    public void updateSubcategory(Subcategory s) {
        em.merge(s);
    }

    @Override
    public Subcategory getAllSubcategoryById(Long id) {
        return em.find(Subcategory.class, id);
    }

    @Override
    public List<Subcategory> getAllSubcategory() {
        return em.createQuery("SELECT s FROM Subcategory s").getResultList();
    }

    @Override
    public void addBusiness(Business b) {
        em.persist(b);
    }
    

    @Override
    public void removeBusiness(Long id) {
        Business temp=em.find(Business.class, id);
        em.remove(temp);
    }

    @Override
    public void updateBusiness(Business b) {
        em.merge(b);
    }

    @Override
    public Business getAllBusinessById(Long id) {
        return em.find(Business.class, id);
    }

    @Override
    public List<Business> getAllBusiness() {
        return em.createQuery("SELECT b FROM Business b").getResultList();
    }

    @Override
    public void addBusinessImage(Businessimage bi) {
        em.persist(bi);
    }

    @Override
    public void removeBusinessImage(Long id) {
        Businessimage temp=em.find(Businessimage.class, id);
        em.remove(temp);
    }

    @Override
    public void updateBusinessImage(Businessimage bi) {
        em.merge(bi);
    }

    @Override
    public Businessimage getAllBusinessImageById(Long id) {
        return em.find(Businessimage.class, id);
    }

    @Override
    public List<Businessimage> getAllBusinessImage() {
        return em.createQuery("SELECT bi FROM Businessimage bi").getResultList();
    }

    @Override
    public void addReview(int rt,String rv,Long bid,Long uid) {
        Review r=new Review();
        r.setBusiness(em.find(Business.class, bid));
        r.setUser(em.find(User.class, uid));
        r.setRating(rt);
        r.setReview(rv);
        r.setDatetime(new Date().toString());        
        em.persist(r);
    }

    @Override
    public void removeReview(Long id) {
        Review temp=em.find(Review.class, id);
        em.remove(temp);
    }

    @Override
    public void updateReview(Review r) {
        em.merge(r);
    }

    @Override
    public Review getAllReviewById(Long id) {
        return em.find(Review.class, id);
    }

    @Override
    public List<Review> getAllReview() {
        return em.createQuery("SELECT r FROM Review r").getResultList();
    }

    @Override
    public void addService(Service sr) {
        em.persist(sr);
    }

    @Override
    public void removeService(Long id) {
        Service temp=em.find(Service.class, id);
        em.remove(temp);
    }

    @Override
    public void updateService(Service sr) {
        em.merge(sr);
    }

    @Override
    public Service getAllServiceById(Long id) {
        return em.find(Service.class, id);
    }

    @Override
    public List<Service> getAllService() {
        return em.createQuery("SELECT sr FROM Service sr").getResultList();
    }

    @Override
    public void addSave(Long bid,Long uid) {
        Save sv=new Save();
        sv.setBusiness(em.find(Business.class, bid));
        sv.setUser(em.find(User.class, uid));
        em.persist(sv);
    }

    @Override
    public void removeSave(Long bid,Long uid) {
        Business b=em.find(Business.class, bid);
        User u=em.find(User.class, uid);
        Save s=em.createQuery("SELECT s FROM Save s WHERE s.business=:b AND s.user=:u",Save.class).setParameter("b", b).setParameter("u", u).getResultList().get(0);
        em.remove(s);
    }

    @Override
    public void updateSave(Save sv) {
        em.merge(sv);
    }

    @Override
    public Save getAllSaveById(Long id) {
        return em.find(Save.class, id);
    }

    @Override
    public List<Save> getAllSave() {
        return em.createQuery("SELECT sv FROM Save sv").getResultList();
    }

    @Override
    public void addPost(Posts p) {
        em.persist(p);
    }

    @Override
   
    public void removePost(Long id) {

    // Step 1 — delete comments
    em.createQuery("DELETE FROM Comment c WHERE c.post.postid = :pid")
      .setParameter("pid", id)
      .executeUpdate();
    // Step 2 — delete likes
    em.createQuery("DELETE FROM Postlike l WHERE l.post.postid = :pid")
      .setParameter("pid", id)
      .executeUpdate();

    // Step 5 — finally delete the post
    em.createQuery("DELETE FROM Posts p WHERE p.postid = :pid")
      .setParameter("pid", id)
      .executeUpdate();
}


    @Override
    public void updatePost(Posts p) {
        em.merge(p);
    }

    @Override
    public Posts getAllPostById(Long id) {
        return em.find(Posts.class, id);
    }

    @Override
    public List<Posts> getAllPost() {
        return em.createQuery("SELECT p FROM Posts p").getResultList();
    }
    
    

    @Override
    public void addPostlike(Long pid,Long uid) {
        Postlike l=new Postlike();
        l.setPost(em.find(Posts.class, pid));
        l.setUser(em.find(User.class, uid));
        em.persist(l);
    }

    @Override
    public void removerPostlike(Long pid,Long uid) {
        Posts p=em.find(Posts.class, pid);
        User u=em.find(User.class, uid);
        Postlike l=em.createQuery("SELECT pl FROM Postlike pl WHERE pl.post=:p AND pl.user=:u",Postlike.class).setParameter("p", p).setParameter("u", u).getResultList().get(0);
        em.remove(l);
    }

    @Override
    public void upadtePostlike(Postlike pl) {
        em.merge(pl);
    }

    @Override
    public Postlike getAllPostlikeById(Long id) {
        return em.find(Postlike.class, id);
    }

    @Override
    public List<Postlike> getAllPostlike() {
        return em.createQuery("SELECT pl FROM Postlike pl").getResultList();
    }

    @Override
    public void addComment(String cmt,Long pid,Long uid) {
        Comment c=new Comment();
        c.setUser(em.find(User.class, uid));
        c.setPost(em.find(Posts.class, pid));
        c.setComments(cmt);
        c.setDatetime(new Date().toString());
        em.persist(c);
    }

    @Override
    public void removeComment(Long id) {
         Comment c = em.find(Comment.class, id);  // PK lookup
         em.remove(c);   
 }

    @Override
    public void updateComment(Comment cm) {
        em.merge(cm);
    }

    @Override
    public Comment getAllCommentById(Long id) {
        return em.find(Comment.class, id);
    }

    @Override
    public List<Comment> getAllComment() {
        return em.createQuery("SELECT cm FROM Comment cm").getResultList();
    }

    @Override
    public void addUser(User u) {
        em.persist(u);
    }

    @Override
    public void removeUser(Long id) {
        User temp=em.find(User.class, id);
        em.remove(temp);
    }

    @Override
    public void updateUser(User u) {
        em.merge(u);
    }

    @Override
    public User getUserById(Long id) {
        return em.find(User.class, id);
    }

    @Override
    public List<User> getAllUser() {
        return em.createQuery("SELECT u FROM User u").getResultList();
    }

    @Override
    public User getuserbyusername(String name) {
        return em.createQuery("SELECT u FROM User u WHERE u.username=:uname",User.class).setParameter("uname", name).getResultList().get(0);
    }

    @Override
    public List<Posts> getPostsByBusinessId(Long businessid) {
        return em.createQuery("SELECT p FROM Posts p WHERE p.business.businessid=:bid",Posts.class).setParameter("bid",businessid).getResultList();
    }

    @Override
    public boolean hasLiked(Long pid, Long uid) {
        Posts p=em.find(Posts.class, pid);
        User u=em.find(User.class, uid);
        List<Postlike> pl=em.createQuery("SELECT pl FROM Postlike pl WHERE pl.post=:p AND pl.user=:u",Postlike.class).setParameter("p", p).setParameter("u", u).getResultList();
        if(pl.isEmpty())
            return false;
        else
            return true;
        
    }

    @Override
    public boolean hasSaved(Long bid, Long uid) {
        Business b=em.find(Business.class, bid);
        User u=em.find(User.class, uid);
        List<Save> sv=em.createQuery("SELECT sv FROM Save sv WHERE sv.business=:b AND sv.user=:u",Save.class).setParameter("b", b).setParameter("u", u).getResultList();
        if(sv.isEmpty()){
            return false;
        }
        else{
            return true;
        }
    }

    @Override
    public List<Review> getReviewsByBusiness(Long bid) {
        return em.createQuery("SELECT r FROM Review r WHERE r.business.businessid = :bid ORDER BY r.datetime DESC", Review.class)
             .setParameter("bid", bid)
             .getResultList();
    }

    

    
    
    @Override
public boolean hasUserReviewed(Long businessId, Long userId) {
    
        List<Review> rlist =em.createQuery(
            "SELECT r FROM Review r WHERE r.user.id = :uid AND r.business.businessid = :bid"
        )
        .setParameter("bid", businessId)
        .setParameter("uid", userId)
        .getResultList();

        if(rlist.isEmpty())
            return false;
        else
            return true;
   
}

    @Override
    public void addReviewSir(Review r) {
        em.persist(r);
    }

    @Override
    public List<Business> getTop5Businesses() {
        return em.createQuery(
        "SELECT r.business " +
        "FROM Review r " +
        "GROUP BY r.business.businessid " +
        "ORDER BY AVG(r.rating) DESC",
        Business.class
    )
    .setMaxResults(5)     // LIMIT 5
    .getResultList();
    }

    @Override
    public List<Business> getbusibysubcat(Long id) {
       return em.createQuery("SELECT b FROM Business b WHERE b.subcat.subcatid=:sid",Business.class).setParameter("sid", id).getResultList();
    }

    @Override
    public List<Business> getbusibycity(Long id) {
        return em.createQuery("SELECT b FROM Business b WHERE b.city.cityid=:cid",Business.class).setParameter("cid", id).getResultList();
    }

    @Override
    public List<Comment> getCommentsByPost(Long postId) {
        return em.createQuery(
        "SELECT c FROM Comment c WHERE c.post.postid = :pid ORDER BY c.datetime DESC",
        Comment.class
    )
    .setParameter("pid", postId)
    .getResultList();
    }

}

    

