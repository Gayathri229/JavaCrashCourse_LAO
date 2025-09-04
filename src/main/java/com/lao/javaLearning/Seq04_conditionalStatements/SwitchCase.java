package com.lao.javaLearning.Seq04_conditionalStatements;

public class SwitchCase {

    String heroName = "Captain";

    public void heroOrNot(){
        switch (heroName) {
            case "Super Man":
                System.out.println("Super man is a super hero");
                break;
            case "Thor":
                System.out.println("Tho is a super hero");
                break;
            default:
                System.out.println(heroName + " Sorry I don't know this person");
                break;
            case "Captain America":
                System.out.println("Captain America is a super hero");
                break;
        }
    }

    public static void main(String[] args) {
        SwitchCase hero = new SwitchCase();
        hero.heroOrNot();
    }
}
