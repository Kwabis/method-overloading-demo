public class Main {

    public double calculateClassAverage(double score1, double score2){
        double average = (score1 + score2) / 2;
        return average;
    }

    public double calculateClassAverage(double score1, double score2, double score3){
        double average = (score1 + score2 + score3) / 3;
        return average;
    }

    public double calculateClassAverage(double[] scores){
        double sum = 0;
        for (double score : scores){
            sum += score;
        }

        double average = sum / scores.length;
        return average;
    }

    public static void main(String[] args){
        Main mean = new Main();

        double result1 = mean.calculateClassAverage(45.5, 68.9);
        System.out.println("Average of 2 scores: " + result1);

        double result2 = mean.calculateClassAverage(45.5, 68.9, 70.4);
        System.out.println("Average of 3 scores: " + result2);

        double[] scores = {45.5, 68.9, 70.4, 78.2};
        double result3 = mean.calculateClassAverage(scores);
        System.out.println("Average of array scores: " + result3);
    }
}
