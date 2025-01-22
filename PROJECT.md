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
### Krótki opis rozwiązania
Celem projektu jest utworzenie bazy danych pod obsługę sklepu i magazynu.
Baza danych umożliwia zarządzanie:
- pracownikami
- zadaniami
- stanem magazynowym
- produktami
- zamówieniami
- klientami

### Model ER - relacyjny
Model ER wykonaliśmy używająć aplikacji lucid.app

- [Link do schematu ER](https://lucid.app/lucidchart/ff3a8d62-8aa4-4b40-adb3-ef53f2aba307/edit?viewport_loc=626%2C7626%2C3426%2C2028%2C0_0&invitationId=inv_45699f43-2508-470f-a053-aef1b8a5bedf)

![Schemat ER (JPEG)](database/er.jpeg)

### Skrypt do utworzenia schematu bazy danych
- [Skrypt do utworzenia schematu bazy danych](database/create_schema.sql)

### Skrypt do załadowania przykładowych danych
- [Skrypt do załadowania przykładowych danych](database/insert_data.sql)

### Przykładowe zapytania testujące działanie bazy danych
- [Zapytania](database/queries.sql)

### Definicje funkcji, procedur i wyzwalaczy oraz testy (prezentacje działania)
- [Definicje funkcji](database/Functions/)

- [Definicje procedur](database/Procedures)

- [Definicje wyzwalaczy](database/triggers/)

### Aplikacja Java
Instrukcja uruchienia
- [Instrukcja uruchomienia](README.md)

# Technologie
- Java
- Maven
- JavaFX
- JPA(Hibernate)
- H2 (baza testowa)
- Oracje
