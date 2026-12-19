public class FactoryTwin {
    public Student createStudent(String studentType) {
        if (studentType == null || studentType.isEmpty()) {
            throw new IllegalArgumentException("Student type cannot be null or blank.");
        }

        switch (studentType.toLowerCase()) {
            case "superstudent":
                return new SuperStudent("New Super Student");
            case "teachingassistant":
                return new TeachingAssistant("New Teaching Assistant");
            default:
                throw new IllegalArgumentException("Invalid student type: " + studentType);
        }
    }

    public Student createStudentClone(Student studentToClone) {
        if (studentToClone == null) {
            throw new IllegalArgumentException("Student to clone cannot be null.");
        }
        if (studentToClone instanceof SuperStudent) {
            return new SuperStudent((SuperStudent) studentToClone);
        } else if (studentToClone instanceof TeachingAssistant) {
            return new TeachingAssistant((TeachingAssistant) studentToClone);
        } else {
            throw new IllegalArgumentException("Unsupported Student type: " + studentToClone.getClass().getSimpleName());
        }
    }
}