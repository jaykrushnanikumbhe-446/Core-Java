package MultiThereading.InterThreadCommunication;

public class Demo2_DeadLock_Situation {
    public static void main(String[] args) {

        // Make ONE box. Both threads share this same box.
        Box_2 box = new Box_2();

        // ---------- Thread 1: PRODUCER ----------
        // Job: put numbers 1 to 20 into the box, one by one.
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                try {
                    Thread.sleep(100);   // wait 100 ms (pretend we are "making" the item)
                } catch (Exception e) {
                    // ignore the error (okay for a demo, bad habit in real projects)
                }
                box.producer(i);         // try to put number i in the box
            }
        });

        // ---------- Thread 2: CONSUMER ----------
        // Job: take items out of the box, 20 times.
        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                try {
                    Thread.sleep(70);    // wait 70 ms (pretend we are "busy")
                } catch (Exception e) {
                    // ignore the error
                }
                box.consumer();          // try to take an item from the box
            }
        });

        // Start both threads. From here, they run at the same time.
        t1.start();
        t2.start();
    }
}

// The shared box. It can hold only ONE item at a time.
class Box_2 {

    // The number stored in the box. null means nothing is inside.
    // volatile = if one thread changes it, the other thread sees the new value immediately.
    volatile Integer item;

    // false = box is EMPTY, true = box is FULL.
    volatile Boolean flag = false;

    // synchronized = only ONE thread can be inside this method (or consumer())
    // at a time. The thread takes a "lock" on the box while it is inside.
    synchronized void producer(int value) {

        // If the box is already full, producer must wait.
        // This loop keeps checking again and again (busy waiting).
        while (flag == true) {
            // do nothing, just keep looping
        }

        item = value;   // put the number in the box
        flag = true;    // mark the box as FULL
        System.out.println("Producer produces " + item);
    }

    synchronized void consumer() {

        // If the box is empty, consumer must wait.
        // ⚠️ PROBLEM: consumer is waiting INSIDE a synchronized method,
        // so it is holding the lock while it waits.
        // Producer can never enter producer() to fill the box,
        // so flag never becomes true and this loop never ends. DEADLOCK-like hang.
        while (flag == false) {
            // do nothing, just keep looping
        }

        System.out.println("Consumer consumes " + item); // take the number out
        item = null;    // box is now empty
        flag = false;   // mark the box as EMPTY
    }
}