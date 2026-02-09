import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Main {

    //  TASK MODEL  
    static class Task {
        int id;
        String title;
        int basePriority; // 1 (low) - 5 (high)
        LocalDateTime deadline;

        Task(int id, String title, int basePriority, LocalDateTime deadline) {
            this.id = id;
            this.title = title;
            this.basePriority = basePriority;
            this.deadline = deadline;
        }
    }

    //  PRIORITY LOGIC 
    static int calculatePriority(Task task) {
        int score = task.basePriority;

        long minutesLeft = Duration.between(
                LocalDateTime.now(), task.deadline).toMinutes();

        if (minutesLeft < 0) {
            score += 10; // overdue penalty
        } else if (minutesLeft < 60) {
            score += 5; // urgent
        } else if (minutesLeft < 240) {
            score += 2; // approaching deadline
        }

        return score;
    }

    //   SCHEDULER 
    static class TaskScheduler {
        private final Map<Integer, Task> taskMap = new HashMap<>();
        private final PriorityQueue<Task> queue = new PriorityQueue<>(
                (a, b) -> calculatePriority(b) - calculatePriority(a)
        );

        void addTask(Task task) {
            taskMap.put(task.id, task);
            queue.offer(task);
        }

        Task getNextTask() {
            while (!queue.isEmpty()) {
                Task task = queue.poll();
                if (taskMap.containsKey(task.id)) {
                    return task;
                }
            }
            return null;
        }
    }

    //  MAIN  
    public static void main(String[] args) {

        TaskScheduler scheduler = new TaskScheduler();

        scheduler.addTask(new Task(
                1, "Learn something new and improve the skills", 3,
                LocalDateTime.now().plusHours(2)));

        scheduler.addTask(new Task(
                2, "Gym workout and meditation", 2,
                LocalDateTime.now().plusHours(2)));

        scheduler.addTask(new Task(
                3, "Apply the knowledge that you have gained to solve the real world problem ", 4,
                LocalDateTime.now().minusMinutes(30)));

        Task next = scheduler.getNextTask();

        System.out.println("Next task to execute: " + next.title);
    }
}
