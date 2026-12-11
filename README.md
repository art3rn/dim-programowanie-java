# TT

Ćwiczenia 1–14, sekcja Programowanie.

## Wymagania i IntelliJ

JDK 11 lub nowszy. Projekty: Zmienne (1), Warunki (2), Petle (3), Tabliczka (4), Imiona (5), Srednia (6), JavaApi (8–9). Każdy folder jest osobnym projektem IntelliJ z katalogiem źródeł `src`. Klasy Main z różnych projektów nie powinny być kompilowane razem.

Otwórz wybrany folder w IntelliJ, wskaż JDK i oznacz `src` jako Sources Root, jeśli IDE tego nie zrobi automatycznie. Build system: IntelliJ. Program uruchamia zielona strzałka przy `main`. Dla Zmienne/Warunki/Petle ustaw Program arguments w konfiguracji uruchomienia. Warunki używa przykładowego właściciela Jan Kowalski. Tabliczka i Srednia czytają dane z konsoli.

Biblioteka dla JavaApi: pobierz https://repo.maven.apache.org/maven2/org/json/json/20250517/json-20250517.jar do `JavaApi/lib/`, kliknij plik prawym przyciskiem w IntelliJ i wybierz **Add as Library**. Plik JAR jest pomijany przez Git zgodnie z poleceniem.

## Uruchamianie w terminalu (macOS/Linux)

Przykład dla zadania 2, z katalogu repozytorium:

```sh
javac -encoding UTF-8 -d Warunki/out Warunki/src/Main.java
java -cp Warunki/out Main Jan Kowalski
```

Przykład Steam:

```sh
mkdir -p JavaApi/lib JavaApi/out
curl -fL https://repo.maven.apache.org/maven2/org/json/json/20250517/json-20250517.jar -o JavaApi/lib/json-20250517.jar
javac -encoding UTF-8 -cp JavaApi/lib/json-20250517.jar -d JavaApi/out JavaApi/src/*.java
java -cp JavaApi/out:JavaApi/lib/json-20250517.jar Zadanie8
java -cp JavaApi/out:JavaApi/lib/json-20250517.jar Zadanie9
```

Na Windows separatorem classpath jest `;`. Oferty Steam zmieniają się w czasie. Zadanie9 sprawdza wyłącznie `specials.items`, a nie cały katalog sklepu.

Możesz też użyć `sh uruchom.sh Warunki Jan Kowalski`, `sh uruchom.sh Srednia` albo `sh uruchom.sh Zadanie9`. Finalny próg rabatu wynosi 75%; sprawdzono również wariant 50%.

## Testy

Ustaw `JAVA_HOME` na katalog JDK i uruchom `python3 testy.py`. Testy obejmują warunki argumentów, obie pętle, tabliczkę, średnie ułamkowe, pierwszą ofertę i pustą listę Steam oraz rabaty przy granicach 50 i 75. Testy API czytają lokalny JSON przez prawdziwe Api.pobierz, bez zależności od bieżących promocji.
