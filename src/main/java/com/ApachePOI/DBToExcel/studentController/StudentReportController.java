package com.ApachePOI.DBToExcel.studentController;


import com.ApachePOI.DBToExcel.service.StudentService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class StudentReportController {
    @Autowired
    private StudentService studentService;

    //method will download the excel file for us
    @GetMapping("/excel")
    void generateExcelReport(HttpServletResponse response) throws IOException {
        response.setContentType("application/octet-stream"); //for excel file
//set the response header
        String headerKey = "Content-Disposition";
        String headerValue ="attachment;filename=report.xls";//for excel file as an attachment

        response.setHeader(headerKey,headerValue);
        studentService.generateExcel(response);
    }

}
