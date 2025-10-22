public class main {
    public static void main(String[] args){
       WordMatch w = new WordMatch("mississippi");
       System.out.println(w.scoreGuess("i"));
       System.out.println(w.scoreGuess("iss"));
       System.out.println(w.scoreGuess("issipp"));
       System.out.println(w.scoreGuess("mississippi"));

       WordMatch m = new WordMatch("aaaabb");
       System.out.println(m.scoreGuess("a"));
       System.out.println(m.scoreGuess("aaa"));
       System.out.println(m.scoreGuess("aaab"));
       System.out.println(m.scoreGuess("aaaabb"));


       WordMatch game = new WordMatch("concentration");
       System.out.println(game.scoreGuess("ten"));
       System.out.println(game.scoreGuess("ten"));
       System.out.println(game.findBetterGuess("ten", "nation"));
       System.out.println(game.scoreGuess("con"));
       System.out.println(game.scoreGuess("cat"));
       System.out.println(game.findBetterGuess("con", "cat"));
    }
}
