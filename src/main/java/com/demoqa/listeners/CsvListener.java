package com.demoqa.listeners;

import org.testng.TestListenerAdapter;
import org.testng.ITestResult;
import java.io.FileWriter;
import java.io.IOException;

public class CsvListener extends TestListenerAdapter {
    private FileWriter writer;

    // Вызывается один раз в начале запуска всех тестов
    @Override
    public void onStart(org.testng.ITestContext context) {
        try {
            writer = new FileWriter("src/test/resources/auto-test-file.csv");
            writer.append("Test case name;Status\n"); // заголовки колонок
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Тест прошёл успешно
    @Override
    public void onTestSuccess(ITestResult result) {
        writeResult(result.getName(), "Passed");
    }

    // Тест упал
    @Override
    public void onTestFailure(ITestResult result) {
        writeResult(result.getName(), "Failed");
    }

    // Метод записи одной строки в CSV
    private void writeResult(String testName, String status) {
        try {
            writer.append(testName).append(";").append(status).append("\n");
            writer.flush(); // сразу записываем данные в файл
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
