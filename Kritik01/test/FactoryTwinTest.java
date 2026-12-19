import static org.junit.Assert.*;

import org.junit.Test;

public class FactoryTwinTest {

    @Test
    public void testCreateSuperStudent() {
        FactoryTwin factory = new FactoryTwin();

        Student student = factory.createStudent("SuperStudent");

        assertNotNull(student);
        assertTrue(student instanceof SuperStudent);
        assertEquals("New Super Student", student.getName());
        assertFalse(student.isClone());
    }

    @Test
    public void testCreateTeachingAssistant() {
        FactoryTwin factory = new FactoryTwin();

        Student student = factory.createStudent("TeachingAssistant");

        assertNotNull(student);
        assertTrue(student instanceof TeachingAssistant);
        assertEquals("New Teaching Assistant", student.getName());
        assertFalse(student.isClone());
    }

    @Test
    public void testCloneSuperStudent() {
        FactoryTwin factory = new FactoryTwin();

        Student original = factory.createStudent("SuperStudent");
        original.setName("Alice");

        Student clone = factory.createStudentClone(original);

        assertNotNull(clone);
        assertTrue(clone instanceof SuperStudent);
        assertEquals("Alice", clone.getName());
        assertTrue(clone.isClone());

        // Make sure they are separate objects
        assertNotSame(original, clone);
    }

    @Test
    public void testCloneTeachingAssistant() {
        FactoryTwin factory = new FactoryTwin();

        Student original = factory.createStudent("TeachingAssistant");
        original.setName("Bob");

        Student clone = factory.createStudentClone(original);

        assertNotNull(clone);
        assertTrue(clone instanceof TeachingAssistant);
        assertEquals("Bob", clone.getName());
        assertTrue(clone.isClone());

        // Make sure they are separate objects
        assertNotSame(original, clone);
    }

    @Test
    public void testCloneIsIndependent() {
        FactoryTwin factory = new FactoryTwin();

        Student original = factory.createStudent("SuperStudent");
        original.setName("Alice");

        Student clone = factory.createStudentClone(original);
        clone.setName("Charlie");

        // Changing clone should not change original
        assertEquals("Alice", original.getName());
        assertEquals("Charlie", clone.getName());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidStudentType() {
        FactoryTwin factory = new FactoryTwin();

        factory.createStudent("InvalidType");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullStudentType() {
        FactoryTwin factory = new FactoryTwin();

        factory.createStudent(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullStudentClone() {
        FactoryTwin factory = new FactoryTwin();

        factory.createStudentClone(null);
    }
}