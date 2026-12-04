package schoolclinic;

// A Staff member is also a Person, so we only add what is different, which is the position.
public class Staff extends Person {
    private String position; // This is the staff member's job, such as School Nurse or Doctor.

    public Staff(String id, String name, String contactInfo, String position) {
        super(id, name, contactInfo); // The shared fields are passed up to Person.
        setPosition(position);        // Then we set our own field, and it is checked too.
    }

    public String getPosition() {
        return position; // This getter returns the position.
    }

    public void setPosition(String position) {
        this.position = requireText(position, "Position"); // The position cannot be blank.
    }

    @Override // Person requires every subclass to write this method.
    public String getRole() {
        return "Staff"; // This has the same method name as Student's but gives a different answer (polymorphism).
    }

    @Override // Person requires this one too.
    public String displayInfo() {
        // Staff has a position instead of a course, year and section, so the output is different.
        return "Staff ID: " + getId()
                + "\nName: " + getName()
                + "\nContact: " + getContactInfo()
                + "\nPosition: " + position;
    }
}
