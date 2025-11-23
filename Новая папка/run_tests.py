import subprocess
import sys

def run_test_groups():
    print("ЗАПУСК ТЕСТОВ ПО ГРУППАМ")
    print("========================")
    
    while True:
        print("\nВыберите группу тестов:")
        print("1 - Все тесты (10 тестов)")
        print("2 - Позитивные тесты (7 тестов)")
        print("3 - Тесты исключений (2 теста)")
        print("4 - Параметризованные тесты (1 тест)")
        print("0 - Выход")
        
        choice = input("Введите цифру: ")
        
        if choice == "1":
            print("\nЗапуск всех тестов...")
            subprocess.run([sys.executable, "-m", "pytest", "-v", "-s", "test_main.py"])
            
        elif choice == "2":
            print("\nЗапуск позитивных тестов...")
            subprocess.run([sys.executable, "-m", "pytest", "-v", "-s", "-m", "positive", "test_main.py"])
            
        elif choice == "3":
            print("\nЗапуск тестов исключений...")
            subprocess.run([sys.executable, "-m", "pytest", "-v", "-s", "-m", "exception", "test_main.py"])
            
        elif choice == "4":
            print("\nЗапуск параметризованных тестов...")
            subprocess.run([sys.executable, "-m", "pytest", "-v", "-s", "-m", "parametrize_test", "test_main.py"])
            
        elif choice == "0":
            print("Выход")
            break
            
        else:
            print("Неверный выбор")

if __name__ == "__main__":
    run_test_groups()