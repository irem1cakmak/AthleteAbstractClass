//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Volleyball volleyball = new Volleyball();
        volleyball.getInformation(10000, " Fenerbahçe ", " 10.");
        System.out.println("Sport's major: " + volleyball.major()
                + "," + volleyball.printIt());
        Football football = new Football();
        football.getInformation(600000, "Beşiktaş", " Win");
        System.out.println("Sport's major: " + football.major() + "," + football.printIt());
        Basketball basketball=new Basketball();
        basketball.getInformation(520000,"Fenerbahçe","win");
        System.out.println("Sport's major: " + basketball.major() + "," + basketball.printIt());


    }
}