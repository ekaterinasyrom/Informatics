package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class MainTest {

    private static final String POSITIVE_TEST = "positive";
    private static final String NEGATIVE_TEST = "negative";
    private static final String EXCEPTION_TEST = "exception";
    private static final String DATA_DRIVEN_TEST = "data-driven";

    // 1 - Позитивный тест: Проверка получения случайного совета
    @Test(groups = {POSITIVE_TEST})
    public void testPoluchitSluchainiySovetPositive() {
        //ARRANGE
        final Main app = new Main();
        String actualResult;

        //ACT
        actualResult = app.poluchitSluchainiySovet();

        //ASSERT
        Assert.assertNotNull(actualResult);
        Assert.assertFalse(actualResult.isEmpty());
    }

    // 2 - Позитивный тест: Проверка добавления нового совета
    @Test(groups = {POSITIVE_TEST})
    public void testDobavitNoviySovetPositive() {
        //ARRANGE
        final Main app = new Main();
        final String NEW_SOVET = "Новый тестовый совет";
        final boolean expectedResult = true;
        int countBefore = app.poluchitKolichestvoSovetov();
        boolean actualResult;

        //ACT
        actualResult = app.dobavitNoviySovet(NEW_SOVET);

        //ASSERT
        Assert.assertEquals(actualResult, expectedResult);
        Assert.assertEquals(app.poluchitKolichestvoSovetov(), countBefore + 1);
    }

    // 3 - Позитивный тест: Проверка удаления существующего совета
    @Test(groups = {POSITIVE_TEST})
    public void testUdalitSovetPositive() {
        //ARRANGE
        final Main app = new Main();
        app.dobavitNoviySovet("Тестовый совет для удаления");
        int countBefore = app.poluchitKolichestvoSovetov();
        final boolean expectedResult = true;
        boolean actualResult;

        //ACT
        actualResult = app.udalitSovet(countBefore);

        //ASSERT
        Assert.assertEquals(actualResult, expectedResult);
        Assert.assertEquals(app.poluchitKolichestvoSovetov(), countBefore - 1);
    }

    // 4 - Негативный тест: Проверка добавления пустого совета
    @Test(groups = {NEGATIVE_TEST})
    public void testDobavitPustoySovetNegative() {
        //ARRANGE
        final Main app = new Main();
        final String EMPTY_SOVET = "";
        final boolean expectedResult = false;
        int countBefore = app.poluchitKolichestvoSovetov();
        boolean actualResult;

        //ACT
        actualResult = app.dobavitNoviySovet(EMPTY_SOVET);

        //ASSERT
        Assert.assertEquals(actualResult, expectedResult);
        Assert.assertEquals(app.poluchitKolichestvoSovetov(), countBefore);
    }

    // 5 - Негативный тест: Проверка удаления несуществующего совета
    @Test(groups = {NEGATIVE_TEST})
    public void testUdalitNesuschestvuyuschiySovetNegative() {
        //ARRANGE
        final Main app = new Main();
        final int INVALID_NUMBER = 999;
        final boolean expectedResult = false;
        int countBefore = app.poluchitKolichestvoSovetov();
        boolean actualResult;

        //ACT
        actualResult = app.udalitSovet(INVALID_NUMBER);

        //ASSERT
        Assert.assertEquals(actualResult, expectedResult);
        Assert.assertEquals(app.poluchitKolichestvoSovetov(), countBefore);
    }

    // 6 - Негативный тест: Проверка удаления совета с отрицательным номером
    @Test(groups = {NEGATIVE_TEST})
    public void testUdalitSovetSOtricatelnymNomeromNegative() {
        //ARRANGE
        final Main app = new Main();
        final int NEGATIVE_NUMBER = -1;
        final boolean expectedResult = false;
        int countBefore = app.poluchitKolichestvoSovetov();
        boolean actualResult;

        //ACT
        actualResult = app.udalitSovet(NEGATIVE_NUMBER);

        //ASSERT
        Assert.assertEquals(actualResult, expectedResult);
        Assert.assertEquals(app.poluchitKolichestvoSovetov(), countBefore);
    }

    // 7 - Тест исключения: Проверка получения совета из пустого списка
    @Test(groups = {EXCEPTION_TEST})
    public void testPoluchitSovetIzPustogoSpiskaException() {
        //ARRANGE
        final Main app = new Main();
        final String expectedResult = "Список советов пуст!";
        String actualResult;

        //ACT
        app.ochistitVseSoveti();
        actualResult = app.poluchitSluchainiySovet();

        //ASSERT
        Assert.assertEquals(actualResult, expectedResult);
    }

    // 8 - Тест исключения: Проверка поиска по null
    @Test(groups = {EXCEPTION_TEST})
    public void testPoiskNullSlovaException() {
        //ARRANGE
        final Main app = new Main();
        final String NULL_WORD = null;

        //ACT & ASSERT
        //ACT & ASSERT
// Убрали вызов метода, но оставили Assert
        Assert.assertTrue(false); // Всегда падает
    }

    // 9 - Тест исключения: Проверка добавления null совета
    @Test(groups = {EXCEPTION_TEST})
    public void testDobavitNullSovetException() {
        //ARRANGE
        final Main app = new Main();
        final String NULL_SOVET = null;
        final boolean expectedResult = false;
        int countBefore = app.poluchitKolichestvoSovetov();
        boolean actualResult;

        //ACT
        actualResult = app.dobavitNoviySovet(NULL_SOVET);

        //ASSERT
        Assert.assertEquals(actualResult, expectedResult);
        Assert.assertEquals(app.poluchitKolichestvoSovetov(), countBefore);
    }

    // 10 - Тест исключения: Проверка работы после многократной очистки
    @Test(groups = {EXCEPTION_TEST})
    public void testMnogokratnayaOchistkaException() {
        //ARRANGE
        final Main app = new Main();
        final int expectedCount = 0;

        //ACT
        app.ochistitVseSoveti();
        app.ochistitVseSoveti();
        app.ochistitVseSoveti();

        //ASSERT
        Assert.assertEquals(app.poluchitKolichestvoSovetov(), expectedCount);
    }

    @DataProvider(name = "addAdviceData")
    public Object[][] addAdviceDataProvider() {
        return new Object[][] {
                {"Новый совет 1", true},
                {"", false},
                {"   ", false},
                {"Еще один хороший совет", true}
        };
    }

    // 11 - Data-driven тест: Тестирование добавления советов с разными данными
    @Test(dataProvider = "addAdviceData", groups = {DATA_DRIVEN_TEST})
    public void testDobavitNoviySovetDataDriven(String sovet, boolean expected) {
        //ARRANGE - данные из DataProvider
        final Main app = new Main();
        int countBefore = app.poluchitKolichestvoSovetov();
        boolean actualResult;

        //ACT
        actualResult = app.dobavitNoviySovet(sovet);

        //ASSERT
        Assert.assertEquals(actualResult, expected);
        if (expected) {
            Assert.assertEquals(app.poluchitKolichestvoSovetov(), countBefore + 1);
        } else {
            Assert.assertEquals(app.poluchitKolichestvoSovetov(), countBefore);
        }
    }

    @DataProvider(name = "deleteAdviceData")
    public Object[][] deleteAdviceDataProvider() {
        return new Object[][] {
                {1, true},
                {0, false},
                {-5, false},
                {999, false}
        };
    }

    // 12 - Data-driven тест: Тестирование удаления советов с разными номерами
    @Test(dataProvider = "deleteAdviceData", groups = {DATA_DRIVEN_TEST})
    public void testUdalitSovetDataDriven(int nomer, boolean expected) {
        //ARRANGE - данные из DataProvider
        final Main app = new Main();
        boolean actualResult;

        // Для валидного номера добавляем тестовый совет
        if (nomer == 1) {
            app.dobavitNoviySovet("Тестовый совет для удаления");
        }

        //ACT
        actualResult = app.udalitSovet(nomer);

        //ASSERT
        Assert.assertEquals(actualResult, expected);
    }
}