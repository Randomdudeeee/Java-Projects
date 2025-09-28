public class Person {
    private String name;

    public Person() {
        name = "No name";
    }
    public Person(String InitialName) {
        name = InitialName;
    }
    public void setName(String newName) {
        name = newName;
    }
    public String getname() {
        return name;
    }
    public void writeOutput() {
        System.out.println("Name: " + name);
    }
    public boolean sameName(Person Otherperson) {
        return(this.name.equalsIgnoreCase(Otherperson.name));
    }
}

class TitledPerson extends Person {
    private String title;

    public TitledPerson() {
        super();
        title = "No title";
    }
    public TitledPerson(String name, String title) {
        super(name);
        this.title = title;
    }
    @Override
    public void writeOutput() {
        System.out.println(title + " " + getname());
    }
    public void reset(String newName, String newTitle) {
        setName(newName);
        this.title = newTitle;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getTitle() {
        return title;
    }
}

class personn {
    public static void main(String[] args) {
        TitledPerson me = new TitledPerson();
        me.setName("Vincent Emmanuel O. Magaro");
        me.setTitle("Mr.");
        me.writeOutput();
    }
}