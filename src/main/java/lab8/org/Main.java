package lab8.org;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        genereazaFisierCuMedie("laborator8_input.xlsx", "laborator8_output2.xlsx");
        genereazaFisierCuFormula("laborator8_input.xlsx", "laborator8_output3.xlsx");
    }

    public static void genereazaFisierCuMedie(String numeFisierInput, String numeFisierOutput) {
        try (FileInputStream fis = new FileInputStream(new File(numeFisierInput));
             Workbook workbookInput = new XSSFWorkbook(fis);
             Workbook workbookOutput = new XSSFWorkbook()) {

            Sheet sheetInput = workbookInput.getSheetAt(0);
            Sheet sheetOutput = workbookOutput.createSheet("Medie");

            for (int i = 0; i <= sheetInput.getLastRowNum(); i++) {
                Row rowInput = sheetInput.getRow(i);
                Row rowOutput = sheetOutput.createRow(i);

                if (rowInput != null) {
                    int lastCellNum = rowInput.getLastCellNum();

                    for (int j = 0; j < lastCellNum; j++) {
                        Cell cellInput = rowInput.getCell(j);
                        Cell cellOutput = rowOutput.createCell(j);

                        if (cellInput != null) {
                            copyCellValue(cellInput, cellOutput);
                        }
                    }

                    if (lastCellNum >= 3) {
                        double suma = 0;
                        int count = 0;

                        for (int k = lastCellNum - 3; k < lastCellNum; k++) {
                            Cell c = rowInput.getCell(k);
                            if (c != null && c.getCellType() == CellType.NUMERIC) {
                                suma += c.getNumericCellValue();
                                count++;
                            }
                        }

                        Cell cellMedie = rowOutput.createCell(lastCellNum);
                        if (count > 0) {
                            cellMedie.setCellValue(suma / count);
                        } else {
                            cellMedie.setCellValue(0);
                        }
                    }
                }
            }

            try (FileOutputStream fos = new FileOutputStream(numeFisierOutput)) {
                workbookOutput.write(fos);
                System.out.println("Fișierul " + numeFisierOutput + " a fost generat cu succes!");
            }

        } catch (IOException e) {
            System.err.println("Eroare: " + e.getMessage());
        }
    }

    public static void genereazaFisierCuFormula(String numeFisierInput, String numeFisierOutput) {
        try (FileInputStream fis = new FileInputStream(new File(numeFisierInput));
             Workbook workbookInput = new XSSFWorkbook(fis);
             Workbook workbookOutput = new XSSFWorkbook()) {

            Sheet sheetInput = workbookInput.getSheetAt(0);
            Sheet sheetOutput = workbookOutput.createSheet("Medie Formula");

            for (int i = 0; i <= sheetInput.getLastRowNum(); i++) {
                Row rowInput = sheetInput.getRow(i);
                Row rowOutput = sheetOutput.createRow(i);

                if (rowInput != null) {
                    int lastCellNum = rowInput.getLastCellNum();

                    for (int j = 0; j < lastCellNum; j++) {
                        Cell cellInput = rowInput.getCell(j);
                        Cell cellOutput = rowOutput.createCell(j);
                        if (cellInput != null) {
                            copyCellValue(cellInput, cellOutput);
                        }
                    }

                    Cell cellFormula = rowOutput.createCell(lastCellNum);
                    int excelRowNum = i + 1;
                    cellFormula.setCellFormula("AVERAGE(D" + excelRowNum + ":F" + excelRowNum + ")");
                }
            }

            try (FileOutputStream fos = new FileOutputStream(numeFisierOutput)) {
                workbookOutput.write(fos);
                System.out.println("Fisierul " + numeFisierOutput + " a fost generat cu succes!");
            }

        } catch (IOException e) {
            System.err.println("Eroare: " + e.getMessage());
        }
    }

    private static void copyCellValue(Cell source, Cell target) {
        switch (source.getCellType()) {
            case STRING:
                target.setCellValue(source.getStringCellValue());
                break;
            case NUMERIC:
                target.setCellValue(source.getNumericCellValue());
                break;
            case BOOLEAN:
                target.setCellValue(source.getBooleanCellValue());
                break;
            case FORMULA:
                target.setCellFormula(source.getCellFormula());
                break;
            default:
                break;
        }
    }
}