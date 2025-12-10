import java.util.Scanner;

public class OnlineExamination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String realId="HARIHARAN", realPass="698346817";
        while(true){
            System.out.println("-----------------------------------------------------------------------");
            System.out.println("************************Welcome To Login Page*************************");
            System.out.println("-----------------------------------------------------------------------");
            System.out.print("Enter LoginID: ");
            String id,pass;
            id=sc.next();
            System.out.print("Enter Password: ");
            pass=sc.next();
            if (id.equals(realId) && pass.equals(realPass)) {
                System.out.println("-----------------------------------------------------------------------");
                System.out.println("***********************Welcome To Exam Portal*************************");
                System.out.println("-----------------------------------------------------------------------");
                while(true){
                    System.out.println("1.Exam\n2.Update Profile\n3.Logout");
                    System.out.print("Enter Your Choice: ");
                    int choice =sc.nextInt();
                    if(choice==1) {
                        int cnt = 0;
                        int totalQ = 5;
                        long ExamStartTime = System.currentTimeMillis();
                        long EndingTime = ExamStartTime + 30 * 1000;


                            System.out.println("-----------------------------------------------------------------------");
                            System.out.println("Your Exam are Going to Start Now.");
                            System.out.println("You have 30 seconds to complete 5 questions.");
                            System.out.println("-----------------------------------------------------------------------");

                            if (System.currentTimeMillis() < EndingTime) {
                                System.out.println("1. prog_am \n1.a 2.r 3.b 4.v");
                                System.out.print("Enter Correct Option: ");
                                String m = sc.next();
                                if (m.equals("2")) cnt++;
                                System.out.println("First Question Submitted.");
                                System.out.println("-----------------------------------------------------------------------");
                            }

                            if (System.currentTimeMillis() < EndingTime) {
                                System.out.println("2.intern_hip \n1.o 2.c 3.s 4.h");
                                System.out.print("Enter Correct Option: ");
                                String m = sc.next();
                                if (m.equals("3")) cnt++;
                                System.out.println("Second Question Submitted.");
                                System.out.println("-----------------------------------------------------------------------");
                            }

                            if (System.currentTimeMillis() < EndingTime) {
                                System.out.println("3.devel_pment \n1.r 2.d 3.v 4.o");
                                System.out.print("Enter Correct Option: ");
                                String m = sc.next();
                                if (m.equals("4")) cnt++;
                                System.out.println("Third Question Submitted.");
                                System.out.println("-----------------------------------------------------------------------");
                            }
                            if (System.currentTimeMillis() < EndingTime) {
                                System.out.println("4.tas_ \n1.k 2.x 3.b 4.h");
                                System.out.print("Enter Correct Option: ");
                                String m = sc.next();
                                if (m.equals("1")) cnt++;
                                System.out.println("Fourth Question Submitted.");
                                System.out.println("-----------------------------------------------------------------------");
                            }
                            if (System.currentTimeMillis() < EndingTime) {
                                System.out.println("5.educa_ion \n1.w 2.z 3.s 4.t");
                                System.out.print("Enter Correct Option: ");
                                String m = sc.next();
                                if (m.equals("4")) cnt++;
                                System.out.println("Fifth Question Submitted.");
                                System.out.println("-----------------------------------------------------------------------");
                            }
                            long ExamEndTime = System.currentTimeMillis();
                            long timeTakenMillis = ExamEndTime - ExamStartTime;
                            double timeTakenSeconds = timeTakenMillis / 1000.0;

                            int correct = cnt;
                            int wrong = totalQ - correct;
                            int score = correct * 10;
                            double percentage = (correct * 100.0) / totalQ;
                            boolean isPass = percentage >= 40;

                            System.out.println("-----------------------------------------------------------");
                            System.out.println("********************* EXAM SUMMARY ************************");
                            System.out.println("-----------------------------------------------------------");
                            System.out.println("Total Questions : " + totalQ);
                            System.out.println("Correct Answers : " + correct);
                            System.out.println("Wrong Answers   : " + wrong);
                            System.out.println("Score           : " + score + " / " + (totalQ * 10));
                            System.out.printf("Percentage       : %.2f%%\n", percentage);
                            System.out.printf("Time Taken       : %.2f seconds\n", timeTakenSeconds);
                            System.out.println("Result          : " + (isPass ? "PASS" : "FAIL"));
                            System.out.println("***********************************************************");
                    }
                    else if(choice==2){
                        try{
                            System.out.print("Enter Updated ID: ");
                            realId=sc.next();
                            System.out.print("Enter Updated Password: ");
                            realPass=sc.next();
                            System.out.println("Details are Updated Successfully!");
                        }catch(Exception e){
                            System.out.println("Failed to Update the Details");
                        }
                    }
                    else if(choice==3){
                        System.exit(0);
                    }else{
                        System.out.println("Enter a Valid Choices");
                    }
                }
            }else{
                System.out.println("Invalid Details. Try Again!");
            }
        }
    }
}
