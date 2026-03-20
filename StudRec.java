import java.util.*;
public class StudRec {
    static void getstudents(Scanner sc, String[] names, double[][] grades) {
        for (int i = 0; i < 10; i++) {
            System.out.println("Enter Name: ");
            names[i] = sc.next();
            for (int j = 0; j < 3; j++) {
                System.out.print("Enter Grade for " + (j + 1) + ":");
                grades[i][j] = sc.nextDouble();
            }
            sc.nextLine();
            System.out.println();
        }

    }
    static int sortmenu(Scanner sc){
    System.out.println("""
                            ---Sort by---
                            1.Names
                            2.Math
                            3.English
                            4.Science
                            5.Average
                            """);
    System.out.print("Option: ");
    return sc.nextInt();
}
    public static void sort(String[] names, double[][] grades,Scanner sc) {
        switch (sortmenu(sc)){
            case 1:
                for(int i = 0; i < names.length - 1; i++) {
                    for (int j = 0; j < names.length - i - 1; j++) {
                        if (names[j].compareToIgnoreCase(names[j + 1]) > 0) {
                            String tempname = names[j];
                            names[j] = names[j + 1];
                            names[j + 1] = tempname;

                            double[] tempgrade = grades[j];
                            grades[j] = grades[j + 1];
                            grades[j + 1] = tempgrade;
                        }
                    }
                }break;
            case 2:
                for(int i = 0; i < names.length - 1; i++){
                    for(int j = 0; j < names.length - i - 1; j++){
                        if(grades[j][0]>grades[j+1][0]){
                            String tempname = names[j];
                            names[j] = names[j+1];
                            names[j+1] = tempname;

                            double[] tempgrade = grades[j];
                            grades[j] = grades[j+1];
                            grades[j+1] = tempgrade;
                        }
                    }
                }break;
            case 3:
                for(int i = 0; i < names.length - 1; i++){
                    for(int j = 0; j < names.length - i - 1; j++){
                        if(grades[j][1]>grades[j+1][1]){
                            String tempname = names[j];
                            names[j] = names[j+1];
                            names[j+1] = tempname;

                            double[] tempgrade = grades[j];
                            grades[j] = grades[j+1];
                            grades[j+1] = tempgrade;
                        }
                    }
                }
                break;
            case 4:
                for(int i = 0; i < names.length - 1; i++){
                    for(int j = 0; j < names.length - i - 1; j++){
                        if(grades[j][2]>grades[j+1][2]){
                            String tempname = names[j];
                            names[j] = names[j+1];
                            names[j+1] = tempname;

                            double[] tempgrade = grades[j];
                            grades[j] = grades[j+1];
                            grades[j+1] = tempgrade;
                        }
                    }
                }
                break;
            case 5:
                for(int i = 0; i < names.length - 1; i++){
                    for(int j = 0; j < names.length - i - 1; j++){
                        if(getave(grades, j) > getave(grades, j+1)){
                            String tempname = names[j];
                            names[j] = names[j+1];
                            names[j+1] = tempname;

                            double[] tempgrade = grades[j];
                            grades[j] = grades[j+1];
                            grades[j+1] = tempgrade;
                        }
                    }
                }
                break;

}
    }
    public static void display(String[] names, double[][] grades,Scanner sc){
        sort(names,grades,sc);
        for(int i = 0; i < names.length; i++){

            System.out.print(names[i] + " | ");

            for(int j = 0; j < grades[i].length; j++){
                System.out.print(grades[i][j] + " | ");
            }
            double avg = getave(grades, i);
            System.out.printf("Avg: %.1f", avg);

            System.out.println();
        }
    }
    static double getave(double[][] grades, int index){
        double sum = 0;
        for(int i = 0; i< grades[index].length; i++){
            sum += grades[index][i];
        }
        return sum / grades[index].length;
    }
    static void search(String[] names, double[][] grades, Scanner sc){
        System.out.print("Enter name to search: ");
        String target = sc.nextLine();
        boolean found = false;
        for(int i = 0; i < names.length; i++){
            if(names[i].equalsIgnoreCase(target)){
                System.out.println("Student Found!");
                System.out.print("Name: " + names[i] + " | ");
                for(int j = 0; j < grades[i].length; j++){
                    System.out.print(grades[i][j] + " | ");
                }
                double avg = getave(grades, i);
                System.out.printf("Avg: %.1f", avg);
                System.out.println();
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Student not found.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] name = null;
        double[][] grades = null;
        int option;
        boolean run = true;
        while (run) {
            System.out.println("""
                    ---Student Records---
                    1.Show all Students
                    2.Add Student
                    3.Search
                    4.Exit
                    """);
            System.out.print("Option: ");
            option = sc.nextInt();
            switch (option) {
                case 1:
                    if(name == null){
                        System.out.println("No Data Yet!");
                    }else{
                        display(name,grades,sc);
                    }
                    break;
                case 2:
                    name = new String[10];
                    grades = new double[10][3];
                    getstudents(sc, name, grades);
                    break;
                case 3:
                    if(name == null){
                        System.out.println("No data yet!");
                    }else{
                        sc.nextLine();
                        search(name, grades, sc);
                    }
                    break;
                case 4:
                    run = false;
                    break;
            }
        }
    }
}