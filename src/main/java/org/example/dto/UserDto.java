package org.example.dto;

public class UserDto {
    private Integer id;
    private String name;
    private Integer age;
    private String email;
    private String city;

    public UserDto() {}

    public UserDto(Integer id, String name, Integer age, String email, String city) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.city = city;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    @Override
    public String toString() {
        return String.format("UserDto{id=%d, name='%s', age=%d, email='%s', city='%s'}",
                id, name, age, email, city);
    }
}
