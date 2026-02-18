public abstract class Player {
    private double salary;
    private String sportsClup;
    private String achievement;

    public void getInformation(double salary, String sportsClup, String achievement) {
        this.salary = salary;
        this.sportsClup = sportsClup;
        this.achievement = achievement;
    }


    public String printIt() {
        return " Sport salary: " + this.salary +
                ", Sport Club:  " + this.sportsClup +
                ", Achievement: " + this.achievement;
    }

    abstract public String major();

}
