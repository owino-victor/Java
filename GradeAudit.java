public class GradeAudit {
  public static void main(String[] args) {
    //An array to store exam values, both valid and invalid
    int[] examScores = {1, 0, -28, 90, 50, 38, 10, 45, -93, -56, 78, 136, 90, 120};
    int invalidEntries = 0;
    int validEntries = 0;
    int passedStudents = 0;
    int lowestScore = 101;
    int highestScore = -1;
    int total = 0;
    double average = 0;

    for (int score : examScores) {
      if(score >=  0 && score <= 100) {
        //Counting valid entries 
        validEntries++;

        //Counting the students that passed 
        if(score >= 50){
          passedStudents++;
        }

        //Getting the lowest and highest score
        if(score < lowestScore){
          lowestScore = score;
        }
        if (score > highestScore){
          highestScore = score;
        }

        //getting average
        total += score;

      } else {
        //A count for how many entries were invalid
        invalidEntries++;
      }
    }

    if (validEntries != 0){
      average = (double) total / validEntries;
    }
    System.out.println("There were " + validEntries + " valid entries, " + invalidEntries + " invalid entries. " + passedStudents + " students passed and the average for the students was " + average + ". The highest value was " + highestScore + " while the lowest was " + lowestScore);
  }
}
