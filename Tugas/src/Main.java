public class Main {
    public static void main(String[] args) {

        Doctor doctor = new Doctor(
                "Dr. M Rizki Ruswan",
                "Bandung",
                "08123456789",
                "Penyakit Dalam"
        );

        Patient patient = new Patient(
                "Haikal Harahap",
                "Cimahi",
                "08987654321",
                "P001"
        );

        Appointment appointment = new Appointment(
                1,
                "17 Mei 2026",
                "Demam",
                "Selesai",
                doctor,
                patient
        );

        Medicine medicine1 = new Medicine("Paracetamol", "3x1");
        Medicine medicine2 = new Medicine("Vitamin C", "1x1");

        Prescription prescription = new Prescription(101);
        prescription.addMedicine(medicine1);
        prescription.addMedicine(medicine2);

        Payment payment = new Payment(
                201,
                "17 Mei 2026",
                250000,
                "Lunas"
        );

        PaymentDetail detail1 = new PaymentDetail("Biaya Dokter", 150000);
        PaymentDetail detail2 = new PaymentDetail("Biaya Obat", 100000);

        payment.addPaymentDetail(detail1);
        payment.addPaymentDetail(detail2);

        PaymentService service = new PaymentService();

        doctor.getInfo();
        doctor.diagnose();
        doctor.createPrescription();

        patient.makeAppointment();

        appointment.checkStatus();

        medicine1.showMedicine();
        medicine2.showMedicine();

        detail1.showDetail();
        detail2.showDetail();

        service.processPayment(payment);
    }
}