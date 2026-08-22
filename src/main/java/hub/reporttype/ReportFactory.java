package hub.reporttype;

public class ReportFactory {

    public static Report getReport(ReportType reportType) {
        return switch (reportType) {
            case PDF -> new PdfReport();
            case CSV -> new CsvReport();
        };
    }
}
