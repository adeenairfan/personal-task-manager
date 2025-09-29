package com.taskmanager.personal_task_manager.util;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.LocalDateTime;

public class DateValidatorTest {

    @DataProvider(name = "validDates")
    public Object[][] provideValidDates() {
        return new Object[][] {
                {"2025-12-31"},
                {"2025/12/31"},
                {"31-12-2025"}
        };
    }

    @Test(dataProvider = "validDates")
    public void testParseValidDates(String dateStr) {
        LocalDateTime result = DateValidator.parseDate(dateStr);
        Assert.assertNotNull(result);
    }

    @Test(expectedExceptions = Exception.class)
    public void testInvalidDateFormat() {
        DateValidator.parseDate("12-2025-99");
    }

    @Test
    public void testFutureDateValidation() {
        LocalDateTime futureDate = LocalDateTime.now().plusDays(1);
        Assert.assertTrue(DateValidator.isValidFutureDate(futureDate));
    }

    @Test
    public void testPastDateValidation() {
        LocalDateTime pastDate = LocalDateTime.now().minusDays(1);
        Assert.assertFalse(DateValidator.isValidFutureDate(pastDate));
    }
}
