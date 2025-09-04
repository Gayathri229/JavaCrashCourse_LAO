package com.lao.javaLearning.Seq04_conditionalStatements;

public class if_Else_if_Ladder {

    String myHeroName = "Super Man";

    public void heroGuesser(){
        if(myHeroName.equals("Iron Man"))
            System.out.println("You thought Iron Man");
        else if(myHeroName.equals("Super Man"))
            System.out.println("You thought Super Man");
        else if(myHeroName.equals("Thor"))
            System.out.println("You thought Thor");
        else
            System.out.println("Sorry I can't guess your hero");
    }

    public static void main(String[] args) {
        if_Else_if_Ladder hero = new if_Else_if_Ladder();
        hero.heroGuesser();
    }
}
