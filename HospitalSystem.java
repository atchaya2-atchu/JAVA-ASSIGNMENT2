package assignment;
import java.util.*;
//Base class
class Person {
  int id;
  String name;

  public Person(int id, String name) {
      this.id = id;
      this.name = name;
  }
}

//Patient class
class Patient extends Person {
  int age;
  String gender;

  public Patient(int id, String name, int age, String gender) {
      super(id, name);
      this.age = age;
      this.gender = gender;
  }

  public String toString() {
      return "Patient[ID=" + id + ", Name=" + name + ", Age=" + age + ", Gender=" + gender + "]";
  }
}

//Doctor class
class Doctor extends Person {
  String speciality;
  String availability;

  public Doctor(int id, String name, String speciality, String availability) {
      super(id, name);
      this.speciality = speciality;
      this.availability = availability;
  }

  public String toString() {
      return "Doctor[ID=" + id + ", Name=" + name + ", Speciality=" + speciality + ", Availability=" + availability + "]";
  }
}

//Appointment class
class Appointment {
  int id;
  Patient patient;
  Doctor doctor;
  String date;
  String time;
  String status;

  public Appointment(int id, Patient patient, Doctor doctor, String date, String time) {
      this.id = id;
      this.patient = patient;
      this.doctor = doctor;
      this.date = date;
      this.time = time;
      this.status = "Scheduled";
  }

  public String toString() {
      return "Appointment[ID=" + id + ", Patient=" + patient.name + ", Doctor=" + doctor.name +
              ", Date=" + date + ", Time=" + time + ", Status=" + status + "]";
  }
}

//Consultation class
class Consultation {
  int id;
  Appointment appointment;
  String notes;

  public Consultation(int id, Appointment appointment, String notes) {
      this.id = id;
      this.appointment = appointment;
      this.notes = notes;
  }

  public String toString() {
      return "Consultation[ID=" + id + ", AppointmentID=" + appointment.id + ", Notes=" + notes + "]";
  }
}

//Prescription class
class Prescription {
  int id;
  Consultation consultation;
  List<String> items;

  public Prescription(int id, Consultation consultation, List<String> items) {
      this.id = id;
      this.consultation = consultation;
      this.items = items;
  }

  public String toString() {
      return "Prescription[ID=" + id + ", Items=" + items + "]";
  }
}

//Invoice class
class Invoice {
  int id;
  Consultation consultation;
  double consultationFee;
  double tax;
  double totalAmount;
  String status;

  public Invoice(int id, Consultation consultation, double consultationFee, double tax) {
      this.id = id;
      this.consultation = consultation;
      this.consultationFee = consultationFee;
      this.tax = tax;
      this.totalAmount = consultationFee + tax;
      this.status = "Pending";
  }

  public String toString() {
      return "Invoice[ID=" + id + ", Total=" + totalAmount + ", Status=" + status + "]";
  }
}

//Payment class
class Payment {
  int id;
  Invoice invoice;
  double amount;
  String date;

  public Payment(int id, Invoice invoice, double amount, String date) {
      this.id = id;
      this.invoice = invoice;
      this.amount = amount;
      this.date = date;
      this.invoice.status = "Paid";
  }

  public String toString() {
      return "Payment[ID=" + id + ", Amount=" + amount + ", Date=" + date + "]";
  }
}

//Main System
public class HospitalSystem {
  static Scanner sc = new Scanner(System.in);
  static List<Patient> patients = new ArrayList<>();
  static List<Doctor> doctors = new ArrayList<>();
  static List<Appointment> appointments = new ArrayList<>();
  static List<Consultation> consultations = new ArrayList<>();
  static List<Invoice> invoices = new ArrayList<>();
  static List<Payment> payments = new ArrayList<>();

  // ✅ Correct main method
  public static void main(String[] args) {
      int choice;
      do {
          System.out.println("\n--- Hospital Management System ---");
          System.out.println("1. Add Patient");
          System.out.println("2. Add Doctor");
          System.out.println("3. Schedule Appointment");
          System.out.println("4. Record Consultation");
          System.out.println("5. Generate Invoice");
          System.out.println("6. Record Payment");
          System.out.println("7. List Appointments");
          System.out.println("8. Exit");
          System.out.print("Enter choice: ");
          choice = sc.nextInt();

          switch(choice) {
              case 1: addPatient(); break;
              case 2: addDoctor(); break;
              case 3: scheduleAppointment(); break;
              case 4: recordConsultation(); break;
              case 5: generateInvoice(); break;
              case 6: recordPayment(); break;
              case 7: listAppointments(); break;
          }
      } while(choice != 8);
  }

