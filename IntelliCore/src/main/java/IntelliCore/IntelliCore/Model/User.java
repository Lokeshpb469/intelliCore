package IntelliCore.IntelliCore.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    private int id;
    private String name;
    private String password;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String role;

    public User(){
    }

    public User(int id, String name,String password,String role) {
        this.id = id;
        this.name= name;
        this.password=password;
        this.role=role;
    }
    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }


    @Override
    public String toString(){
        return "User{ id = "+id+", name = "+name +" }";
    }
}
