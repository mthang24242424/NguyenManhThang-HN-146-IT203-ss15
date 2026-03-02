import java.util.LinkedList;
import java.util.Queue;

public class Bai2 {
    static class Patient {
        private String id;
        private String name;
        private int age;

        public Patient(String id, String name, int age){
            this.id = id;
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        @Override
        public String toString(){
            return "ID: " + id + "| Tên: " + name + "| Tuổi: " + age;
        }
    }

    static class PatientQueue{
        private Queue<Patient> queue = new LinkedList<>();

        public void addPatient(Patient patient){
            queue.offer(patient);
        }

        public Patient callNextPatient(){
            if(queue.isEmpty()){
                return null;
            }
            return queue.poll();
        }

        public Patient peekNextPatient(){
            if(queue.isEmpty()){
                return null;
            }
            return queue.peek();
        }

        public boolean isEmpty(){
            return queue.isEmpty();
        }

        public void displayQueue(){
            if(queue.isEmpty()){
                System.out.println("Không có bệnh nhân nào trong hàng đợi");
                return;
            }
            for(Patient patient : queue){
                System.out.println(patient);
            }
        }
    }
    public static void main(String[] args){
        PatientQueue pq = new PatientQueue();
        pq.addPatient(new Patient("P001", "Nguyen Van A", 30));
        pq.addPatient(new Patient("P002", "Le Thi B", 25));
        pq.addPatient(new Patient("P003", "Tran Van C", 40));

        pq.displayQueue();

        System.out.println("\nBệnh nhân tiếp theo:");
        System.out.println(pq.peekNextPatient());

        System.out.println("\nGọi khám:");
        System.out.println(pq.callNextPatient());

        System.out.println("\nDanh sách bệnh nhân sau khi gọi khám:");
        pq.displayQueue();
    }

}
