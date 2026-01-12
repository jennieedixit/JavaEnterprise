/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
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
import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author Jenika
 */
@Local
public interface operationLocal {
    void addState(State st);
    void removeState(Long id);
    void updateState(State st);
    State getAllStateById(Long id);
    List<State> getAllState();
    
    public User getuserbyusername(String name);
    
    void addCity(City ct);
    void removeCity(Long id);
    void updateCity(City ct);
    City getAllCityById(Long id);
    List<City> getAllCity();
    
    void addCategory(Category c);
    void removeCategory(Long id);
    void updateCategory(Category c);
    Category getAllCategoryById(Long id);
    List<Category> getAllCategory();
    
    void addSubcategory(Subcategory s);
    void removeSubcategory(Long id);
    void updateSubcategory(Subcategory s);
    Subcategory getAllSubcategoryById(Long id);
    List<Subcategory> getAllSubcategory();
    
    void addBusiness(Business b);
    void removeBusiness(Long id);
    void updateBusiness(Business b);
    Business getAllBusinessById(Long id);
    List<Business> getAllBusiness();
    
    void addBusinessImage(Businessimage bi);
    void removeBusinessImage(Long id);
    void updateBusinessImage(Businessimage bi);
    Businessimage getAllBusinessImageById(Long id);
    List<Businessimage> getAllBusinessImage();
    
    void addReview(int rt,String rv,Long bid,Long uid);
    void removeReview(Long id);
    void updateReview(Review r);
    Review getAllReviewById(Long id);
    List<Review> getAllReview();
    
    void addService(Service sr);
    void removeService(Long id);
    void updateService(Service sr);
    Service getAllServiceById(Long id);
    List<Service> getAllService();
    
    void addSave(Long bid,Long uid);
    void removeSave(Long bid,Long uid);
    void updateSave(Save sv);
    Save getAllSaveById(Long id);
    List<Save> getAllSave();
    
    void addPost(Posts p);
    void removePost(Long id);
    void updatePost(Posts p);
    Posts getAllPostById(Long id);
    List<Posts> getAllPost();
    List<Posts> getPostsByBusinessId(Long businessid);
    
    void addPostlike(Long pid,Long uid);
    void removerPostlike(Long pid,Long uid);
    void upadtePostlike(Postlike pl);
    Postlike getAllPostlikeById(Long id);
    List<Postlike> getAllPostlike();
    
    
    void addComment(String c,Long pid,Long uid);
    void removeComment(Long id);
    void updateComment(Comment cm);
    Comment getAllCommentById(Long id);
    List<Comment> getAllComment();
    
    void addUser(User u);
    void removeUser(Long id);
    void updateUser(User u);
    User getUserById(Long id);
    List<User> getAllUser();
    
    public boolean hasLiked(Long pid,Long uid);
    public boolean hasSaved(Long bid,Long uid);
 
    List<Review> getReviewsByBusiness(Long bid);
    List<Comment> getCommentsByPost(Long postId) ;
    public List<Business> getTop5Businesses();

    
    
    public boolean hasUserReviewed(Long businessId, Long userId);
    public void addReviewSir(Review r);
    public List<Business> getbusibysubcat(Long id);
    public List<Business> getbusibycity(Long id);
}
