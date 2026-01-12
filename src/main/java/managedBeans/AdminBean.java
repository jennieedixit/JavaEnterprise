package managedBeans;


import ejbs.AuthServiceLocal;
import ejbs.operationLocal;
import entities.Business;
import entities.Category;
import entities.City;
import entities.State;
import entities.Subcategory;
import entities.User;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.util.ArrayList;
import java.util.List;

@Named("adminBean")
@RequestScoped
public class AdminBean {
    @EJB AuthServiceLocal authService;
    @EJB operationLocal ol;
    private List<User> users;

    @PostConstruct
    public void init() {
        users = authService.allUsers();
    }

    public void addAdmin(Long userId) {
        authService.addRoleToUser(userId, "admin");
        users = authService.allUsers();
    }

    public List<User> getUsers() { return users; }
    
    
    private State state= new State();
    private Long stid;
    private List<State> slist= new ArrayList<>();
    
    public List<State> getStateList(){
        return ol.getAllState();
    }

    public AuthServiceLocal getAuthService() {
        return authService;
    }

    public void setAuthService(AuthServiceLocal authService) {
        this.authService = authService;
    }

    public operationLocal getOl() {
        return ol;
    }

    public void setOl(operationLocal ol) {
        this.ol = ol;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public Long getStid() {
        return stid;
    }

    public void setStid(Long stid) {
        this.stid = stid;
    }

    public List<State> getSlist() {
        return slist;
    }

    public void setSlist(List<State> slist) {
        this.slist = slist;
    }
    
    public String addstate(){
        ol.addState(state);
        state=null;
        return "allstate?faces-redirect=true";
    }
    
    public String deletestate(Long did){
        ol.removeState(did);
        return "allstate?faces-redirect=true";
    }
    
    public String loadUpd(Long uid){
        state=ol.getAllStateById(uid);
        return "updstate";
    }
    
    public String updstate(){
        ol.updateState(state);
        return "allstate?faces-redirect=true";
    }
    public String loadaddstate()
    {
        return "addstate?faces-redirect=true";
    }
    
    private City city= new City();
    private Long ctid;
    private List<City> ctlist= new ArrayList<>();
    private List<State> stlist= new ArrayList<>();
    public List<City> getCityList(){
        return ol.getAllCity();
    }
    public List<State> getStatesList(){
        return ol.getAllState();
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

    public List<City> getCtlist() {
        return ctlist;
    }

    public void setCltist(List<City> clist) {
        this.ctlist = clist;
    }

    public List<State> getStlist() {
        return stlist;
    }

    public void setStlist(List<State> stlist) {
        this.stlist = stlist;
    }
    
    public String loadState(){
        stlist=ol.getAllState();
        return "addcity";
    }
    
    public String addcity(){
        State s=ol.getAllStateById(ctid);
        city.setStates(s);
        ol.addCity(city);
        city=null;
        return "allcity";
    }
    
    public String deleteCity(Long did){
        ol.removeCity(did);
        return "allcity";
    }
    
    public String loadUpdSt(Long uid){
        city=ol.getAllCityById(uid);
        if(city!=null && city.getStates()!=null)
        {
           ctid=city.getStates().getStateid();
        }
        stlist=ol.getAllState();
        return "updcity";
    }
    public String updcity()
    {
        State s=ol.getAllStateById(ctid);
        city.setStates(s);
        ol.updateCity(city);
        city=null;
        return "allcity";
    }
    
    public String loadcity(){
        return "addcity";
    }
    
    private Category cat= new Category();
    private Long cid;
    private List<Category> catlist= new ArrayList<>();
    
    public List<Category> getCategoryList(){
        return ol.getAllCategory();
    }

    public Category getCat() {
        return cat;
    }

    public void setCat(Category cat) {
        this.cat = cat;
    }

    public Long getCid() {
        return cid;
    }

    public void setCid(Long cid) {
        this.cid = cid;
    }

    public List<Category> getCatlist() {
        return catlist;
    }

    public void setCatlist(List<Category> catlist) {
        this.catlist = catlist;
    }
    
    public String addcat(){
        ol.addCategory(cat);
        return "allcat";
    }
    
    public String deletecat(Long did){
        ol.removeCategory(did);
        return "allcat";
    }
    
    public String loadUpdCat(Long uid){
        cat=ol.getAllCategoryById(uid);
        return "updcat";
    }
    
    public String updcat(){
        ol.updateCategory(cat);
        return "allcat";
    }
    
    public String loadcat(){
        return "addcat";
    }
    
    
    private Subcategory sub= new Subcategory();
    private Long subid;
    private List<Subcategory> sublist= new ArrayList<>();
    private List<Category> catelist= new ArrayList<>();
    
    public List<Subcategory> getSubcategoryList(){
        return ol.getAllSubcategory();
    }
    
    public List<Category> getCategoriesList(){
        return ol.getAllCategory();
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

    public List<Category> getCatelist() {
        return catelist;
    }

    public void setCatelist(List<Category> catelist) {
        this.catelist = catelist;
    }

    public String loadCat(){
        catelist=ol.getAllCategory();
        return "addsubcat";
    }
    
    public String addsubcat(){
        Category c=ol.getAllCategoryById(subid);
        sub.setCat(c);
        ol.addSubcategory(sub);
        
        return "allsubcat";
        
    }
    
    public String deletesub(Long did){
        ol.removeSubcategory(did);
        return "allsubcat";
    }
    
    public String loadUpdSub(Long uid){
        sub=ol.getAllSubcategoryById(uid);
        if(sub!=null && sub.getCat()!=null){
            subid=sub.getCat().getCatid();
        }
        catelist=ol.getAllCategory();
        return "updsubcat";
    }
    
    public String updsubcat(){
        Category c=ol.getAllCategoryById(subid);
        sub.setCat(c);
        ol.updateSubcategory(sub);
        sub=null;
        return "allsubcat";
    }
    
    
    private Business busi= new Business();
    private Long bsid;
    private List<Business> bslist= new ArrayList<>();
    private List<User> usrlist= new ArrayList<>();
    
    public List<Business> getBusinessList(){
        return ol.getAllBusiness();
    }
    
   public List<User> getUserList(){
       return ol.getAllUser();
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
   
   
    
}
