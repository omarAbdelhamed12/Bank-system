package com.spring.boot.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class BankAccount extends BaseEntity{

    @Column(unique = true , nullable = false)
    private int accountNumber ;
    @Column(nullable = false)
    private Float balance ;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user ;

}
