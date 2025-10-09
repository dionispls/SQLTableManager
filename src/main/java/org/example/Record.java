package org.example;

public class Record {
    private final int id;
    private final String name;
    private final int age;
    private final String email;
    private final String city;
    private final String createdAt;

    public Record(int id, String name, int age, String email, String city, String createdAt) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.city = city;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getCity() {
        return city;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return String.format(
                "User {id=%d, name='%s', age=%d, email='%s', city='%s', createdAt='%s'}",
                id, name, age, email, city, createdAt
        );
    }
}
