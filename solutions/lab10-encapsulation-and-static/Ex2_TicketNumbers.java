// Lab 10 · Exercise 2 of 5 · Easy · static: shared by every object
//
// TASK: Each new Ticket gets the next number: the first is 1, then 2, then 3...
// TASK: Ticket.issued (static) counts how many tickets were made in total.
// HINT: static fields belong to the CLASS, not to one object. In the constructor: issued++; number = issued;
//
// Check it:  python check.py 10.2      (from the java-hands-on folder)
public class Ex2_TicketNumbers {

    static class Ticket {
        static int issued = 0;
        int number;

        Ticket() {
            issued++;
            number = issued;
        }
    }
}
