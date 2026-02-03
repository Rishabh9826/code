import java.util.*;

class Process {
    int id, burstTime, waitingTime, turnaroundTime;

    Process(int id, int burstTime) {
        this.id = id;
        this.burstTime = burstTime;
    }
}

public class FCFS_Scheduling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        Process[] p = new Process[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter burst time for process " + (i+1) + ": ");
            p[i] = new Process(i+1, sc.nextInt());
        }

        p[0].waitingTime = 0;
        for (int i = 1; i < n; i++) {
            p[i].waitingTime = p[i-1].waitingTime + p[i-1].burstTime;
        }

        int totalWT = 0, totalTAT = 0;
        System.out.println("\nProcess\tBurst\tWaiting\tTurnaround");
        for (int i = 0; i < n; i++) {
            p[i].turnaroundTime = p[i].burstTime + p[i].waitingTime;
            totalWT += p[i].waitingTime;
            totalTAT += p[i].turnaroundTime;
            System.out.println("P" + p[i].id + "\t" + p[i].burstTime + "\t" +
                               p[i].waitingTime + "\t" + p[i].turnaroundTime);
        }

        System.out.println("\nAverage Waiting Time: " + (float)totalWT/n);
        System.out.println("Average Turnaround Time: " + (float)totalTAT/n);
    }
}
