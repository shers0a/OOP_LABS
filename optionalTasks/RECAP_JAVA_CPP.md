# Recapitulare POO – Java și C++

Fiecare task îl rezolvi **de două ori**: o dată în Java, o dată în C++. Rostul e să vezi
unde se aseamănă limbajele și unde diferă. La fiecare task ai o secțiune **„Compară”**:
răspunde în comentariu, la finalul fișierului, cu 2-3 propoziții.

Structură sugerată:
```
recap/
  java/T1_Persoana.java ...
  cpp/t1_persoana.cpp ...
```

Compilare:
```bash
g++ -std=c++17 -Wall -Wextra -fsanitize=address -g t1.cpp -o t1 && ./t1
javac T1_Persoana.java && java T1_Persoana
```

**Reguli generale:**
- datele membre sunt `private`, fără excepție
- în C++ folosești `std::string` și `std::vector` (aici nu exersăm `new[]`, asta ai făcut în EXERCITII.md), cu excepția task-urilor unde scrie altfel
- în Java nu folosești Lombok, record-uri sau alte scurtături, decât unde ți se cere

---

## Task 1 – `Persoana` (încapsulare, constructori)
- câmpuri: `nume`, `prenume`, `anNastere`, `cnp`
- constructori: unul complet, unul fără `cnp`; în C++ unul cu valori implicite, în Java prin **supraîncărcare** + `this(...)`
- validare în setteri: anul între 1900 și anul curent, `cnp` cu exact 13 cifre (altfel aruncă excepție, vezi Task 6, sau afișează eroare deocamdată)
- `varsta()`, `toString()` în Java, `operator<<` în C++
- `cnp` nu are setter: o dată setat, nu se mai schimbă (`final` în Java, `const` în C++)

**Compară:** unde se inițializează un câmp `const` în C++ vs unul `final` în Java? De ce nu merge atribuirea în corpul constructorului C++?

---

## Task 2 – Moștenire: `Angajat`, `Manager`, `Stagiar`
- `Angajat` extinde `Persoana`: `salariuBaza`, `double salariu()`
- `Manager` extinde `Angajat`: are o listă de subordonați (`Angajat`) și un bonus de 10% per subordonat
- `Stagiar` extinde `Angajat`: salariul e jumătate din bază
- constructorii claselor derivate apelează explicit constructorul bazei (`super(...)` / listă de inițializare)
- în C++, fiecare constructor și destructor afișează un mesaj: urmărește ordinea la creare și distrugere

**`main`:** un tablou/listă de `Angajat` cu toate trei tipurile, afișezi salariul fiecăruia printr-un singur apel `a.salariu()`.

**Compară:**
- de ce în C++ trebuie `virtual` și în Java nu?
- ce se întâmplă în C++ dacă pui obiectele în `vector<Angajat>` (nu pointeri)? Încearcă. (object slicing)
- ce se întâmplă dacă `Angajat` nu are **destructor virtual** și ștergi un `Manager` printr-un `Angajat*`? Rulează cu `-fsanitize=address`.

---

## Task 3 – Clase abstracte și interfețe: `Forma`
- `Forma` abstractă: `arie()`, `perimetru()` abstracte, plus o metodă concretă `descriere()` care le folosește pe amândouă
- `Cerc`, `Dreptunghi`, `Triunghi` (validează inegalitatea triunghiului), `Patrat` care extinde `Dreptunghi`
- interfața `Scalabil` cu `scaleaza(double factor)`, implementată doar de `Cerc` și `Patrat`
- interfața `Comparabil` / `Comparable<Forma>`: compară formele după arie

**`main`:** sortezi o listă de forme după arie, apoi scalezi doar formele care sunt `Scalabil` (`instanceof` în Java, `dynamic_cast` în C++).

**Compară:** cum faci o „interfață” în C++? Ce e moștenirea multiplă și de ce Java nu o permite pentru clase? `Patrat extends Dreptunghi`: e o idee bună? (caută „Liskov substitution principle”)

---

