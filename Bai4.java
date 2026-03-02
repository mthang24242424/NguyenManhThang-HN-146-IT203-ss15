import java.util.PriorityQueue;

public class Bai4 {

    static class EmergencyPatient {
        private String id;
        private String name;
        private int priority;
        private int order;

        public EmergencyPatient(String id, String name, int priority, int order) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.order = order;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getPriority() {
            return priority;
        }

        public int getOrder() {
            return order;
        }

        @Override
        public String toString() {
            String level = (priority == 1) ? "Cấp cứu" : "Thông thường";
            return "ID: " + id + " | Tên: " + name + " | Mức độ: " + level;
        }
    }

    static class EmergencyQueue {
        private int counter = 0;

        private PriorityQueue<EmergencyPatient> queue =
                new PriorityQueue<>((a, b) -> {
                    if (a.getPriority() != b.getPriority()) {
                        return a.getPriority() - b.getPriority();
                    }
                    return a.getOrder() - b.getOrder();
                });

        public void addPatient(EmergencyPatient p) {
            queue.offer(p);
        }

        public EmergencyPatient callNextPatient() {
            return queue.poll();
        }

        public void displayQueue() {
            if (queue.isEmpty()) {
                System.out.println("Không có bệnh nhân trong hàng đợi.");
                return;
            }

            System.out.println("Thứ tự bệnh nhân được khám:");
            PriorityQueue<EmergencyPatient> temp = new PriorityQueue<>(queue);
            while (!temp.isEmpty()) {
                System.out.println(temp.poll());
            }
        }

        public int nextOrder() {
            return counter++;
        }
    }

    public static void main(String[] args) {
        EmergencyQueue eq = new EmergencyQueue();

        eq.addPatient(new EmergencyPatient("BN01", "Nguyễn Văn A", 2, eq.nextOrder()));
        eq.addPatient(new EmergencyPatient("BN02", "Trần Thị B", 1, eq.nextOrder()));
        eq.addPatient(new EmergencyPatient("BN03", "Lê Văn C", 2, eq.nextOrder()));
        eq.addPatient(new EmergencyPatient("BN04", "Phạm Văn D", 1, eq.nextOrder()));

        eq.displayQueue();

        System.out.println("\nGọi khám:");
        System.out.println(eq.callNextPatient());
        System.out.println(eq.callNextPatient());
    }
}