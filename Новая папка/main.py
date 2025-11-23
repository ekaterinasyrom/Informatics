import random

class main:
    def __init__(self):
        self.soveti = []
        self.dobavit_startovye_soveti()
    
    def dobavit_startovye_soveti(self):
        self.soveti = [
            "Выпейте стакан воды",
            "Сделайте перерыв 10 минут",
            "Позвоните близкому человеку",
            "Прогуляйтесь на свежем воздухе",
            "Прочитайте несколько страниц книги"
        ]
    
    def poluchit_sluchainiy_sovet(self):
        if not self.soveti:
            return "Список советов пуст!"
        return random.choice(self.soveti)
    
    def dobavit_noviy_sovet(self, noviy_sovet):
        if noviy_sovet and noviy_sovet.strip():
            self.soveti.append(noviy_sovet.strip())
            return True
        return False
    
    def pokazat_vse_soveti(self):
        if not self.soveti:
            return "Список советов пуст!"
        
        result = f"Все советы ({len(self.soveti)}):\n"
        for i, sovet in enumerate(self.soveti, 1):
            result += f"{i}. {sovet}\n"
        return result
    
    def udalit_sovet(self, nomer_soveta):
        if not self.soveti:
            return False, None
        if 1 <= nomer_soveta <= len(self.soveti):
            deleted_sovet = self.soveti.pop(nomer_soveta - 1)
            return True, deleted_sovet
        return False, None
    
    def poluchit_kolichestvo_sovetov(self):
        return len(self.soveti)
    
    def naiti_soveti_po_slovu(self, slovo):
        if not slovo or not slovo.strip():
            return "Введите слово для поиска!"
        
        slovo_dlya_poiska = slovo.lower().strip()
        naydennye_soveti = []
        
        for sovet in self.soveti:
            if slovo_dlya_poiska in sovet.lower():
                naydennye_soveti.append(sovet)
        
        if not naydennye_soveti:
            return f"Советы по запросу '{slovo}' не найдены!"
        else:
            result = f"Найдено советов: {len(naydennye_soveti)}\n"
            for i, sovet in enumerate(naydennye_soveti, 1):
                result += f"{i}. {sovet}\n"
            return result
    
    def ochistit_vse_soveti(self):
        self.soveti.clear()
        return True

    def zapustit_prilozhenie(self):
        print("ПРИЛОЖЕНИЕ 'СОВЕТ НА ДЕНЬ'")

        while True:
            self.pokazat_menu()
            vibor = input("Выберите действие: ")

            if vibor == "1":
                sovet = self.poluchit_sluchainiy_sovet()
                print(f"Ваш совет: {sovet}")
            elif vibor == "2":
                noviy_sovet = input("Введите новый совет: ")
                if self.dobavit_noviy_sovet(noviy_sovet):
                    print("Совет добавлен!")
                else:
                    print("Ошибка: совет не может быть пустым!")
            elif vibor == "3":
                result = self.pokazat_vse_soveti()
                print(result)
            elif vibor == "4":
                try:
                    nomer = int(input("Введите номер совета для удаления: "))
                    success, deleted = self.udalit_sovet(nomer)
                    if success:
                        print(f"Совет удален: {deleted}")
                    else:
                        print("Неверный номер совет!")
                except ValueError:
                    print("Ошибка: введите число!")
            elif vibor == "5":
                slovo = input("Введите слово для поиска: ")
                result = self.naiti_soveti_po_slovu(slovo)
                print(result)
            elif vibor == "6":
                kolichestvo = self.poluchit_kolichestvo_sovetov()
                print(f"Количество советов: {kolichestvo}")
            elif vibor == "7":
                if self.ochistit_vse_soveti():
                    print("Все советы удалены!")
            elif vibor == "0":
                print("До свидания!")
                break
            else:
                print("Неверный выбор! Попробуйте снова.")
            
            print()

    def pokazat_menu(self):
        print("\nМЕНЮ:")
        print("1. Получить случайный совет")
        print("2. Добавить новый совет")
        print("3. Показать все советы")
        print("4. Удалить совет")
        print("5. Найти совет по ключевому слову")
        print("6. Показать количество советов")
        print("7. Очистить все советы")
        print("0. Выход")

if __name__ == "__main__":
    prilozhenie = main()
    prilozhenie.zapustit_prilozhenie()