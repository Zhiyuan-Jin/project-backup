package de.tum.in.ase.eist.Model;

public class Employee extends Observable {
    private String name;
    private int id;
    private String token;
    private Role role;
    private Event eventPreference;
    private boolean isRegistered = false;

    public Employee() {
        name = "";
    }

    public Employee(String name, int id, String token, Role role, Event eventPreference, boolean isRegistered) {
        this.name = name;
        this.id = id;
        this.token = token;
        this.role = role;
        this.eventPreference = eventPreference;
        this.isRegistered = isRegistered;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Event getEventPreference() {
        return eventPreference;
    }

    public void setEventPreference(Event eventPreference) {
        this.eventPreference = eventPreference;
    }

    public boolean isRegistered() {
        return isRegistered;
    }

    public void setRegistered(boolean registered) {
        isRegistered = registered;
    }
//TODO L03P01 MVC 1.1: Implement the Constructor and add getter and setter for all attributes.
public Employee(String name, int id, String token, Role role, Event eventPreference) {
    this.name = name;
    this.id = id;
    this.token = token;
    this.role = role;
    this.eventPreference = eventPreference;
}
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    
    @Override
    public String toString() {
        return name;
    }
}