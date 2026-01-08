class Employee {

    private String name;
    private String email;
    private int experience;


    protected Employee(String name, String email, int experience) {
        this.name = name;
        this.email = email;
        this.experience = experience;
    }

    protected String getName(){
        return name;
    }
    protected String getEmail(){
        return email;
    }
    protected int getExperience(){
        return experience;
    }
}

class Developer extends Employee {

    private String mainLanguage;
    private String[] skills;

    protected Developer(String name, String email, int experience, String mainLanguage, String[] skills) {
        super(name, email, experience);
        this.mainLanguage = mainLanguage;
        this.skills = skills;
    }

    protected String getMainLanguage() {
        return mainLanguage;
    }

    protected String[] getSkills() {
        return skills;
    }
}

class DataAnalyst extends Employee {

    private boolean phd;
    private String[] methods;

    protected DataAnalyst(String name, String email, int experience, boolean phd, String[] methods) {
       super(name, email, experience);
        this.phd = phd;
        this.methods = methods;
    }

    protected boolean isPhd() {
        return phd;
    }

    protected String[] getMethods() {
        return methods;
    }
}