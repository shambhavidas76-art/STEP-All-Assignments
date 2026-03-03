public class SamAverage {
    public static void main(String[] args) {
        int maths = 94;
        int physics = 95;
        int chemistry = 96;

        int total = maths + physics + chemistry; // total marks
        int subjects = 3; // number of subjects

        // calculate percentage
        double averagePercent = (double) total / subjects;

        System.out.println("Sam's average mark in PCM is " + averagePercent);
    }
}