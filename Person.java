
// Exercise 8.a

public class Person {
    private String firstName;
    private String lastName;
    private String gender;

    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public String getFirstname() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(String Gender) {
        this.gender = gender;
    }

    public String toString() {
        return "First Name: " + firstName + ", Last Name: " + lastName + ", Gender: " + gender;
    }

    public boolean equals (Person p) {
        if (this.firstName.equals(p.firstName) && this.lastName.equals(p.lastname) && this.gender.equals(p.gender)) {
            return true;
        } else {
            return false;
        }
    }
}

//Exercise 8.b

public class Teacher extends Person {
    private String department;
    private String courses;

     public Teacher(String firstName, String lastName, String gender, String department, String courses) {
        super(firstName, lastName, gender);  
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() {
        return department;
    }

    public String getCourses() {
        return courses;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCourses(String courses) {
        this.courses = courses;
    }

    public String toString() {
        return super.toString() + ", Department: " + department + ", Courses: " + courses;
    }

    public boolean equals(Teacher t) {
        if (super.equals(t) && this.department.equals(t.department) && this.courses.equals(t.courses)) {
            return true;
        } else {
            return false;
        }
    }

}
