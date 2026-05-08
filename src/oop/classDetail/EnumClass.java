package oop.classDetail;

// ENUM CLASS NYA
enum UserRole {
    ADMIN("User Admin"),
    CUSTOMER("Costumer or Client"),
    OPERATION("User Operational"),
    HR("Human Resources");

    // ===== members di enum
    private String description;

    private UserRole(String description) {
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }
;

}


// ---- implementasi enum class

class UserApp {

    private String name;
    private UserRole role;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
