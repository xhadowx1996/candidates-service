package com.example.candidates.dto;

import java.time.LocalDate;

public class ClientResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private Integer age;
    private LocalDate birthDate;
    private LocalDate estimatedEventDate;

    public ClientResponse() {}
    public ClientResponse(Long id, String firstName, String lastName, Integer age, LocalDate birthDate, LocalDate estimatedEventDate) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.birthDate = birthDate;
        this.estimatedEventDate = estimatedEventDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public LocalDate getEstimatedEventDate() { return estimatedEventDate; }
    public void setEstimatedEventDate(LocalDate estimatedEventDate) { this.estimatedEventDate = estimatedEventDate; }
}
