package com.atik_sir.tutorial.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.*;
@Data
@Entity
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // ----- List: Multiple department (ordered, duplicate allowed) -----
    @ElementCollection
    private List<String> dept = new ArrayList<>();

    // ----- Set: Unique phone numbers -----
    @ElementCollection
    private Set<String> phoneNumbers = new HashSet<>();

    // ----- Map: Key = addressCode, Value = address -----
    @ElementCollection
    @MapKeyColumn(name = "address_code")
    @Column(name = "address")
    private Map<String, String> address = new HashMap<>();

}