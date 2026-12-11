# Opis
Aplikacja ma na celu ułatwić śledzenie zdobytych sprawności oraz wykonanych zadań do prób na sprawności.

Użytkownik może przeglądać listę dostępnych sprawności. Wybierając sprawność może zobaczyć na czym ta sprawność polega, jakie ma poziomy oraz jakie zadania trzeba wykonać w próbie.

Następnie może rozpocząć próbę i ustalić ile czasu ma na jej ukończenie. Rozpoczęte próby można przeglądać na osobnej liście, gdzie będzie wyświetlał się ich stan, liczba ukończonych/rozpoczętych zadań oraz pozostały czas. Po wejściu w otwartą próbę może zobaczyć listę zadań, jakie są ukończone, jakie nie, oraz jeśli ukończy wszystkie zadania to może zakońćzyć próbę. W próbie, po wejściu w zadanie może dodać notatkę i załączniki potwierdzające wykonanie tego zadania. Do załączników moża dołączyć aktualną loalizację, co może potwierdzić np. Miejsce wykonania zdjęcia lub nagrania. Po ukończeniu próby użytkownik zdobywa sprawność.

Zdobyte sprawności znajdują się na osobnej liście, gdzie można zobaczyć jakie poziomy zostały zrobione i daty kiedy zostały zrobione. W szczegółach sprawności można przeglądać wykonane zadania i załączniki do nich.

# Funkcjonalności
- Przeglądanie dostępnych sprawności
- Sprawdzenie szczegółów sprawności
- Rozpoczęcie próby
- Przeglądanie rozpoczętych prób
- Zakończenie próby
- Zaliczenie zadania w próbie
- Dodanie załącznika do zadania
- dodanie lokalizacji do załącznika
- Przeglądanie zdobytych sprawności
- Zobaczenie załączników dodanych do zadań w trakcie próby na sprawność

# Mockup
![mockup of application](mockup.png)
# Model danych
![mockup of application](data-model.svg)
## Tabele
Dane w tabelach 'Opis Sprawności', 'Kategoria', 'Opis Zadania' są stałe.
Reszta tabel zawiera dane wprowadzane w trakcie korzystania z aplikacji przez użytkownika.
### Opis Sprawności

Dane w tej tabeli są stałe, opisują sprawność. Każda sprawność ma swoją nazwę, opis na czym ona polega, ikonę oraz zalicza się do jakiejś kategorii.

| Nazwa atrybutu | Opis atrybutu                                            | Typ    | OBL(+) / OPC(-) | Klucz |
| -------------- | -------------------------------------------------------- | ------ | --------------- | ----- |
| IdS            | Identyfikator sprawności                                 | Int    | +               | PK    |
| Nazwa          | Nazwa sprawności                                         | String | +               |       |
| \#IdK          | Identyfikator Kategorii                                  | Int    | +               | FK    |
| Opis           | Opis sprawności - o co w niej chodzi                     | String | +               |       |
| Ikona          | Nazwa zasobu (resource) z odznaką sprawności w aplikacji | String | +               |       |

### Kategoria

|Nazwa atrybutu|Opis atrybutu|Typ|OBL(+) / OPC(-)|Klucz|
|---|---|---|---|---|
|IdK|Identyfikator Kategorii|Int|+|PK|
|Nazwa|Nazwa Kategorii|String|+||

### Poziom Sprawności

