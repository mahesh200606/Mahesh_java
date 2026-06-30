public class HospitalPatientUpdate {
    static class Patient {
        String name,diagnosis;
        Patient(String n,String d) {
            name=n;
            diagnosis=d;
        }
    }
    static class Hospital {
        void updateDiagnosis(Patient p,String d) {
            p.diagnosis=d;
        }
        void display(Patient p) {
            System.out.println(p.name+": "+p.diagnosis);
        }
    }
    public static void main(String[] args) {
        Hospital h=new Hospital();
        Patient p=new Patient("Asha","Fever");
        h.updateDiagnosis(p,"Viral fever");
        h.display(p);
    }
}
