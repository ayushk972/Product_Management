package com.kodnest.Product_Management;

import java.util.Objects;

import jakarta.persistence.*;

@Entity
@Table(name = "role")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column
    private String username;
    @Column
    private String password;
    @Column
    private int age;

    public Role(String username, String password, int age, role1 role) {
		super();
		this.username = username;
		this.password = password;
		this.age = age;
		this.role = role;
	}
    
    

	public Role(String username) {
		super();
		this.username = username;
	}



	public Role(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}



	public Role(String password, int age, role1 role) {
		super();
		this.password = password;
		this.age = age;
		this.role = role;
	}



	public Role(role1 role) {
		super();
		this.role = role;
	}



	public Role(int age) {
		super();
		this.age = age;
	}



	public Role(int age, role1 role) {
		super();
		this.age = age;
		this.role = role;
	}



	public Role(String username, String password, int age) {
		super();
		this.username = username;
		this.password = password;
		this.age = age;
	}



	@Override
	public int hashCode() {
		return Objects.hash(age, id, password, role, username);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Role other = (Role) obj;
		return age == other.age && id == other.id && Objects.equals(password, other.password) && role == other.role
				&& Objects.equals(username, other.username);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setRole(role1 role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "id = " + id + "\n username = " + username + "\n password = " + password + "\n age = " + age + "\n role = "
				+ role;
	}

	@Enumerated(EnumType.STRING)
    @Column(name = "role")
    private role1 role;

    public Role() {}

    public role1 getRole() {
        return role;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
