import java.util.*;

// CO-4: Using Java Collections (HashMap) for fast lookup
// Invitation class (Basic data structure object)
class Invitation {
    String eventName;
    String hostName;
    String date;
    int priority;

    Invitation(String eventName, String hostName, String date, int priority) {
        this.eventName = eventName;
        this.hostName = hostName;
        this.date = date;
        this.priority = priority;
    }

    void display() {
        System.out.println("Event: " + eventName +
                " | Host: " + hostName +
                " | Date: " + date +
                " | Priority: " + priority);
    }
}


// CO-2: Node implementation for Linked List ADT

class Node {
    Invitation data;
    Node next;

    Node(Invitation data) {
        this.data = data;
        this.next = null;
    }
}


// CO-2: Linked List Abstract Data Type
// Operations: Insert, Traverse, Search

class InvitationList {
    Node head;

    // Insert operation in Linked List
    void insert(Invitation inv) {
        Node newNode = new Node(inv);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null)
            temp = temp.next;

        temp.next = newNode;
    }

    // Traverse operation
    void displayAll() {
        Node temp = head;

        while (temp != null) {
            temp.data.display();
            temp = temp.next;
        }
    }

    
    // CO-1: Linear Search Algorithm
    // Time Complexity: O(n)

    void search(String eventName) {

        Node temp = head;

        while (temp != null) {

            if (temp.data.eventName.equalsIgnoreCase(eventName)) {

                System.out.println("Invitation Found:");
                temp.data.display();
                return;
            }

            temp = temp.next;
        }

        System.out.println("Invitation Not Found");
    }
}


// CO-1: Sorting Algorithms
// Example: Bubble Sort
// Time Complexity: O(n²)

class SortAlgorithms {

    static void bubbleSort(List<Invitation> list) {

        int n = list.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (list.get(j).eventName.compareTo(list.get(j + 1).eventName) > 0) {

                    Invitation temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }
}

// -----------------------------
// Main Program
// -----------------------------
class CreativeEventInvitation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // CO-2: Using Linked List ADT to store invitations
        InvitationList list = new InvitationList();

        // -----------------------------
        // CO-3: Queue (FIFO) for sending invitations
        // -----------------------------
        Queue<Invitation> sendQueue = new LinkedList<>();

        // -----------------------------
        // CO-3: Priority Queue / Heap
        // Used for VIP invitations
        // Highest priority processed first
        // -----------------------------
        PriorityQueue<Invitation> priorityInv = new PriorityQueue<>(Comparator.comparingInt(a -> -a.priority));

        // -----------------------------
        // CO-4: HashMap for fast lookup
        // Average Time Complexity: O(1)
        // -----------------------------
        HashMap<String, Invitation> invitationMap = new HashMap<>();

        int choice;

        do {

            System.out.println("\n==== Creative Event Invitation System ====");
            System.out.println("1. Create Invitation");
            System.out.println("2. Display Invitations");
            System.out.println("3. Search Invitation");
            System.out.println("4. Sort Invitations");
            System.out.println("5. Send Invitation (Queue)");
            System.out.println("6. Show Priority Invitations");
            System.out.println("7. Exit");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Event Name: ");
                    String event = sc.nextLine();

                    System.out.print("Enter Host Name: ");
                    String host = sc.nextLine();

                    System.out.print("Enter Date: ");
                    String date = sc.nextLine();

                    System.out.print("Enter Priority (1-5): ");
                    int priority = sc.nextInt();

                    Invitation inv = new Invitation(event, host, date, priority);

                    // CO-2: Insert into Linked List
                    list.insert(inv);

                    // CO-3: Add invitation to Queue
                    sendQueue.add(inv);

                    // CO-3: Add invitation to Priority Queue
                    priorityInv.add(inv);

                    // CO-4: Store in HashMap
                    invitationMap.put(event, inv);

                    System.out.println("Invitation Created!");
                    break;

                case 2:

                    System.out.println("\nAll Invitations:");
                    list.displayAll();
                    break;

                case 3:

                    System.out.print("Enter Event Name to Search: ");
                    String search = sc.nextLine();

                    // CO-1: Linear Search
                    list.search(search);
                    break;

                case 4:

                    // CO-1: Sorting using Bubble Sort
                    List<Invitation> tempList = new ArrayList<>(invitationMap.values());

                    SortAlgorithms.bubbleSort(tempList);

                    System.out.println("Sorted Invitations:");
                    for (Invitation i : tempList)
                        i.display();

                    break;

                case 5:

                    // CO-3: Queue operation (FIFO)
                    if (!sendQueue.isEmpty()) {

                        Invitation sent = sendQueue.poll();

                        System.out.println("Invitation Sent:");
                        sent.display();
                    } else {
                        System.out.println("No Invitations to Send");
                    }

                    break;

                case 6:

                    // CO-3: Priority Queue operation
                    System.out.println("Priority Invitations:");

                    for (Invitation i : priorityInv)
                        i.display();

                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;
            }

        } while (choice != 7);

        sc.close();
    }
}