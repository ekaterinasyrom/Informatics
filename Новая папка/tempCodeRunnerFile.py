import pytest
import subprocess
import sys

@pytest.fixture
def app():
    from main import main
    app = main.__new__(main)
    app.soveti = []
    app.dobavit_startovye_soveti()
    return app

# 1 - Позитивный тест: Проверка получения случайного совета
@pytest.mark.positive
def test_poluchit_sluchainiy_sovet_positive(app):
    # ARRANGE
    # ACT
    actual_result = app.poluchit_sluchainiy_sovet()
    # ASSERT
    assert actual_result is not None
    assert actual_result != ""

# 2 - Позитивный тест: Проверка добавления нового совета
@pytest.mark.positive
def test_dobavit_noviy_sovet_positive(app):
    # ARRANGE
    NEW_SOVET = "Новый тестовый совет"
    expected_result = True
    count_before = app.poluchit_kolichestvo_sovetov()
    # ACT
    actual_result = app.dobavit_noviy_sovet(NEW_SOVET)
    # ASSERT
    assert actual_result == expected_result
    assert app.poluchit_kolichestvo_sovetov() == count_before + 1

# 3 - Позитивный тест: Проверка удаления существующего совета
@pytest.mark.positive
def test_udalit_sovet_positive(app):
    # ARRANGE
    app.dobavit_noviy_sovet("Тестовый совет для удаления")
    count_before = app.poluchit_kolichestvo_sovetov()
    expected_result = True
    # ACT
    actual_result, _ = app.udalit_sovet(count_before)
    # ASSERT
    assert actual_result == expected_result
    assert app.poluchit_kolichestvo_sovetov() == count_before - 1

# 4 - Негативный тест: Проверка добавления пустого совета
@pytest.mark.negative
def test_dobavit_pustoy_sovet_negative(app):
    # ARRANGE
    EMPTY_SOVET = ""
    expected_result = False
    count_before = app.poluchit_kolichestvo_sovetov()
    # ACT
    actual_result = app.dobavit_noviy_sovet(EMPTY_SOVET)
    # ASSERT
    assert actual_result == expected_result
    assert app.poluchit_kolichestvo_sovetov() == count_before

# 5 - Негативный тест: Проверка удаления несуществующего совета
@pytest.mark.negative
def test_udalit_nesuschestvuyuschiy_sovet_negative(app):
    # ARRANGE
    INVALID_NUMBER = 999
    expected_result = False
    count_before = app.poluchit_kolichestvo_sovetov()
    # ACT
    actual_result, _ = app.udalit_sovet(INVALID_NUMBER)
    # ASSERT
    assert actual_result == expected_result
    assert app.poluchit_kolichestvo_sovetov() == count_before

# 6 - Негативный тест: Проверка удаления совета с отрицательным номером
@pytest.mark.negative
def test_udalit_sovet_s_otricatelnym_nomerom_negative(app):
    # ARRANGE
    NEGATIVE_NUMBER = -1
    expected_result = False
    count_before = app.poluchit_kolichestvo_sovetov()
    # ACT
    actual_result, _ = app.udalit_sovet(NEGATIVE_NUMBER)
    # ASSERT
    assert actual_result == expected_result
    assert app.poluchit_kolichestvo_sovetov() == count_before

# 7 - Тест исключения: Проверка получения совета из пустого списка
@pytest.mark.exception
def test_poluchit_sovet_iz_pustogo_spiska_exception(app):
    # ARRANGE
    expected_result = "Список советов пуст!"
    # ACT
    app.ochistit_vse_soveti()
    actual_result = app.poluchit_sluchainiy_sovet()
    # ASSERT
    assert actual_result == expected_result

# 8 - Тест исключения: Проверка поиска по null
@pytest.mark.exception
def test_poisk_null_slova_exception(app):
    # ARRANGE
    NULL_WORD = None
    # ACT & ASSERT
    try:
        app.naiti_soveti_po_slovu(NULL_WORD)
        assert True
    except Exception:
        assert False

