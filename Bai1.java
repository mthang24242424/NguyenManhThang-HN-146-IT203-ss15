import java.util.Stack;

public class Bai1 {
    static class EditAction{
        private String description;
        private String time;

        public EditAction(String description, String time){
            this.description = description;
            this.time = time;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        @Override
        public String toString(){
            return "Mô tả: " + description + "| Thời gian: " + time;
        }
    }

    static class MedicalRecordHistory {
        private Stack<EditAction> history = new Stack<>();

        public void addEdit(EditAction action){
            history.push(action);
        }

        public EditAction undoEdit(){
            if(history.isEmpty()){
                return null;
            }
            return history.pop();
        }
        public EditAction getLatestEdit(){
            if(history.isEmpty()){
                return null;
            }
            return history.peek();
        }

        public boolean isEmpty(){
            return history.isEmpty();
        }
        public void displayHistory(){
            if(history.isEmpty()){
                System.out.println("Không có lịch sử chỉnh sửa");
                return;
            }
            System.out.println("Danh sách chỉnh sửa: ");
            for(EditAction action : history){
                System.out.println(action);
            }
        }

    }

    static void main() {
        MedicalRecordHistory history = new MedicalRecordHistory();
        history.addEdit(new EditAction("Cập nhật chẩn đoán", "09:30"));
        history.addEdit(new EditAction("Thêm kết quả xét nghiệm", "09:30"));
        history.addEdit(new EditAction("Sửa đơn thuốc", "10:00"));

        history.displayHistory();

        System.out.println("Chỉnh sửa gần nhất: ");
        System.out.println(history.getLatestEdit());

        System.out.println("Hoàn tác chỉnh sửa gần nhất: ");
        System.out.println(history.undoEdit());

        System.out.println("Lịch sửa sau khi hoàn tác");
        history.displayHistory();
    }
}

