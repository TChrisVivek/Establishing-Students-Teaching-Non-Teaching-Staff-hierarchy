// AttendanceRecord.java
public class AttendanceRecord {
    private int studentId;
    private String date;
    private String status;

    public AttendanceRecord(int studentId, String date, String status) {
        this.studentId = studentId;
        this.date = date;
        this.status = status;
    }

    public void displayRecord() {
        System.out.println("Attendance Record -> Student ID: " + studentId + ", Date: " + date + ", Status: " + status);
    }
}