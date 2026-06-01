package s15.lt2;

public class Subject {
    private String code;
    private String name;
    private int credits;
    private String startDate;

    public Subject() {
    }

    public Subject(String code, String name, int credits, String startDate) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.startDate = startDate;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCredits() {
        return credits;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return "Code: " + code
                + ", Name: " + name
                + ", Credits: " + credits
                + ", Start Date: " + startDate;
    }
}