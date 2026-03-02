import java.util.*;

public class Bai6 {

    static class Patient {
        String id, name, gender;
        int age;

        public Patient(String id, String name, int age, String gender) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.gender = gender;
        }
    }

    static class PatientWaitingQueue {
        Queue<Patient> waitingQueue = new LinkedList<>();
        int totalPatients = 0;

        void addPatient(Patient p) {
            waitingQueue.offer(p);
            totalPatients++;
        }

        Patient callNext() {
            if (waitingQueue.isEmpty()) return null;
            totalPatients--;
            return waitingQueue.poll();
        }
    }

    static class EditAction {
        String description, editedBy, editTime;

        public EditAction(String description, String editedBy, String editTime) {
            this.description = description;
            this.editedBy = editedBy;
            this.editTime = editTime;
        }
    }

    static class MedicalRecordHistory {
        Stack<EditAction> editStack = new Stack<>();
        String recordId;

        public MedicalRecordHistory(String recordId) {
            this.recordId = recordId;
        }

        void addEdit(EditAction e) {
            editStack.push(e);
        }

        EditAction undoEdit() {
            return editStack.isEmpty() ? null : editStack.pop();
        }
    }

    static class Ticket {
        int ticketNumber;
        String issuedTime;

        public Ticket(int ticketNumber, String issuedTime) {
            this.ticketNumber = ticketNumber;
            this.issuedTime = issuedTime;
        }
    }

    static class TicketSystem {
        Queue<Ticket> ticketQueue = new LinkedList<>();
        int currentNumber = 0;

        void issueTicket(String time) {
            ticketQueue.offer(new Ticket(++currentNumber, time));
        }

        Ticket callNext() {
            return ticketQueue.poll();
        }
    }

    static class InputAction {
        String fieldName, oldValue, newValue, actionTime;

        public InputAction(String fieldName, String oldValue, String newValue, String actionTime) {
            this.fieldName = fieldName;
            this.oldValue = oldValue;
            this.newValue = newValue;
            this.actionTime = actionTime;
        }
    }

    static class UndoManager {
        Stack<InputAction> undoStack = new Stack<>();
        int maxUndoSteps;

        public UndoManager(int maxUndoSteps) {
            this.maxUndoSteps = maxUndoSteps;
        }

        void addAction(InputAction a) {
            if (undoStack.size() == maxUndoSteps) {
                undoStack.remove(0);
            }
            undoStack.push(a);
        }

        InputAction undo() {
            return undoStack.isEmpty() ? null : undoStack.pop();
        }
    }
}