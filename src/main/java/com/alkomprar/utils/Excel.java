package com.alkomprar.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Excel {

    private Workbook workbook;
    private Sheet sheet;

    /**
     * Constructor que carga el archivo Excel
     * @param filePath Ruta del archivo Excel
     * @param sheetName Nombre de la hoja (opcional)
     */
    public Excel(String filePath, String sheetName) {
        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);

            if (filePath.endsWith(".xlsx")) {
                workbook = new XSSFWorkbook(fileInputStream);
            } else if (filePath.endsWith(".xls")) {
                workbook = new HSSFWorkbook(fileInputStream);
            } else {
                throw new IllegalArgumentException("Formato de archivo no soportado. Use .xlsx o .xls");
            }

            if (sheetName != null) {
                sheet = workbook.getSheet(sheetName);
            } else {
                sheet = workbook.getSheetAt(0);
            }

            if (sheet == null) {
                throw new IllegalArgumentException("Hoja no encontrada: " + sheetName);
            }

        } catch (IOException e) {
            throw new RuntimeException("Error al leer el archivo Excel: " + e.getMessage(), e);
        }
    }

    /**
     * Constructor simplificado - usa primera hoja
     * @param filePath Ruta del archivo Excel
     */
    public Excel(String filePath) {
        this(filePath, null);
    }

    /**
     * Obtiene el número total de filas
     * @return Número de filas con datos
     */
    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    /**
     * Obtiene el número total de columnas
     * @return Número de columnas
     */
    public int getColumnCount() {
        if (getRowCount() == 0) return 0;
        return sheet.getRow(0).getPhysicalNumberOfCells();
    }

    /**
     * Obtiene el valor de una celda como String
     * @param row Fila (0-based)
     * @param col Columna (0-based)
     * @return Valor de la celda como String
     */
    public String getCellData(int row, int col) {
        if (row >= getRowCount() || col >= getColumnCount()) {
            throw new IllegalArgumentException("Fila o columna fuera de rango");
        }

        Row excelRow = sheet.getRow(row);
        if (excelRow == null) return "";

        Cell cell = excelRow.getCell(col);
        if (cell == null) return "";

        return getCellValueAsString(cell);
    }

    /**
     * Obtiene datos de una fila específica
     * @param rowNum Número de fila (0-based)
     * @return Lista de valores de la fila
     */
    public List<String> getRowData(int rowNum) {
        List<String> rowData = new ArrayList<>();
        Row row = sheet.getRow(rowNum);

        if (row != null) {
            for (Cell cell : row) {
                rowData.add(getCellValueAsString(cell));
            }
        }

        return rowData;
    }

    /**
     * Obtiene todos los datos del Excel como lista de filas
     * @return Lista de todas las filas
     */
    public List<List<String>> getAllData() {
        List<List<String>> allData = new ArrayList<>();

        for (Row row : sheet) {
            List<String> rowData = new ArrayList<>();
            for (Cell cell : row) {
                rowData.add(getCellValueAsString(cell));
            }
            allData.add(rowData);
        }

        return allData;
    }

    /**
     * Obtiene datos como mapa (primera fila como encabezados)
     * @return Lista de mapas con datos
     */
    public List<Map<String, String>> getDataAsMap() {
        List<Map<String, String>> data = new ArrayList<>();

        if (getRowCount() < 2) return data;

        // Obtener encabezados
        Row headerRow = sheet.getRow(0);
        List<String> headers = new ArrayList<>();
        for (Cell cell : headerRow) {
            headers.add(getCellValueAsString(cell));
        }

        // Obtener datos
        for (int i = 1; i < getRowCount(); i++) {
            Row dataRow = sheet.getRow(i);
            if (dataRow != null) {
                Map<String, String> rowMap = new HashMap<>();
                for (int j = 0; j < headers.size(); j++) {
                    String value = "";
                    if (j < dataRow.getPhysicalNumberOfCells()) {
                        Cell cell = dataRow.getCell(j);
                        if (cell != null) {
                            value = getCellValueAsString(cell);
                        }
                    }
                    rowMap.put(headers.get(j), value);
                }
                data.add(rowMap);
            }
        }

        return data;
    }

    /**
     * Convierte el valor de una celda a String
     * @param cell Celda a convertir
     * @return Valor como String
     */
    private String getCellValueAsString(Cell cell) {
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    // Remover .0 de números enteros
                    double num = cell.getNumericCellValue();
                    if (num == (int) num) {
                        return String.valueOf((int) num);
                    } else {
                        return String.valueOf(num);
                    }
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
                return "";
            default:
                return "";
        }
    }

    /**
     * Obtiene los nombres de todas las hojas
     * @return Lista de nombres de hojas
     */
    public List<String> getSheetNames() {
        List<String> sheetNames = new ArrayList<>();
        int numberOfSheets = workbook.getNumberOfSheets();

        for (int i = 0; i < numberOfSheets; i++) {
            sheetNames.add(workbook.getSheetName(i));
        }

        return sheetNames;
    }

    /**
     * Cambia a una hoja específica
     * @param sheetName Nombre de la hoja
     */
    public void switchToSheet(String sheetName) {
        sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            throw new IllegalArgumentException("Hoja no encontrada: " + sheetName);
        }
    }

    /**
     * Cierra el workbook y libera recursos
     */
    public void close() {
        try {
            if (workbook != null) {
                workbook.close();
            }
        } catch (IOException e) {
            System.err.println("Error al cerrar el workbook: " + e.getMessage());
        }
    }
}
