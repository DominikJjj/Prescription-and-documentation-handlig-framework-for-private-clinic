# System zarządzania prywatną kliniką i receptami
Projekt powstał w trakcie realizacji przedmiotu MAS.

Projekt posiada backend oraz frontend umożliwiający sprawdzanie wystawionych recept. Przebieg różni się w zależności od roli użytkownika w systemie.
Zawiera całą strukturę systemu, natomiast nie jest w pełni użyteczny.

- System umożliwia wykorzystanie dziedziczenia overlapping oraz dynamic.
- Dodanie większości obiektów.
- Dodanie lekarzowi specjalizacji.
- Posiada wszystkie potrzebne endpointy do sprawdzenia wystawionych recept:
  - Pacjent może przejrzeć swoje własne recepty, aby to zrobić musi przejść weryfikację numeru PESEL.
  - Pracownik może wyświetlić recepty wszystkich pacjentów zgodnych z podanymi filtrami.


## Technologie
- Java
- Spring Boot
- H2 Database
- Lombok
- Hibernate
