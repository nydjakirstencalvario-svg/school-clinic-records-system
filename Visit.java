package schoolclinic;

import java.time.LocalDateTime;

public class Visit {
    private String id;
    private String studentId;
    private String staffId;
    private String complaint;
    private String notes;
    private LocalDateTime occurredAt;

    public Visit(String id, String studentId, String staffId, String complaint, String notes,
            LocalDateTime occurredAt) {
        setId(id);
        setStudentId(studentId);
        setStaffId(staffId);
        setComplaint(complaint);
        setNotes(notes);
        setOccurredAt(occurredAt);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = Person.requireText(id, "Visit ID");
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = Person.requireText(studentId, "Student ID");
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = Person.requireText(staffId, "Staff ID");
    }

    public String getComplaint() {
        return complaint;
    }

    public void setComplaint(String complaint) {
        this.complaint = Person.requireText(complaint, "Complaint");
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes == null ? "" : notes.trim();
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(LocalDateTime occurredAt) {
        if (occurredAt == null) {
            throw new IllegalArgumentException("Visit date and time are required.");
        }
        this.occurredAt = occurredAt;
    }
}