## Task 4 – Polimorfism: supraîncărcare vs suprascriere
Un fișier scurt, doar experimente, cu comentarii:
1. o metodă `afis(int)`, `afis(double)`, `afis(String)`: care se apelează la `afis('a')`? Dar la `afis(5L)`?
2. `Baza b = new Derivata(); b.f();` cu `f` suprascrisă → ce se apelează?
3. aceeași situație, dar `f` e **statică** (Java) / **nevirtuală** (C++)
4. în C++: apelezi o funcție virtuală **din constructorul** bazei. Ce versiune rulează? Fă la fel în Java. Rezultatul diferă!
5. `@Override` pus greșit (semnătură diferită) → ce eroare primești? Echivalentul în C++: `override`.

**Notează înainte să rulezi** ce crezi că se afișează.

---

## Task 5 – `equals`/`hashCode` vs `operator==`: `Punct2D`
- `Punct2D(x, y)`, cu `x, y` întregi
- Java: suprascrii `equals` și `hashCode` corect; C++: `operator==`, `operator<` (pentru `std::set`/`std::map`) și un `std::hash` specializat (pentru `unordered_set`)
- pui 5 puncte (cu duplicate) într-un `HashSet` / `unordered_set` și într-un `TreeSet` / `std::set`

**Experiment:** în Java, suprascrie doar `equals`, nu și `hashCode`. Ce se întâmplă cu `HashSet`-ul?

**Compară:** `==` în Java pentru obiecte vs `==` în C++. Ce înseamnă `"abc" == "abc"` în fiecare limbaj?

---

## Task 6 – Excepții: `ContBancar`
- excepții proprii: `FonduriInsuficienteException`, `SumaInvalidaException` (ambele dintr-o bază comună `BancaException`)
- `depune(suma)`, `retrage(suma)`, `transfer(Cont& dest, suma)`
- `transfer` trebuie să fie **atomic**: dacă retragerea eșuează, destinația nu primește nimic
- Java: una dintre excepții e checked, cealaltă unchecked; explică alegerea
- C++: excepțiile moștenesc `std::exception` și suprascriu `what()`; prinde-le prin **referință**

**`main`:** prinzi întâi excepțiile specifice, apoi baza. Încearcă și ordinea inversă: ce zice compilatorul?

**Compară:** `finally` (Java) vs RAII (C++). Scrie o clasă C++ `Log` care afișează „inchis” în destructor și arată că mesajul apare chiar dacă se aruncă excepție.

---

## Task 7 – Generice vs template-uri: `Stiva<T>`
- implementare proprie (C++: tablou alocat dinamic care se dublează; Java: tablou de `Object` sau `ArrayList` intern)
- `push`, `pop`, `top`, `empty`, `size`; `pop` pe stivă goală aruncă excepție
- o funcție generică `max(Stiva<T>)`, cu restricție: `T extends Comparable<T>` în Java; în C++ merge orice `T` cu `operator<`
- testează cu `int`, `String` și `Punct2D` din Task 5

**Experiment:** în Java, încearcă `new T[10]`. De ce nu merge? (type erasure). În C++, încearcă `max` pe o stivă de tip fără `operator<`: uită-te la eroare.

---

## Task 8 – Colecții / STL: `Biblioteca`
- `Carte`: titlu, autor, an, ISBN
- `Biblioteca` cu:
  - o listă de cărți (`ArrayList` / `vector`)
  - un index ISBN → carte (`HashMap` / `unordered_map`)
  - autor → listă de cărți (`TreeMap` / `map`, ca să iasă sortat)
- operații: adaugă, caută după ISBN, toate cărțile unui autor, cărțile dintre anii X și Y sortate după an, ștergere după ISBN (actualizezi toate structurile)
- folosește lambda-uri: `stream().filter(...)` în Java, `std::copy_if` / `std::sort` cu lambda în C++

**Compară:** ștergerea dintr-o listă în timp ce iterezi peste ea: ce se întâmplă în Java (`ConcurrentModificationException`) și ce în C++ (iterator invalidat)? Cum o faci corect în ambele?

---

