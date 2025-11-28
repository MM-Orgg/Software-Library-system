package edu.univ.lms.domain;

/** بسيط لتمثيل المستخدم */
public class User {
    private final String username;
    private final String password;
    private final String role; // "ADMIN" or "USER"
    private final Fine fine = new Fine();

    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
    public String getUsername() {
        return username;
    }
    public String getRole() {
        return role;
    }
    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }
    public boolean authenticate(String password) {
        return this.password.equals(password);
    }
    
	public Fine getFine() {
		return fine;
	}
}
