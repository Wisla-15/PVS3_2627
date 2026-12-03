package oop.adts;

import java.util.LinkedList;
import java.util.Queue;

public class QueuePractice {
    static void pauza(int n){
        try {
            Thread.sleep(n);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
//        StringQueue queue = new StringQueue();
//        queue.enqueue("Test");
//        queue.enqueue("Dalsi");
//        queue.enqueue("slovo");
//        System.out.println(queue.peek());
//        queue.dequeue();
//        queue.dequeue();
//        queue.enqueue("Another");
//        System.out.println(queue.peek());
//        System.out.println(queue.getSize());
//
//
//        StringQueue roulette = new StringQueue();
//        roulette.enqueue("Tobík");
//        roulette.enqueue("Lukáš");
//        roulette.enqueue("Ondřej");
//        roulette.enqueue("Boháč");
//        roulette.enqueue("Novotný");
//        roulette.enqueue("Pepa");
//
//        String onTurn;
//        while (roulette.getSize() > 1){
//            //ten kdo hraje, jde z fronty ven
//            onTurn = roulette.dequeue();
//            System.out.println("Aiming at "+onTurn);
//            pauza(1000);
//
//            //sance 1/6, PREZIL
//            if (Math.random()>0.16){
//                roulette.enqueue(onTurn);
//                System.out.println(onTurn+" přežil. zatim...");
//            } else {
//                System.out.println("Hlava minus");
//            }
//            System.out.println();
//            pauza(500);
//        }
//        System.out.println("Jedinej přežil "+roulette.peek());

        LinkedList<Player> players = new LinkedList<>();
        players.add(new Player("BOb"));
        players.add(new Player("Pepa"));
        players.add(new Player("Kokot"));
        players.add(new Player("novby"));
        players.add(new Player("idk"));
        Queue<Player> playerQueue = players;
        Player current;
        while (!players.isEmpty()){
            //ten kdo hraje, jde z fronty ven
            current = playerQueue.poll();
            System.out.println("cekame na "+current.name);
            pauza(1000);

            //sance 1/6, PREZIL
            if (Math.random()>0.16){
                players.offer(current);
                System.out.println(current.name+" přežil. zatim...");
            } else {
                System.out.println(current.name+"- Hlava minus");
            }
            System.out.println();
            pauza(500);
        }
    }


}


class Player{
    String name;
    int score;

    public Player(String name) {
        this.name = name;
        score = 0;
    }
}