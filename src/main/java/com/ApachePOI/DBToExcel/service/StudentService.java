package com.ApachePOI.DBToExcel.service;

import com.ApachePOI.DBToExcel.Entity.Student;
import com.ApachePOI.DBToExcel.Repository.StudentRepository;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public void generateExcel(HttpServletResponse response) throws IOException {
        // The excel file should be sent as response through this method to the client which could be downloaded
        List<Student> students = studentRepository.findAll(); // get all data from the db
        //first of all we need to create a workbook
        //second we need to create a Sheet in the workbook
        //Third we need to create a row in the sheet
        // Fourth we need to create a cell in the row
        //Fifth we need to set data into cell

        HSSFWorkbook workbook = new HSSFWorkbook();//workbook created
        HSSFSheet sheet = workbook.createSheet("students info");//sheet created

        HSSFRow headerRow = sheet.createRow(0);//first row(header-row having column names) is created at 0 index
        headerRow.createCell(0).setCellValue("id");
        headerRow.createCell(1).setCellValue("name");
        headerRow.createCell(2).setCellValue("age");

        int dataRowIndex = 1; //it starts from 1st index bcoz 0 index taken by header row

        for(Student stu : students){ // create remaining rows and fetch the data
            HSSFRow dataRow = sheet.createRow(dataRowIndex);
            dataRow.createCell(0).setCellValue(stu.getId());
            dataRow.createCell(1).setCellValue(stu.getName());
            dataRow.createCell(2).setCellValue(stu.getAge());
            dataRowIndex++;
        }

        //store the data into excel file
        ServletOutputStream ops = response.getOutputStream();//creating output stream object from the response
        workbook.write(ops); //writing workbook data into output stream
        workbook.close();
        ops.close();

    }
}
