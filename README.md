# Zespół projektowy **nr: 8**
## Lista  studentów:
- Michał Gryglicki
- Zuzanna Waszczuk
- Mateusz Woźniak
- Aleksandra Szczypawka

# Uruchomienie wersji produkcyjnej
1. Należy sklonować repozytorium na dysk i przejść do folderu z projektem.

2. Zainstalować na swojej maszynie JDK17 i mavena

3. W pliku [```config.properties```](config.properties) ustawić
```
db.mode=production
```

4. Uruchomić aplikacje komendą
```
mvn javafx:run
```

5. Zalogować się na konto menadżera
```
login: 1
hasło: 1
```

# Uruchomienie wersji testowej
1. W pliku [```config.properties```](config.properties) ustawić
```
db.mode=test
```

2. Uruchomić testy jednostkowe
```
mvn verify
```

3. Uruchomić aplikacje komendą
```
mvn javafx:run
```

4. Zalogować się na konto menadżera
```
login: 1
hasło: 1
```
