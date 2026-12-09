package com.orangehrm.utils;

import org.testng.annotations.DataProvider;

/** DataProviders that read the JSON test data file. */
public final class TestDataProvider {

    @DataProvider(name = "validLoginData")
    public static Object[][] validLoginData() {
        return JsonDataReader.asDataProvider("validLogin");
    }

    @DataProvider(name = "invalidLoginData")
    public static Object[][] invalidLoginData() {
        return JsonDataReader.asDataProvider("invalidLogin");
    }

    @DataProvider(name = "emptyLoginData")
    public static Object[][] emptyLoginData() {
        return JsonDataReader.asDataProvider("emptyLogin");
    }

    @DataProvider(name = "existingEmployeeData")
    public static Object[][] existingEmployeeData() {
        return JsonDataReader.asDataProvider("existingEmployee");
    }

    @DataProvider(name = "nonExistingEmployeeData")
    public static Object[][] nonExistingEmployeeData() {
        return JsonDataReader.asDataProvider("nonExistingEmployee");
    }

    @DataProvider(name = "newEmployeeData")
    public static Object[][] newEmployeeData() {
        return JsonDataReader.asDataProvider("newEmployee");
    }

    @DataProvider(name = "sidebarMenuData")
    public static Object[][] sidebarMenuData() {
        return JsonDataReader.asDataProvider("sidebarMenu");
    }
}
