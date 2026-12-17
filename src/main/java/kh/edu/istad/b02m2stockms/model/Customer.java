package kh.edu.istad.b02m2stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "bd_customers")
public class Customer {
    @Id
    @Column(unique = true,length = 12)
    private String phoneNumber;

    private String email;
    @Column(nullable = false,unique = true, length = 60)

    private String address;
    @Column(nullable = false)
    private Boolean isDeleted;

//    @OneToOne(mappedBy = "user")
//    private User user;

}
