public class SuperStudent implements Student {

    private String name;
    private boolean isClone;

    public SuperStudent(String name) {
        this.name = name;
        this.isClone = false;
    }

    public SuperStudent(SuperStudent studentToClone) {
        this.name = studentToClone.getName();
        this.isClone = true;
    }

    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean isClone() {
        return this.isClone;
    }

    @Override
    public void setIsClone(boolean value) {
        this.isClone = value;
    }
}