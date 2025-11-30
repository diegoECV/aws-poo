package vallegrande.edu.pe.service;

import vallegrande.edu.pe.model.Student;
import vallegrande.edu.pe.model.StudentDAO;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.TableModel;

// Librerías PDF
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

// Librerías Excel
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class StudentService {

    private StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAO();
    }

    public void crearStudent(Student student) {
        studentDAO.crearStudent(student);
    }

    public List<Student> ObtenerStudent() {
        return studentDAO.listarStudents();
    }

    public void actualizarStudent(Student student) {
        studentDAO.actualizarStudent(student);
    }

    public void eliminarStudent(int id) {
        studentDAO.eliminarStudent(id);
    }

    public void exportarPDF(JTable tabla) {
        String ruta = "Reportes/Reporte_Student.pdf";
        new File("Reportes").mkdirs();

        try (FileOutputStream archivo = new FileOutputStream(ruta)) {
            Document doc = new Document(PageSize.A4.rotate(), 36, 36, 54, 36);
            PdfWriter writer = PdfWriter.getInstance(doc, archivo);
            doc.open();

            // --- ENCABEZADO ---
            PdfPTable header = new PdfPTable(2);
            header.setWidthPercentage(100);
            header.setWidths(new int[] { 1, 3 });

            // Logo (opcional)
            try {
                Image logo = Image.getInstance("src/main/resources/logo.jpg"); // pon tu logo aquí
                logo.scaleToFit(80, 80);
                PdfPCell cellLogo = new PdfPCell(logo, false);
                cellLogo.setBorder(Rectangle.NO_BORDER);
                cellLogo.setHorizontalAlignment(Element.ALIGN_LEFT);
                header.addCell(cellLogo);
            } catch (Exception e) {
                PdfPCell empty = new PdfPCell(new Phrase(""));
                empty.setBorder(Rectangle.NO_BORDER);
                header.addCell(empty);
            }

            // Título
            PdfPCell cellTitle = new PdfPCell();
            Paragraph titulo = new Paragraph("REPORTE DE ESTUDIANTES\n",
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22, BaseColor.DARK_GRAY));
            titulo.setAlignment(Element.ALIGN_CENTER);
            Paragraph fecha = new Paragraph("Generado: " + new java.util.Date(),
                    FontFactory.getFont(FontFactory.HELVETICA, 11, BaseColor.GRAY));
            fecha.setAlignment(Element.ALIGN_CENTER);
            cellTitle.addElement(titulo);
            cellTitle.addElement(fecha);
            cellTitle.setBorder(Rectangle.NO_BORDER);
            header.addCell(cellTitle);

            doc.add(header);

            // Descripción breve del reporte
            Paragraph descripcion = new Paragraph(
                    "Este documento contiene el reporte actualizado de todos los estudiantes  registrados en el sistema. "
                            +
                            "Incluye información importante de cada estudiantes.",
                    FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.DARK_GRAY));
            descripcion.setSpacingBefore(8);
            descripcion.setSpacingAfter(10);
            doc.add(descripcion);

            // --- TABLA DE DATOS ---
            TableModel modelo = tabla.getModel();
            PdfPTable pdfTabla = new PdfPTable(modelo.getColumnCount());
            pdfTabla.setWidthPercentage(100);
            pdfTabla.setSpacingBefore(15);
            pdfTabla.setSpacingAfter(15);

            // Encabezados
            // Paleta profesional para PDF: navy header
            BaseColor headerColor = new BaseColor(10, 48, 87); // navy
            BaseColor rowAltColor = new BaseColor(245, 245, 245);
            for (int i = 0; i < modelo.getColumnCount(); i++) {
                PdfPCell celda = new PdfPCell(new Phrase(modelo.getColumnName(i),
                        FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE)));
                celda.setBackgroundColor(headerColor);
                celda.setHorizontalAlignment(Element.ALIGN_CENTER);
                celda.setPadding(8);
                pdfTabla.addCell(celda);
            }

            // Filas
            for (int i = 0; i < modelo.getRowCount(); i++) {
                for (int j = 0; j < modelo.getColumnCount(); j++) {
                    String valor = modelo.getValueAt(i, j) != null ? modelo.getValueAt(i, j).toString() : "";
                    PdfPCell celda = new PdfPCell(new Phrase(valor, FontFactory.getFont(FontFactory.HELVETICA, 11)));
                    celda.setHorizontalAlignment(Element.ALIGN_CENTER);
                    celda.setPadding(6);
                    if (i % 2 == 0)
                        celda.setBackgroundColor(rowAltColor);
                    pdfTabla.addCell(celda);
                }
            }

            Paragraph resumen = new Paragraph(
                    "Total de estudiantes: " + modelo.getRowCount(),
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.DARK_GRAY));
            resumen.setAlignment(Element.ALIGN_RIGHT);
            resumen.setSpacingBefore(6);
            doc.add(pdfTabla);
            doc.add(resumen);

            // --- PIE DE PÁGINA ---
            Paragraph footer = new Paragraph(
                    "Guarderia Wawalu © 2025  |  Generado por: Wawalu System",
                    FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 10, BaseColor.GRAY));
            footer.setAlignment(Element.ALIGN_RIGHT);
            doc.add(footer);

            doc.close();
            writer.close();

            JOptionPane.showMessageDialog(null, "✅ PDF profesional generado correctamente en la carpeta Reportes.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Error al generar PDF: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void exportarExcel(JTable tabla) {
        String ruta = "Reportes/Reporte_Estudiantes.xlsx";
        new File("Reportes").mkdirs();

        try (Workbook wb = new XSSFWorkbook(); FileOutputStream out = new FileOutputStream(ruta)) {
            Sheet hoja = wb.createSheet("Estudiante");
            TableModel modelo = tabla.getModel();

            // Estilos básicos
            CellStyle bold = wb.createCellStyle();
            // Qualify the POI Font type to avoid clash with com.itextpdf.text.Font
            org.apache.poi.ss.usermodel.Font fBold = wb.createFont();
            fBold.setBold(true);
            fBold.setFontHeightInPoints((short) 12);
            bold.setFont(fBold);

            // Título
            Row titulo = hoja.createRow(0);
            Cell tCell = titulo.createCell(0);
            tCell.setCellValue("REPORTE DE ESTUDIANTES");
            tCell.setCellStyle(bold);

            // Subtítulo / fecha
            Row sub = hoja.createRow(1);
            Cell sCell = sub.createCell(0);
            sCell.setCellValue("Generado: " + new java.util.Date());

            // Encabezados de la tabla (fila 3)
            Row cab = hoja.createRow(3);
            for (int i = 0; i < modelo.getColumnCount(); i++) {
                Cell c = cab.createCell(i);
                c.setCellValue(modelo.getColumnName(i));
                c.setCellStyle(bold);
            }

            // Filas de datos
            for (int i = 0; i < modelo.getRowCount(); i++) {
                Row fila = hoja.createRow(i + 4);
                for (int j = 0; j < modelo.getColumnCount(); j++) {
                    Object valor = modelo.getValueAt(i, j);
                    fila.createCell(j).setCellValue(valor != null ? valor.toString() : "");
                }
            }

            int total = modelo.getRowCount();
            Row resumen = hoja.createRow(modelo.getRowCount() + 6);
            Cell rCell = resumen.createCell(0);
            rCell.setCellValue("Total de estudiantes: " + total);
            rCell.setCellStyle(bold);

            for (int i = 0; i < modelo.getColumnCount(); i++)
                hoja.autoSizeColumn(i);
            wb.write(out);
            JOptionPane.showMessageDialog(null, "Excel generado correctamente.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, " Error Excel: " + e.getMessage());
        }
    }

    public void exportarCSV(JTable tabla) {
        String ruta = "Reportes/Reporte_Student.csv";
        new File("Reportes").mkdirs();
        try (java.io.FileWriter fw = new java.io.FileWriter(ruta)) {
            TableModel modelo = tabla.getModel();
            // Header
            for (int i = 0; i < modelo.getColumnCount(); i++) {
                fw.append(modelo.getColumnName(i));
                if (i < modelo.getColumnCount() - 1)
                    fw.append(',');
            }
            fw.append('\n');

            // Rows
            for (int r = 0; r < modelo.getRowCount(); r++) {
                for (int c = 0; c < modelo.getColumnCount(); c++) {
                    Object val = modelo.getValueAt(r, c);
                    String cell = val != null ? val.toString().replaceAll("\n", " ").replaceAll(",", " ") : "";
                    fw.append(cell);
                    if (c < modelo.getColumnCount() - 1)
                        fw.append(',');
                }
                fw.append('\n');
            }
            fw.flush();
            JOptionPane.showMessageDialog(null, "CSV generado correctamente en Reportes/Reporte_Student.csv");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, " Error CSV: " + e.getMessage());
        }
    }

}
