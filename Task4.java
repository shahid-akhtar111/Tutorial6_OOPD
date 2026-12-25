package Workshop5;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Report r = new Report();
	     PDFExporter pdf = new PDFExporter();
	     ExcelExporter excel = new ExcelExporter();

	     r.generateReport();
	     pdf.exportToPDF();
	     excel.exportToExcel();

	}

}

class Report {
    public void generateReport() {
        System.out.println("Generating Report");
    }
}

class PDFExporter {
    public void exportToPDF() {
        System.out.println("Exporting to PDF");
    }
}

class ExcelExporter {
    public void exportToExcel() {
        System.out.println("Exporting to Excel");
    }
}
