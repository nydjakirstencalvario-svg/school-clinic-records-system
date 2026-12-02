package schoolclinic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HealthRecord {
    private String studentId;
    private final ArrayList<String> allergies = new ArrayList<String>();
    private final ArrayList<String> conditions = new ArrayList<String>();
    private final ArrayList<Visit> visits = new ArrayList<Visit>();

    public HealthRecord(String studentId) {
        setStudentId(studentId);
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = Person.requireText(studentId, "Student ID");
    }

    public List<String> getAllergies() {
        return Collections.unmodifiableList(new ArrayList<String>(allergies));
    }

    public List<String> getConditions() {
        return Collections.unmodifiableList(new ArrayList<String>(conditions));
    }

    public List<Visit> getVisits() {
        return Collections.unmodifiableList(new ArrayList<Visit>(visits));
    }

    public void addAllergy(String allergy) {
        addUnique(allergies, allergy, "Allergy");
    }

    public void addCondition(String condition) {
        addUnique(conditions, condition, "Condition");
    }

    public void addVisit(Visit visit) {
        if (visit == null) {
            throw new IllegalArgumentException("Visit is required.");
        }
        if (!studentId.equals(visit.getStudentId())) {
            throw new IllegalArgumentException("Visit belongs to a different student.");
        }
        visits.add(visit);
    }

    private void addUnique(ArrayList<String> values, String value, String fieldName) {
        String cleaned = Person.requireText(value, fieldName);
        if (!values.contains(cleaned)) {
            values.add(cleaned);
        }
    }
}
