/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printgrades;

/**
 *
 * @author sivagamasrinivasan
 */
enum GradeLetters {
    A_plus, A, B, C
}

public class Grades {

    public void gradeDetail(GradeLetters code) {
        switch (code) {
            case A_plus:
                System.out.println("EXCELLENT");
                break;
            case A:
                System.out.println("VERY GOOD");
                break;
            case B:
                System.out.println("GOOD");
                break;
            case C:
                System.out.println("SATISFACTORY");
                break;
            default:
                System.out.println("NOT VALID CODE");
                break;
        }
    }
}