Sprawność może mieć od 1 do 4 poziomów trudności. Do każdego poziomu sprawności są wymagane inne zadania, więc ta tabela funkcjonuje trochę jako łącznik między zadaniami dla danego poziomu, a samą sprawnością. Para (#IdS, Poziom) jest unikalna.

| Nazwa atrybutu | Opis atrybutu                    | Typ                                    | OBL(+) / OPC(-) | Klucz |
| -------------- | -------------------------------- | -------------------------------------- | --------------- | ----- |
| IdPS           | Identyfikator poziomu sprawności | Int                                    | +               | PK    |
| \#IdS          | Identyfikator sprawności         | Int                                    | +               | FK    |
| Poziom         | Poziom sprawności                | Enum{Pierwszy, Drugi, Trzeci, Czwarty} | +               |       |

### Opis Zadania

Zadania są wyświetlane w kolejności rosnącego IdOZ (kolejność dodania do katalogu).

| Nazwa atrybutu | Opis atrybutu                                | Typ    | OBL(+) / OPC(-) | Klucz |
| -------------- | -------------------------------------------- | ------ | --------------- | ----- |
| IdOZ           | Identyfikator opisu zadania                  | Int    | +               | PK    |
| \#IdPS         | Poziom sprawności, do którego należy zadanie | Int    | +               | FK    |
| Opis           | Opis zadania, na czym ono polega             | String | +               |       |

### Próba

Dane tej tabeli zmienia użytkownik. Ukończona próba oznacza zdobycie danego poziomu sprawności, a data zdobycia to jej Zakończenie.

| Nazwa atrybutu | Opis atrybutu                                                       | Typ                                             | OBL(+) / OPC(-) | Klucz |
| -------------- | ------------------------------------------------------------------- | ----------------------------------------------- | --------------- | ----- |
| IdP            | Identyfikator próby                                                 | Int                                             | +               | PK    |
| \#IdPS         | klucz obcy -> poziom sprawności                                     | Int                                             | +               | FK    |
| Rozpoczęcie    | Data rozpoczęcia próby                                              | DateTime                                        | +               |       |
| Status         | Stan próby                                                          | Enum{Aktywna, Ukończona, Porzucona, PoTerminie} | +               |       |
| Deadline       | Termin, w którym użytkownik chce zmieścić próbę (brak = bez limitu) | DateTime                                        | -               |       |
| Zakończenie    | Data faktycznego zakończenia próby (ukończenia lub porzucenia)      | DateTime                                        | -               |       |

### Zadanie

Wykonanie zadania w ramach próby. Rekordy dla wszystkich zadań poziomu tworzone są przy starcie próby. Para (#IdP, \#IdOZ) jest unikalna, a zadanie musi należeć do tego samego poziomu co próba.

| Nazwa atrybutu | Opis atrybutu                                                                  | Typ      | OBL(+) / OPC(-) | Klucz |
| -------------- | ------------------------------------------------------------------------------ | -------- | --------------- | ----- |
| IdZ            | Identyfikator zadania w próbie                                                 | Int      | +               | PK    |
| \#IdP          | Próba, do której należy zadanie                                                | Int      | +               | FK    |
| \#IdOZ         | Opis zadania z katalogu                                                        | Int      | +               | FK    |
| Notatka        | Notatka dotycząca przebiegu wykonywanego zadania, lub opisu dołączonych plików | String   | -               |       |
| Zakończenie    | Data ukończenia zadania (brak = zadanie do zrobienia)                          | DateTime | -               |       |

### Plik

Do każdego wykonywanego zadania można załączyć różne media. Mogą to być zdjęcia, filmy lub dokumenty. Lat i Lon są oba puste albo oba wypełnione.

| Nazwa atrybutu | Opis atrybutu                                                  | Typ                           | OBL(+) / OPC(-) | Klucz |
| -------------- | -------------------------------------------------------------- | ----------------------------- | --------------- | ----- |
| Id             | Identyfikator pliku                                            | Int                           | +               | PK    |
| \#IdZ          | Zadanie, do którego dodano plik                                | Int                           | +               | FK    |
| Dodano         | Data dodania                                                   | DateTime                      | +               |       |
| Typ            | Typ dodanego pliku. Mogą to być zdjęcia, nagrania lub dokument | Enum{Zdjęcie, Film, Dokument} | +               |       |
| NazwaPliku     | Nazwa pliku wyświetlana użytkownikowi                          | String                        | +               |       |
| Uri            | URI Do zasobu w pamięci prywatnej aplikacji                    | String                        | +               |       |
| Lat            | Szerokość geograficzna                                         | Double                        | -               |       |
| Lon            | Długość geograficzna                                           | Double                        | -               |       |

# View Modele
### DostepneSprawnosciViewModel
* Dostępne Sprawnosci + Filtry
- Dla ekranu Dostępne sprawności
- Pobiera dane z tabel Sprawność, Poziom, Kategoria
- Zawiera stan wyszukiwania i filtrów listy sprawności
- Stan wejściowy (StateFlow): wyszukiwanie, filtr (kategoria, poziom), panel filtrów otwarty
- Stan wyjściowy (StateFlow): lista sprawności, lista kategorii
- Akcje: zmiana wyszukiwania, zapis i wyczyszczenie filtrów, otwarcie sprawności

### ProbyViewModel
* Aktywne próby + Posiadane sprawności
- Dla ekranów Aktywne próby i Posiadane sprawności
- Pobiera dane z tabel Próba, Zadanie, Poziom, Sprawność
- Zawiera stan sortowania listy aktywnych prób
- Stan wejściowy (StateFlow): sortowanie aktywnych prób
- Stan wyjściowy (StateFlow): lista aktywnych prób, lista posiadanych sprawności
- Akcje: zmiana sortowania, otwarcie próby, otwarcie sprawności

### SprawnoscViewModel
* Szczegóły sprawności (dostępnej i zdobytej)
- Dla ekranu Szczegóły sprawności
- Pobiera dane z tabel Sprawność, Kategoria, Poziom, Opis Zadania, Próba, Zadanie, Plik
- Zapisuje w tabelach Próba, Zadanie (start próby tworzy próbę i rekordy zadań jej poziomu)
- Zawiera stan wybranego poziomu i wybranego terminu próby
- Stan wejściowy (StateFlow): wybrany poziom, wybrany termin (w tym własna data)
- Stan wyjściowy (StateFlow): nagłówek sprawności, poziomy ze stanem (dostępny, aktywny, zdobyty), zadania wybranego poziomu, wyliczony Deadline
- Akcje: wybór poziomu, wybór terminu, rozpoczęcie próby, przejście do trwającej próby, otwarcie zadania, otwarcie plików próby

### AktywnaProbaViewModel
* Próba w toku + Gratulacje
- Dla ekranów Próba i Gratulacje
- Pobiera dane z tabel Próba, Poziom, Sprawność, Zadanie, Opis Zadania, Plik
- Zapisuje w tabelach Próba (status i data zakończenia przy ukończeniu lub porzuceniu)
- Zawiera stan dialogu porzucenia próby i wyświetlania gratulacji
- Stan wejściowy (StateFlow): dialog porzucenia, pokazanie gratulacji
- Stan wyjściowy (StateFlow): nagłówek próby, status, pozostały czas, lista zadań, możliwość zakończenia próby, podsumowanie
- Akcje: otwarcie zadania, zakończenie próby, porzucenie próby, udostępnienie karty sprawności

### ZadanieViewModel
* Zadanie + Dodaj załącznik + Podgląd załącznika + Mapa
- Dla ekranu Zadanie i ekranów z nim powiązanych: Podgląd załącznika, Mapa (panel Dodaj załącznik należy do ekranu Zadanie)
- Pobiera dane z tabel Zadanie, Opis Zadania, Plik
- Zapisuje w tabelach Zadanie (notatka, data ukończenia), Plik (dodanie i usunięcie pliku)
- Zawiera stan edytowanej notatki, panelu dodawania załącznika, wybranego pliku i zapisu lokalizacji
- Stan wejściowy (StateFlow): edytowana notatka, panel dodawania otwarty, wybrany plik, zapis lokalizacji
- Stan wyjściowy (StateFlow): dane zadania, lista plików, wybrany plik (dla podglądu i mapy)
- Akcje: oznaczenie zadania jako wykonanego i cofnięcie, zmiana notatki, dodanie zdjęcia, filmu, pliku z galerii lub dokumentu, usunięcie pliku, wybór pliku w podglądzie, otwarcie mapy

### PlikiProbyViewModel
* Przeglądanie plików próby
- Dla ekranu Przeglądanie plików
- Pobiera dane z tabel Plik, Zadanie, Opis Zadania
- Zawiera stan filtru typu plików
- Stan wejściowy (StateFlow): filtr typu plików
- Stan wyjściowy (StateFlow): grupy plików według zadań, liczniki filtru
- Akcje: zmiana filtru, otwarcie pliku

---