  static void addPatient() {
      System.out.print("Enter Patient ID: ");
      int id = sc.nextInt();
      System.out.print("Enter Name: ");
      String name = sc.next();
      System.out.print("Enter Age: ");
      int age = sc.nextInt();
      System.out.print("Enter Gender: ");
      String gender = sc.next();
      patients.add(new Patient(id, name, age, gender));
      System.out.println("Patient added!");
  }

  static void addDoctor() {
      System.out.print("Enter Doctor ID: ");
      int id = sc.nextInt();
      System.out.print("Enter Name: ");
      String name = sc.next();
      System.out.print("Enter Speciality: ");
      String speciality = sc.next();
      System.out.print("Enter Availability: ");
      String availability = sc.next();
      doctors.add(new Doctor(id, name, speciality, availability));
      System.out.println("Doctor added!");
  }

  static void scheduleAppointment() {
      System.out.print("Enter Appointment ID: ");
      int id = sc.nextInt();
      System.out.print("Enter Patient ID: ");
      int pid = sc.nextInt();
      System.out.print("Enter Doctor ID: ");
      int did = sc.nextInt();
      System.out.print("Enter Date: ");
      String date = sc.next();
      System.out.print("Enter Time: ");
      String time = sc.next();

      Patient p = patients.stream().filter(pt -> pt.id == pid).findFirst().orElse(null);
      Doctor d = doctors.stream().filter(doc -> doc.id == did).findFirst().orElse(null);

      if(p != null && d != null) {
          appointments.add(new Appointment(id, p, d, date, time));
          System.out.println("Appointment Scheduled!");
      } else {
          System.out.println("Invalid Patient or Doctor ID.");
      }
  }

  static void recordConsultation() {
      System.out.print("Enter Consultation ID: ");
      int id = sc.nextInt();
      System.out.print("Enter Appointment ID: ");
      int aid = sc.nextInt();
      sc.nextLine(); // clear buffer
      System.out.print("Enter Notes: ");
      String notes = sc.nextLine();

      Appointment appt = appointments.stream().filter(a -> a.id == aid).findFirst().orElse(null);
      if(appt != null) {
          consultations.add(new Consultation(id, appt, notes));
          appt.status = "Completed";
          System.out.println("Consultation recorded!");
      } else {
          System.out.println("Invalid Appointment ID.");
      }
  }

  static void generateInvoice() {
      System.out.print("Enter Invoice ID: ");
      int id = sc.nextInt();
      System.out.print("Enter Consultation ID: ");
      int cid = sc.nextInt();
      System.out.print("Enter Fee: ");
      double fee = sc.nextDouble();
      System.out.print("Enter Tax: ");
      double tax = sc.nextDouble();

      Consultation c = consultations.stream().filter(con -> con.id == cid).findFirst().orElse(null);
      if(c != null) {
          invoices.add(new Invoice(id, c, fee, tax));
          System.out.println("Invoice generated!");
      } else {
          System.out.println("Invalid Consultation ID.");
      }
  }

  static void recordPayment() {
      System.out.print("Enter Payment ID: ");
      int id = sc.nextInt();
      System.out.print("Enter Invoice ID: ");
      int iid = sc.nextInt();
      System.out.print("Enter Amount: ");
      double amount = sc.nextDouble();
      System.out.print("Enter Date: ");
      String date = sc.next();

      Invoice inv = invoices.stream().filter(i -> i.id == iid).findFirst().orElse(null);
      if(inv != null) {
          payments.add(new Payment(id, inv, amount, date));
          System.out.println("Payment recorded!");
      } else {
          System.out.println("Invalid Invoice ID.");
      }
  }

  static void listAppointments() {
      if(appointments.isEmpty()) {
          System.out.println("No appointments found.");
      } else {
          for(Appointment a : appointments) {
              System.out.println(a);
          }
      }
  }
}
