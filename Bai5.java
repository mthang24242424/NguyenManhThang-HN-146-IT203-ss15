import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Bai5 {

    static class Patient {
        private String id;
        private String name;

        public Patient(String id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "ID: " + id + " | Tên: " + name;
        }
    }

    static class TreatmentStep {
        private String description;
        private String time;

        public TreatmentStep(String description, String time) {
            this.description = description;
            this.time = time;
        }

        @Override
        public String toString() {
            return time + " - " + description;
        }
    }

    static class EmergencyCase {
        private Patient patient;
        private Stack<TreatmentStep> steps = new Stack<>();

        public EmergencyCase(Patient patient) {
            this.patient = patient;
        }

        public void addStep(TreatmentStep step) {
            steps.push(step);
        }

        public TreatmentStep undoStep() {
            if (steps.isEmpty()) {
                return null;
            }
            return steps.pop();
        }

        public void displaySteps() {
            if (steps.isEmpty()) {
                System.out.println("Chưa có bước xử lý nào.");
                return;
            }

            System.out.println("Các bước xử lý của bệnh nhân " + patient + ":");
            for (TreatmentStep step : steps) {
                System.out.println(step);
            }
        }

        public Patient getPatient() {
            return patient;
        }
    }

    static class EmergencyCaseQueue {
        private Queue<EmergencyCase> cases = new LinkedList<>();

        public void addCase(EmergencyCase c) {
            cases.offer(c);
        }

        public EmergencyCase getNextCase() {
            return cases.poll();
        }

        public boolean isEmpty() {
            return cases.isEmpty();
        }
    }

    public static void main(String[] args) {
        EmergencyCaseQueue queue = new EmergencyCaseQueue();

        EmergencyCase case1 = new EmergencyCase(new Patient("BN01", "Nguyễn Văn A"));
        EmergencyCase case2 = new EmergencyCase(new Patient("BN02", "Trần Thị B"));

        queue.addCase(case1);
        queue.addCase(case2);

        EmergencyCase current = queue.getNextCase();
        System.out.println("Đang xử lý: " + current.getPatient());

        current.addStep(new TreatmentStep("Tiếp nhận bệnh nhân", "08:00"));
        current.addStep(new TreatmentStep("Chẩn đoán ban đầu", "08:10"));
        current.addStep(new TreatmentStep("Điều trị", "08:30"));

        current.displaySteps();

        System.out.println("\nUndo bước xử lý:");
        System.out.println(current.undoStep());

        System.out.println("\nSau khi undo:");
        current.displaySteps();
    }
}