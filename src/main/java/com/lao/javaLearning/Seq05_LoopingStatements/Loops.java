package com.lao.javaLearning.Seq05_LoopingStatements;

public class Loops {

    public static void main(String[] args) {

        for (int times = 0; times < 25; times++){
            System.out.println("I can program! I can learn");
        }

        //while - entry controlled
        int time = 0;
        while (time<25){
            System.out.println("Everything will be alright");
            time++;
        }

        //do while - exit controlled
        int t = 0;
        do {
            System.out.println("*tha pathukalam");
            t++;
        }while (t<25);

    }
}
