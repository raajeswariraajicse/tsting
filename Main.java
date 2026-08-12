import java.util.ArrayList;

class SportsPerson {
    String name;
    String sport;
    String college;
    String scholarship;
    String opportunity;

    SportsPerson(String name, String sport, String college,
                 String scholarship, String opportunity) {
        this.name = name;
        this.sport = sport;
        this.college = college;
        this.scholarship = scholarship;
        this.opportunity = opportunity;
    }
}

public class Main {
    public static void main(String[] args) {

        ArrayList<SportsPerson> list = new ArrayList<>();

        list.add(new SportsPerson(
                "Rahul",
                "Cricket",
                "Anna University",
                "Sports Quota Scholarship",
                "State Level Tournament"));

        list.add(new SportsPerson(
                "Priya",
                "Athletics",
                "Bharathiar University",
                "Merit Scholarship",
                "National Camp"));

        for (SportsPerson s : list) {
            System.out.println("Name : " + s.name);
            System.out.println("Sport : " + s.sport);
            System.out.println("College : " + s.college);
            System.out.println("Scholarship : " + s.scholarship);
            System.out.println("Opportunity : " + s.opportunity);
            System.out.println();
        }
    }
}

