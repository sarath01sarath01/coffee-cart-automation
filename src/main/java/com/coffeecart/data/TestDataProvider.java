package com.coffeecart.data;

import org.testng.annotations.DataProvider;

import com.coffeecart.utils.ConfigReader;
import com.coffeecart.utils.ExcelReader;
import com.coffeecart.utils.LoggerUtil;

public class TestDataProvider {

    @DataProvider(name = "invalidCustomerData")
    public Object[][] getInvalidCustomerData() {
        return new Object[][] {
            {"", "test@example.com"},
            {"John Doe", ""},
            {"", ""},
            {"John", "invalid-email"},
            {"A", "test@example.com"}
        };
    }

    @DataProvider(name = "coffeeItems")
    public Object[][] getCoffeeItemsData() {
        LoggerUtil.info(TestDataProvider.class, "Providing coffee items test data");
        ExcelReader excelReader = new ExcelReader(ConfigReader.getProperty("testdata.path"));
        Object[][] data = excelReader.getTestData("CoffeeItems");
        excelReader.close();
        return data;
    }

}
