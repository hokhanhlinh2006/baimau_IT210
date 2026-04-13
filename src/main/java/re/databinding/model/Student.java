package re.databinding.model;

import java.time.LocalDate;

public class Student {
    private String id;
    private String name;
    private String className;
    private LocalDate dateOfBirth;

    public Student() {
    }

    public Student(String id, String name, String className, LocalDate dateOfBirth) {
        this.id = id;
        this.name = name;
        this.className = className;
        this.dateOfBirth = dateOfBirth;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
}