# 9 - Тест исключения: Проверка добавления null совета
@pytest.mark.exception
def test_dobavit_null_sovet_exception(app):
    # ARRANGE
    NULL_SOVET = None
    expected_result = False
    count_before = app.poluchit_kolichestvo_sovetov()
    # ACT
    actual_result = app.dobavit_noviy_sovet(NULL_SOVET)
    # ASSERT
    assert actual_result == expected_result
    assert app.poluchit_kolichestvo_sovetov() == count_before

# 10 - Тест исключения: Проверка работы после многократной очистки
@pytest.mark.exception
def test_mnogokratnaya_ochistka_exception(app):
    # ARRANGE
    expected_count = 0
    # ACT
    app.ochistit_vse_soveti()
    app.ochistit_vse_soveti()
    app.ochistit_vse_soveti()
    # ASSERT
    assert app.poluchit_kolichestvo_sovetov() == expected_count

# 11 - Параметризированный тест: Тестирование добавления советов с разными данными
@pytest.mark.parametrize("sovet,expected", [
    ("Новый совет 1", True),
    ("", False),
    ("   ", False),
    ("Еще один хороший совет", True)
])
@pytest.mark.parametrized
def test_dobavit_noviy_sovet_parametrized(app, sovet, expected):
    # ARRANGE
    count_before = app.poluchit_kolichestvo_sovetov()
    # ACT
    actual_result = app.dobavit_noviy_sovet(sovet)
    # ASSERT
    assert actual_result == expected
    if expected:
        assert app.poluchit_kolichestvo_sovetov() == count_before + 1
    else:
        assert app.poluchit_kolichestvo_sovetov() == count_before

# 12 - Параметризированный тест: Тестирование удаления советов с разными номерами
@pytest.mark.parametrize("nomer,expected", [
    (1, True),
    (0, False),
    (-5, False),
    (999, False)
])
@pytest.mark.parametrized
def test_udalit_sovet_parametrized(nomer, expected):
    # ARRANGE
    from main import main
    app = main.__new__(main)
    app.soveti = []
    app.dobavit_startovye_soveti()
    
    if nomer == 1:
        app.dobavit_noviy_sovet("Тестовый совет для удаления")
    # ACT
    actual_result, _ = app.udalit_sovet(nomer)
    # ASSERT
    assert actual_result == expected

# ФУНКЦИЯ ДЛЯ ВЫБОРА ГРУПП ТЕСТОВ
def run_test_groups():
    print("ЗАПУСК ТЕСТОВ ПРИЛОЖЕНИЯ 'СОВЕТ НА ДЕНЬ'")
    
    while True:
        print("\nВыберите группу тестов:")
        print("1 - Все тесты (12 тестов)")
        print("2 - Позитивные тесты (3 теста)")
        print("3 - Негативные тесты (3 теста)")
        print("4 - Тесты исключений (4 теста)")
        print("5 - Параметризированные тесты (2 теста)")
        print("0 - Выход")
        
        choice = input("Введите цифру: ")
        
        if choice == "1":
            print("\nЗапуск всех тестов...")
            subprocess.run([sys.executable, "-m", "pytest", "-v", __file__])
        elif choice == "2":
            print("\nЗапуск позитивных тестов...")
            subprocess.run([sys.executable, "-m", "pytest", "-v", "-m", "positive", __file__])
        elif choice == "3":
            print("\nЗапуск негативных тестов...")
            subprocess.run([sys.executable, "-m", "pytest", "-v", "-m", "negative", __file__])
        elif choice == "4":
            print("\nЗапуск тестов исключений...")
            subprocess.run([sys.executable, "-m", "pytest", "-v", "-m", "exception", __file__])
        elif choice == "5":
            print("\nЗапуск параметризированных тестов...")
            subprocess.run([sys.executable, "-m", "pytest", "-v", "-m", "parametrized", __file__])
        elif choice == "0":
            print("Выход")
            break
        else:
            print("Неверный выбор")

if __name__ == "__main__":
    run_test_groups()
