package managedBeans;

import ejbs.AuthService;
import ejbs.AuthServiceLocal;
import ejbs.operationLocal;
import entities.City;
import entities.User;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.ValidatorException;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Named("registerBean")
@RequestScoped
public class RegisterBean {

    @EJB
    private AuthServiceLocal authService;

    @EJB operationLocal ol;
    
    private String username;
    private String password;
    private String contact;
    private String gender;
    private String bio;
    private String email;
    private String message;
    private String selectedCountry;
    
    @PersistenceContext
    private EntityManager em;
    
    private Long ctid;
    private List<City> ctlist=new ArrayList<>();
    
    public List<City> getcityList(){
        return ol.getAllCity();
    }

    public String getSelectedCountry() {
        return selectedCountry;
    }

    public void setSelectedCountry(String selectedCountry) {
        this.selectedCountry = selectedCountry;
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

    public void setCtlist(List<City> ctlist) {
        this.ctlist = ctlist;
    }
    
    
    public AuthServiceLocal getAuthService() {
        return authService;
    }

    public void setAuthService(AuthServiceLocal authService) {
        this.authService = authService;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public operationLocal getOl() {
        return ol;
    }

    public void setOl(operationLocal ol) {
        this.ol = ol;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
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

    
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    

    public String register() {
        User existing = authService.validate(username, password); // naive check - you may check only username
        // better: check by username existence
        if (authService.findRolesByUsername(username) != null && !authService.findRolesByUsername(username).isEmpty()) {
            message = "User exists";
            return null;
        }
        authService.register(username, password, email,contact,"profile.jpg",gender,bio,ctid);
        message = "Registered. You may login.";
        return "/login?faces-redirect=true";
    }
    // getters/setters
    private boolean usernameExists(String username) {
        String jpql = "SELECT COUNT(u) FROM User u WHERE u.username = :uname";
        Long count = em.createQuery(jpql, Long.class)
                       .setParameter("uname", username)
                       .getSingleResult();
        return count > 0;
    }
    public void validateUsername(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        String uname = value.toString();
        if (!uname.matches("^[A-Za-z][A-Za-z0-9_]{2,29}$")) { // starts with letter, 3-30 chars
            throw new ValidatorException(new FacesMessage("Username must start with a letter and contain only letters, numbers, or underscore"));
        }
        if (usernameExists(uname)) {
            throw new ValidatorException(new FacesMessage("Username already exists"));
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
        String mail = value.toString();
        if (!mail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new ValidatorException(new FacesMessage("Invalid email format"));
        }
        if (emailExists(mail)) {
            throw new ValidatorException(new FacesMessage("Email already exists"));
        }
    }
    
    public void validateGender(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        if (value == null || value.toString().isEmpty()) {
            throw new ValidatorException(new FacesMessage("Please select gender"));
        }
    }
    public void validateBio(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        if (value == null || value.toString().trim().isEmpty()) {
            throw new ValidatorException(new FacesMessage("Bio is required"));
        }
    }

    /** City validator
     * @param context
     * @param component
     * @param value */
    public void validateCity(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        if (value == null) {
            throw new ValidatorException(new FacesMessage("Please select a city"));
        }
    }
    
    public void validatePassword(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        String pwd = value.toString();
        if (!pwd.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$")) {
            throw new ValidatorException(new FacesMessage(
                "Password must be at least 8 characters long and include upper, lower, number, and special character"
            ));
        }
    }
    
  public void validateContact(FacesContext context, UIComponent component, Object value)
        throws ValidatorException {

    if (value == null) {
        throw new ValidatorException(new FacesMessage("Contact number is required"));
    }

    String contactVal = value.toString().trim();

    // 🔥 Read submitted country from request parameter map
    Map<String, String> params = context.getExternalContext().getRequestParameterMap();
    String country = params.get("registerForm:country"); // <-- update ID!

    // Fallback to bean value if still null
    if (country == null || country.isEmpty()) {
        country = selectedCountry;
    }

    if (country == null || country.isEmpty()) {
        throw new ValidatorException(new FacesMessage("Please select a country first"));
    }

    switch (country) {
        case "IN":
            if (!contactVal.matches("^[6-9][0-9]{9}$")) {
                throw new ValidatorException(
                        new FacesMessage("Indian number must be 10 digits starting with 6–9"));
            }
            break;

        case "US":
            if (!contactVal.matches("^[2-9][0-9]{9}$")) {
                throw new ValidatorException(
                        new FacesMessage("US number must be 10 digits"));
            }
            break;

        case "UK":
            if (!contactVal.matches("^[0-9]{10}$")) {
                throw new ValidatorException(
                        new FacesMessage("UK number must be 10 digits"));
            }
            break;
    }
}

}