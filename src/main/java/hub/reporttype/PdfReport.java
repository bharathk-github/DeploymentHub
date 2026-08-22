package hub.reporttype;

public class PdfReport implements Report {
    @Override
    public void extractReport() {
        System.out.println("Extracting PDF report");
    }
}
