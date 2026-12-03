package problems;

class Appointment {
    String patientName;
    String doctor;
    String timeSlot;

    Appointment(String patientName, String doctor, String timeSlot) {
        this.patientName = patientName;
        this.doctor = doctor;
        this.timeSlot = timeSlot;
    }

    Appointment(String patientName) {
        this(patientName, "General Physician", "Next available");
    }

    Appointment(String patientName, String doctor) {
        this(patientName, doctor, "Next available");
    }

    public void reschedule(String newSlot) {
        this.timeSlot = newSlot;
    }

    public void reschedule(String newSlot, String newDoctor) {
        this.timeSlot = newSlot;
        this.doctor = newDoctor;
    }

    public void printTicket() {
        System.out.println(
                "Patient: " + patientName +
                        " | Doctor: " + doctor +
                        " | Slot: " + timeSlot);
    }
}

public class Problem4 {

    public static void main(String[] args) {

        Appointment a1 = new Appointment("Karim");
        Appointment a2 = new Appointment("Rahim", "Dr. Hasan");
        Appointment a3 = new Appointment("Sara", "Dr. Hasan", "10:30 AM");

        a1.reschedule("02:00 PM");
        a3.reschedule("04:00 PM", "Dr. Hasan");

        a1.printTicket();
        a2.printTicket();
        a3.printTicket();
    }
}
