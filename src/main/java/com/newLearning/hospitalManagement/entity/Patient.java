package com.newLearning.hospitalManagement.entity;

import com.newLearning.hospitalManagement.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.boot.context.properties.bind.Name;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@ToString
@Getter
@Setter
//@Table(name="patient_tbl",
@Table(name="patient",
uniqueConstraints = {
        //@UniqueConstraint(name = "unique_patient_email", columnNames = {"email"}),
@UniqueConstraint(name="unique_patient_name_birthdate", columnNames = {"name","birthDate"})},
        indexes = {
        @Index(name="idx_patient_birth_date", columnList = "birthDate")
        }

)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    //@Column(name="patient_name", nullable = false, length = 50)
    @Column(nullable = false, length = 50)
    private String name;

    @ToString.Exclude
    private LocalDate birthDate;

    private String gender;

    @Column(unique = true, nullable = false)
    private String email;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;

//    @Override
//
//    public String toString() {
//        return "Patient{" +
//                "id=" + id +
//                ", name='" + name + '\'' +
//                ", birthDate=" + birthDate +
//                ", gender='" + gender + '\'' +
//                ", email='" + email + '\'' +
//                '}';
//    }


}
