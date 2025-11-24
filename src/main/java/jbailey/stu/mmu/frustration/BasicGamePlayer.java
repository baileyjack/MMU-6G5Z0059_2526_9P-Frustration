//package jbailey.stu.mmu.frustration;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//
//import java.util.Arrays;
//import java.util.List;
//import java.util.Random;
//
//@Slf4j
//@Service
//public class BasicGamePlayer {
//
//    public void playGame() {
//        log.info("Simple Frustration Started!\n");
//
//        // Define Simple Frustration player paths
//        List<String> redPath = Arrays.asList(
//                "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18",
//                "R1", "R2", "R3"
//        );
//
//        List<String> bluePath = Arrays.asList(
//                "10", "11", "12", "13", "14", "15", "16", "17", "18", "1", "2", "3", "4", "5", "6", "7", "8", "9",
//                "B1", "B2", "B3"
//        );
//
//        String[] playerNames = {"Red", "Blue"};
//        List<String>[] playerPaths = new List[]{redPath, bluePath};
//        int[] positions = {0, 0};
//        int[] turnsTaken = {0, 0};
//        boolean gameWon = false;
//
//        Random dice = new Random();
//
//        while (!gameWon) {
//            for (int i = 0; i < playerNames.length; i++) {
//                String name = playerNames[i];
//                List<String> path = playerPaths[i];
//
//                int die1 = dice.nextInt(6) + 1;
//                int die2 = dice.nextInt(6) + 1;
//                int rollTotal = die1 + die2;
//
//                turnsTaken[i]++;
//                System.out.printf("Turn %d: %s rolls %d + %d = %d%n", turnsTaken[i], name, die1, die2, rollTotal);
//
//                String beforeMove = path.get(Math.min(positions[i], path.size() - 1));
//                System.out.println("Before move: " + beforeMove);
//
//                positions[i] += rollTotal;
//
//                if (positions[i] >= path.size()) {
//                    System.out.printf("%s reached the end and wins! %n%n", name);
//                    gameWon = true;
//                    break;
//                }
//
//                String afterMove = path.get(positions[i]);
//                System.out.println("After move: " + afterMove);
//                System.out.printf("Total turns taken by %s: %d%n%n", name, turnsTaken[i]);
//            }
//        }
//
//        int totalTurns = turnsTaken[0] + turnsTaken[1];
//        System.out.printf("Game Over! Total turns taken: %d%n", totalTurns);
//    }
//}