## Task 9 – Memorie: smart pointers vs garbage collector
Doar C++ (plus comentarii despre Java):
- refă Task 2 cu `std::vector<std::unique_ptr<Angajat>>`, fără niciun `delete`
- `Departament` deține angajații (`unique_ptr`); `Proiect` doar se referă la ei
- un caz de **ciclu** cu `shared_ptr` (`Nod` A → B → A): arată cu mesaje din destructor că nu se eliberează, apoi repară cu `weak_ptr`

**Compară:** cum rezolvă GC-ul din Java ciclurile? De ce Java nu are destructori? (și de ce `finalize` e deprecated)

---

## Task 10 – Imutabilitate și copiere
- clasa `Data` imutabilă (zi, lună, an): fără setteri, `plusZile(n)` întoarce un obiect nou
- clasa `Eveniment` care conține o `Data` și o listă de participanți
- Java: implementează copiere **superficială** și **profundă** (constructor de copiere); arată diferența modificând lista din copie
- C++: constructorul de copiere implicit e deja „profund” pentru `vector<string>`. De ce? Când n-ar mai fi? (gândește-te la `Task 4 – Sir` din EXERCITII.md)

**Compară:** `const` pe metodă în C++ vs nimic echivalent în Java. Ce garantează `final` pe o referință Java și ce **nu** garantează?

---

## Task 11 – Design patterns (alege 3)
Fiecare în ambele limbaje:
- **Singleton** `Configurare`: în C++ cu variabilă `static` locală (Meyers), în Java cu `enum` sau holder; ce se întâmplă cu thread-urile?
- **Factory** `FormaFactory.creeaza("cerc", 2.0)` care întoarce `Forma` (din Task 3)
- **Strategy**: `Sortator` care primește o strategie de comparare (interfață / `std::function`)
- **Observer**: `Senzor` cu temperatură; mai mulți observatori (`Afisaj`, `Alarma` care sună peste 30°)
- **Builder**: `Pizza` cu multe opțiuni opționale

---

## Task 12 – Proiect final: `Magazin online` (recapitulativ)
Tot ce ai făcut mai sus, într-un singur program cu meniu în consolă.

- ierarhie `Produs` (abstract) → `Electronic` (garanție), `Aliment` (data expirării, folosește `Data` din Task 10), `Carte`
- `pretFinal()` polimorfic: TVA diferit per categorie, reducere la alimentele aproape expirate
- `Client` și `ClientPremium` (reducere 10%)
- `Cos`: adaugă/scoate produse, total; excepții la stoc insuficient sau produs expirat
- `Inventar` cu `map` de cod → produs și stoc
- un contor static de comenzi; fiecare `Comanda` are id unic
- un **Observer**: clientul e notificat când un produs din wishlist revine în stoc
- sortare/filtrare cu lambda-uri: după preț, categorie, cele mai vândute
- C++: zero `new`/`delete` manuale, doar smart pointers; rulează fără erori cu `-fsanitize=address`
- bonus: salvare și încărcare din fișier text

---

## Recapitulare teoretică (răspunde fără să cauți)
1. Ce e diferența dintre `protected` în Java și în C++?
2. Ce face `virtual` la moștenire (`class B : virtual public A`)? Ce e „problema diamantului”?
3. Ce e regula celor 3 / 5 / 0 în C++? Echivalentul în Java există?
4. De ce în Java toate metodele nestatice sunt „virtuale” implicit? Cum oprești suprascrierea în ambele limbaje? (`final`)
5. Ce e o clasă internă nestatică în Java? Are echivalent în C++?
6. Transmitere prin valoare / referință: Java transmite referințele **prin valoare**. Demonstrează cu un exemplu în care o metodă face `obj = new ...` și apelantul nu vede schimbarea.
7. `interface` cu metode `default` în Java vs clasă abstractă: când alegi una sau alta?
8. Ce e un constructor `explicit` în C++ și ce problemă rezolvă?

---

## Când termini un task
Trimite-mi ambele variante. Mă uit la corectitudine, la ce ai ales idiomatic în fiecare limbaj
(nu „Java scris în C++” sau invers) și la răspunsurile de la „Compară”.
