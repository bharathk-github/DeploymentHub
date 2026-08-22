package hub.reporttype;

public class CsvReport implements Report {
    @Override
    public void extractReport() {
        System.out.println("Extracting CSV report");
    }
}
