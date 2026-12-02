package in.LearniflyEducation.main.entity;

//import jakarta.persistence.Entity;
//import jakarta.persistence.Table;
//import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.*;


@Entity
@Table(
        name = "user_accounts",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_user_accounts_email", columnNames = "email")
        }
)

public class UserAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 254)
    private String email;


     // Stores the BCrypt hash, never the raw password.

    @Column(name = "password_hash", nullable = false, length = 100)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @Column(nullable = false)
    private boolean enabled = true;

    /**
     * A student account can be linked to the existing User profile.
     * No cascade is configured: deleting an account must not silently
     * delete the existing student profile.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "student_profile_id",
            unique = true,
            foreignKey = @ForeignKey(name = "fk_account_student_profile")
    )
    private User studentProfile;

    /**
     * A TRAINER account can be linked to the existing Employee profile.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "trainer_profile_id",
            unique = true,
            foreignKey = @ForeignKey(name = "fk_account_trainer_profile")
    )
    private Employee trainerProfile;

    public UserAccount() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public User getStudentProfile() {
        return studentProfile;
    }

    public void setStudentProfile(User studentProfile) {
        this.studentProfile = studentProfile;
        if (studentProfile != null) {
            this.trainerProfile = null;
        }
    }

    public Employee getTrainerProfile() {
        return trainerProfile;
    }

    public void setTrainerProfile(Employee trainerProfile) {
        this.trainerProfile = trainerProfile;
        if (trainerProfile != null) {
            this.studentProfile = null;
        }
    }
}
