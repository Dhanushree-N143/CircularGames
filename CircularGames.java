import java.util.*;

class CircularGames {
    static class Node {
        int id;
        String role;
        String color;
        int hp;
        boolean infected;
        Node next;
        Node(int id) {
            this.id = id;
            this.hp = 100;
            this.role = "";
            this.color = "";
            this.infected = false;
            this.next = null;
        }
    }

    static void josephusProblem(Scanner sc) {
        System.out.print("Enter number of players: ");
        int n = sc.nextInt();
        System.out.print("Enter step (k): ");
        int k = sc.nextInt();

        Node head = new Node(1), prev = head;
        for (int i = 2; i <= n; i++) {
            Node node = new Node(i);
            prev.next = node;
            prev = node;
        }
        prev.next = head;

        Node ptr = head, before = prev;
        while (ptr.next != ptr) {
            for (int i = 1; i < k; i++) {
                before = ptr;
                ptr = ptr.next;
            }
            System.out.println("Eliminated: " + ptr.id);
            before.next = ptr.next;
            ptr = ptr.next;
        }
        System.out.println("Survivor: " + ptr.id);
    }

    static void leaderElection(Scanner sc) {
        System.out.print("Enter number of pawns: ");
        int n = sc.nextInt();
        Node head = new Node(1), prev = head;
        for (int i = 2; i <= n; i++) {
            Node node = new Node(i);
            prev.next = node;
            prev = node;
        }
        prev.next = head;

        Random rand = new Random();
        Node ptr = head, before = prev;
        while (ptr.next != ptr) {
            int steps = rand.nextInt(n) + 1;
            for (int i = 0; i < steps; i++) {
                before = ptr;
                ptr = ptr.next;
            }
            System.out.println("Eliminated: " + ptr.id);
            before.next = ptr.next;
            ptr = ptr.next;
        }
        System.out.println("New Leader: " + ptr.id);
    }

    static void colorElimination(Scanner sc) {
        System.out.print("Enter number of pawns: ");
        int n = sc.nextInt();
        String[] colors = {"Red", "Green", "Blue", "Yellow"};
        Node head = new Node(1), prev = head;
        head.color = colors[0 % 4];
        for (int i = 2; i <= n; i++) {
            Node node = new Node(i);
            node.color = colors[(i - 1) % 4];
            prev.next = node;
            prev = node;
        }
        prev.next = head;

        System.out.print("Enter color to eliminate: ");
        String chosen = sc.next();

        Node ptr = head, before = prev;
        int total = n;
        do {
            if (ptr.color.equalsIgnoreCase(chosen)) {
                System.out.println("Eliminated: Pawn " + ptr.id + " (" + ptr.color + ")");
                before.next = ptr.next;
                total--;
                ptr = ptr.next;
            } else {
                before = ptr;
                ptr = ptr.next;
            }
        } while (total > 0 && ptr != before);

        HashMap<String, Integer> count = new HashMap<>();
        ptr = before;
        do {
            count.put(ptr.color, count.getOrDefault(ptr.color, 0) + 1);
            ptr = ptr.next;
        } while (ptr != before);

        System.out.println("Survivors by color: " + count);
    }

    static void musicalChairs(Scanner sc) {
        System.out.print("Enter number of players: ");
        int n = sc.nextInt();
        Node head = new Node(1), prev = head;
        for (int i = 2; i <= n; i++) {
            Node node = new Node(i);
            prev.next = node;
            prev = node;
        }
        prev.next = head;

        Random rand = new Random();
        Node ptr = head, before = prev;
        while (ptr.next != ptr) {
            int steps = rand.nextInt(n) + 1;
            for (int i = 0; i < steps; i++) {
                before = ptr;
                ptr = ptr.next;
            }
            System.out.println("Removed: " + ptr.id);
            before.next = ptr.next;
            ptr = ptr.next;
            n--;
        }
        System.out.println("Winner: " + ptr.id);
    }

    static void infectionSpread(Scanner sc) {
        System.out.print("Enter number of pawns: ");
        int n = sc.nextInt();
        Node head = new Node(1), prev = head;
        for (int i = 2; i <= n; i++) {
            Node node = new Node(i);
            prev.next = node;
            prev = node;
        }
        prev.next = head;

        Node center = head;
        center.infected = true;
        int rounds = 0, infectedCount = 1;

        while (infectedCount < n) {
            rounds++;
            Node temp = head;
            do {
                if (temp.infected) {
                    temp.next.infected = true;
                    Node back = head;
                    while (back.next != temp) back = back.next;
                    back.infected = true;
                }
                temp = temp.next;
            } while (temp != head);

            infectedCount = 0;
            Node t = head;
            do {
                if (t.infected) infectedCount++;
                t = t.next;
            } while (t != head);

            System.out.println("After round " + rounds + ": Infected = " + infectedCount);
        }
        System.out.println("Total rounds: " + rounds);
    }

