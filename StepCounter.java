public class StepCounter {
  public static void main(String[] args) {
    int targetSteps = 10000;
    int[] dailySteps = {1234, 830, 1002, 2349, 901, 1212, 999};
    int totalSteps = 0;
    
    for(int steps : dailySteps){
      totalSteps += steps;
    }

    if(totalSteps >= targetSteps) {
      System.out.println("Your total steps for this week was " + totalSteps + ". You did achieve your weekly target.");
    } else {
      System.out.println("Your total steps for this week was " + totalSteps + ". You did not achieve your weekly target.");
    }
  }
}
