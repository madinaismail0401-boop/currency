import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary key, generated automatically by the database

    @NotNull
    @Column(nullable = false)
    private String name;

    @NotNull
    @Email // Ensures email is in valid email format
    @Column(nullable = false, unique = true)
    private String email; // Unique email constraint
    
    @NotNull
    @Size(min = 6) // Password should have at least 6 characters
    @Column(nullable = false)
    private String password; // Password should not be null

    private String bloodType;
    private String location;

    @NotNull
    @Enumerated(EnumType.STRING) // Using Enum for role
    @Column(nullable = false)
    private Role role; // "donor" or "receiver"

    // Default constructor
    public User() {}

    // Parametrized constructor
    public User(String name, String email, String password, String bloodType, String location, Role role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.bloodType = bloodType;
        this.location = location;
        this.role = role;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}

// Enum for role (moved outside of the User class)
public enum Role {
    DONOR, RECEIVER
}
