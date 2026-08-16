package com.jadi.learntrack.entity;

public class Student extends Person {

    private String batch;
    private boolean active;

    public Student(
            int id,
            String firstName,
            String lastName,
            String email,
            String batch,
            boolean active
    ) {
        super(id, firstName, lastName, email);

        this.batch = batch;
        this.active = active;
    }
    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }
    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Student)";
    }
}