    static void hotPotato(Scanner sc) {
        System.out.print("Enter number of players: ");
        int n = sc.nextInt();
        System.out.print("Enter k (passes): ");
        int k = sc.nextInt();

        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= n; i++) q.add(i);

        while (q.size() > 1) {
            for (int i = 1; i < k; i++) q.add(q.remove());
            System.out.println("Eliminated: " + q.remove());
        }
        System.out.println("Survivor: " + q.peek());
    }

    static void colorMatching(Scanner sc) {
        System.out.print("Enter number of pawns: ");
        int n = sc.nextInt();
        String[] colors = {"Red", "Green", "Blue", "Yellow"};
        Node head = new Node(1), prev = head;
        head.color = colors[0 % 4];
        for (int i = 2; i <= n; i++) {
            Node node = new Node(i);
            node.color = colors[(i - 1) % 4];
            prev.next = node;
            prev = node;
        }
        prev.next = head;

        Random rand = new Random();
        int choice = rand.nextInt(n) + 1;
        Node start = head;
        while (start.id != choice) start = start.next;
        System.out.println("Selected Pawn: " + start.id + " (" + start.color + ")");

        Node cw = start.next, ccw = head;
        while (ccw.next != start) ccw = ccw.next;
        while (!cw.color.equals(start.color)) cw = cw.next;
        while (!ccw.color.equals(start.color)) {
            Node back = head;
            while (back.next != ccw) back = back.next;
            ccw = back;
        }
        System.out.println("Nearest clockwise match: Pawn " + cw.id);
        System.out.println("Nearest counter-clockwise match: Pawn " + ccw.id);
    }

    static void defenseGame(Scanner sc) {
        System.out.print("Enter number of pawns (excluding center): ");
        int n = sc.nextInt();
        Node center = new Node(0);
        center.role = "Center";
        center.hp = 500;

        Node head = new Node(1), prev = head;
        System.out.print("Pawn 1 role (Attacker/Defender): ");
        head.role = sc.next();
        System.out.print("Pawn 1 HP: ");
        head.hp = sc.nextInt();
        for (int i = 2; i <= n; i++) {
            Node node = new Node(i);
            System.out.print("Pawn " + i + " role (Attacker/Defender): ");
            node.role = sc.next();
            System.out.print("Pawn " + i + " HP: ");
            node.hp = sc.nextInt();
            prev.next = node;
            prev = node;
        }
        prev.next = head;
        center.next = head;
        prev.next = center;

        Random rand = new Random();
        Node ptr = head, before = prev;
        while (true) {
            int steps = rand.nextInt(n + 1) + 1;
            for (int i = 0; i < steps; i++) {
                before = ptr;
                ptr = ptr.next;
            }
            if (ptr.role.equalsIgnoreCase("Attacker")) {
                System.out.println("Attacker chosen: Pawn " + ptr.id + " (HP=" + ptr.hp + ")");
                ptr.hp -= 50;
                if (ptr.hp <= 0) {
                    System.out.println("Pawn " + ptr.id + " eliminated!");
                    before.next = ptr.next;
                    ptr = ptr.next;
                    n--;
                }
            }
            if (n == 0) {
                System.out.println("All attackers eliminated! Defenders win!");
                break;
            }
            if (center.hp <= 0) {
                System.out.println("Center pawn defeated! Game Over.");
                break;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Circular Games Menu ---");
            System.out.println("1. Josephus Problem");
            System.out.println("2. Leader Election Game");
            System.out.println("3. Color-Based Elimination");
            System.out.println("4. Musical Chairs");
            System.out.println("5. Infection Spread Simulation");
            System.out.println("6. Hot Potato Game");
            System.out.println("7. Color Matching Challenge");
            System.out.println("8. Defense Game");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: josephusProblem(sc); break;
                case 2: leaderElection(sc); break;
                case 3: colorElimination(sc); break;
                case 4: musicalChairs(sc); break;
                case 5: infectionSpread(sc); break;
                case 6: hotPotato(sc); break;
                case 7: colorMatching(sc); break;
                case 8: defenseGame(sc); break;
                case 9: System.exit(0);
                default: System.out.println("Invalid choice");
            }
        }
    }
}
