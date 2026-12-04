package schoolclinic;

// The word extends means a Student is a Person, so it already has an id, name and contact (inheritance).
public class Student extends Person {
    private String course;   // This is the student's course, such as BSIT.
    private int yearLevel;   // This is the year level, from 1 to 6.
    private String section;  // This is the student's section, such as 2A.

    public Student(String id, String name, String contactInfo,
            String course, int yearLevel, String section) {
        super(id, name, contactInfo); // The shared fields are handled by Person first.
        setCourse(course);            // Then we set the student-only fields, and each one is checked.
        setYearLevel(yearLevel);
        setSection(section);
    }

    public String getCourse() {
        return course; // This getter returns the course.
    }

    public void setCourse(String course) {
        this.course = requireText(course, "Course"); // We reuse Person's blank check here.
    }

    public int getYearLevel() {
        return yearLevel; // This getter returns the year level.
    }

    public void setYearLevel(int yearLevel) {
        // A number cannot be blank, so we check the range instead, and 1 to 6 covers normal programs.
        if (yearLevel < 1 || yearLevel > 6) {
            throw new IllegalArgumentException("Year level must be between 1 and 6."); // Numbers outside the range are rejected.
        }
        this.yearLevel = yearLevel; // The value is only saved if it passed the check.
    }

    public String getSection() {
        return section; // This getter returns the section.
    }

    public void setSection(String section) {
        this.section = requireText(section, "Section"); // The section cannot be blank.
    }

    @Override // Person requires every subclass to write this method.
    public String getRole() {
        return "Student"; // This tells the system what kind of person this is.
    }

    @Override // Person requires this one too.
    public String displayInfo() {
        // The \n starts a new line so each detail prints on its own line.
        return "Student ID: " + getId()       // We use getId() because id is private in Person.
                + "\nName: " + getName()
                + "\nContact: " + getContactInfo()
                + "\nCourse: " + course + " - Year " + yearLevel + ", Section " + section;
    }
}
