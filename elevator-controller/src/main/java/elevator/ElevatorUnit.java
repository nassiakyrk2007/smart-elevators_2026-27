package main.java.elevator;
import common.Movement_state;

/**
 * Το "συμβόλαιο" ανάμεσα στον REST server (Άτομο 4) και στον ανελκυστήρα (Άτομο 5).
 * Ο server μιλάει ΜΟΝΟ με αυτό το interface. Την υλοποίηση (ElevatorController) τη γράφει ο Άτομο 5.
 *
 * Όροφοι: 0 .. (all_floors - 1).
 */
public interface ElevatorUnit {

    /** Ξεκινά τον κύκλο κίνησης (σε δικό του thread). */
    void start();

    /** Σταματά τον κύκλο κίνησης. */
    void stop();

    /**
     * Προσθέτει μία στάση. Δεν μπλοκάρει.
     * @throws IllegalArgumentException αν ο όροφος είναι εκτός ορίων
     */
    void addStop(int floor);

    /**
     * Προσθέτει διαδρομή επιβάτη: ο ανελκυστήρας πρέπει να περάσει ΠΡΩΤΑ από τον pickupFloor
     * και ΜΕΤΑ από τον destinationFloor. Δεν μπλοκάρει.
     * @throws IllegalArgumentException αν κάποιος όροφος είναι εκτός ορίων ή pickup == destination
     */
    void addTrip(int pickupFloor, int destinationFloor);

    /** Στιγμιότυπο (αντίγραφο) της κατάστασης: όνομα, όροφος, κατεύθυνση, πόρτες, επόμενες στάσεις. Thread-safe. */
    Movement_state getStatus();
}
