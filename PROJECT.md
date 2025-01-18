# Temat projektu
Tematem projektu jest wykonanie aplikacji wraz z bazą danych do wewnętrznej obsługi sklepu i magazynu.

# Zespół nr: 8
Zuzanna Waszczuk \
Aleksandra Szczypawka \
Mateusz Woźniak \
Michał Gryglicki

# Użytkownicy aplikacji
- Menadżer
- Sprzedawca
- Magazynier
- Obsługa sklepu
- Administrator (root)

# Funkcjonalności krytyczne
- katalog produktów - **Michał Gryglicki**:
    - dodawanie/usuwanie produktów
- zamówienie produktu z magazynu - **Mateusz Woźniak**:
    - wysyłanie żądania na magazyn na sklepie
    - zakup produktu "online" z innego magazynu
    - sprawdzanie stanu zamówienia (w przygotowaniu / gotowe)
    - wystawianie potwierdzenia zamówienia, kod odbioru
- zarządzanie pracownikami(sprzedawcy, magazynierzy, obsługa sklepu) - **Aleksandra Szczypawka**:
    - podgląd grafiku
    - koordynacja zadań
    - administracja (dane pracowników, pensje itp.)
- zarządzanie stanem magazynowym - **Zuzanna Waszczuk**:
    - kontrola stanu magazynowego (ilość sztuk produktu na magazynie/sklepie, ilość i termin dostawy kolejnych)
    - uzupełnianie magazynu
    - predykcja przyszłych sprzedaży / stanu magazynowego przy optymalizacji kosztów dostawy
- zarządzanie kontami użytkowników (loginy, hasła itp.) - **Michał Gryglicki**:
    - logowanie
    - przydzielanie uprawnień

# Funkcjonalności dodatkowe:
- program lojalnościowy dla klientów
- automatyczne pobieranie danych z CEIDG podczas wystawiania faktur
- zgłaszanie urlopu przez pracownika
- potwierdzenie email zamówienia produktu

# Makieta interfejsu
![makieta głównego interfejsu](attachments/interface_main_page.png)

# Projekt bazy danych

# Technologie
- Java + Swing/React + MySQL
