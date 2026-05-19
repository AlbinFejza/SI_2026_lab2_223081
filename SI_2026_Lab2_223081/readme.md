# Втора домашна задача по Софтверско инженерство

* **Име и Презиме:** Албин Фејза
* **Број на индекс:** 223081

---

## 1. Control Flow Graphs (CFG)

### Функција `searchBookByTitle`

```mermaid
graph TD
    classDef decision fill:#fff3cd,stroke:#ffc107,stroke-width:2px,shape:diamond;
    classDef action fill:#e2e3e5,stroke:#6c757d,stroke-width:1px;
    classDef exception fill:#f8d7da,stroke:#dc3545,stroke-width:2px;
    classDef exit fill:#d1e7dd,stroke:#198754,stroke-width:2px;

    1["1: if (title.isEmpty())"]:::decision
    2["2: throw IllegalArgumentException"]:::exception
    3["3: List Book results = new ArrayList"]:::action
    4["4: for (Book book : books) <br/> Iterator Condition"]:::decision
    5["5: if (titleMatch && !isBorrowed)"]:::decision
    6["6: results.add(book)"]:::action
    7["7: End of Loop Scope"]:::action
    8["8: if (results.isEmpty())"]:::decision
    9["9: return null"]:::exit
    10["10: return results"]:::exit

    1 -->|True| 2
    1 -->|False| 3
    3 --> 4
    4 -->|Has Element| 5
    4 -->|Collection Exhausted| 8
    5 -->|True| 6
    5 -->|False| 7
    6 --> 7
    7 --> 4
    8 -->|True| 9
    8 -->|False| 10
```

Графот е изработен и нацртан врз основа на следните јазли дефинирани во изворниот код:
* **Јазол 1:** Проверка на влезен услов `if (title.isEmpty())`
* **Јазол 2:** Фрлање исклучок `throw new IllegalArgumentException("Invalid title");`
* **Јазол 3:** Иницијализација на листа `List<Book> results = new ArrayList<Book>();`
* **Јазол 4:** Предводник на циклусот / Итератор (`for (Book book : books)`)
* **Јазол 5:** Сложен предикатен услов `if (book.getTitle().equalsIgnoreCase(title) && !book.isBorrowed())`
* **Јазол 6:** Додавање елемент во листа `results.add(book);`
* **Јазол 7:** Крај на опсегот на циклусот (Back-edge кон Јазол 4)
* **Јазол 8:** Проверка дали листата е празна `if (results.isEmpty())`
* **Јазол 9:** Враќање вредност `return null;`
* **Јазол 10:** Враќање вредност `return results;`

---

### Функција `borrowBook`

```mermaid
graph TD
    classDef decision fill:#fff3cd,stroke:#ffc107,stroke-width:2px,shape:diamond;
    classDef action fill:#e2e3e5,stroke:#6c757d,stroke-width:1px;
    classDef exception fill:#f8d7da,stroke:#dc3545,stroke-width:2px;
    classDef exit fill:#d1e7dd,stroke:#198754,stroke-width:2px;

    1["1: if (title.isEmpty || author.isEmpty)"]:::decision
    2["2: throw IllegalArgumentException"]:::exception
    3["3: for (Book book : books) <br/> Iterator Condition"]:::decision
    4["4: if (titleMatch && authorMatch)"]:::decision
    5["5: if (!book.isBorrowed())"]:::decision
    6["6: book.setBorrowed(true) <br/> Print Message"]:::action
    7["7: throw RuntimeException <br/> (Already Borrowed)"]:::exception
    8["8: return <br/> (Method Exit Point)"]:::exit
    9["9: End of Loop Scope"]:::action
    10["10: throw RuntimeException <br/> (Book Not Found)"]:::exception

    1 -->|True| 2
    1 -->|False| 3
    3 -->|Has Element| 4
    3 -->|Collection Exhausted| 10
    4 -->|True| 5
    4 -->|False| 9
    9 --> 3
    5 -->|True| 6
    5 -->|False| 7
    6 --> 8
    7 --> 8
```

Графот е изработен и нацртан врз основа на следните јазли дефинирани во изворниот код:
* **Јазол 1:** Проверка на сложен влезен услов `if (title.isEmpty() || author.isEmpty())`
* **Јазол 2:** Фрлање исклучок `throw new IllegalArgumentException("Invalid search query");`
* **Јазол 3:** Предводник на циклусот (`for (Book book : books)`)
* **Јазол 4:** Проверка на наслов и автор `if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author))`
* **Јазол 5:** Проверка дали е изнајмена `if (!book.isBorrowed())`
* **Јазол 6:** Поставување статус и принт на порака (`book.setBorrowed(true); System.out.println(...);`)
* **Јазол 7:** Фрлање исклучок `throw new RuntimeException("Book is already borrowed.");`
* **Јазол 8:** Предвремено напуштање на методот преку `return;`
* **Јазол 9:** Крај на опсегот на циклусот (Back-edge кон Јазол 3)
* **Јазол 10:** Фрлање исклучок `throw new RuntimeException("Book not found");`

---

## 2. Цикломатска комплексност (Cyclomatic Complexity)

Цикломатската комплексност ја пресметуваме преку формулата за предикатни јазли:  
**V(G) = P + 1**, каде што **P** е бројот на атомски предикатни услови (одлуки во извршниот код).

### Функција: `searchBookByTitle`
* **Пресметка:** V(G) = 5 + 1 = **6**
* **Објаснување:** Во кодот постојат вкупно 5 предикатни услови кои влијаат на патеките на извршување:
  1. `title.isEmpty()` (1 услов)
  2. Проверка на циклусот `for (Book book : books)` (1 услов)
  3. Прв дел од сложениот услов во циклусот: `book.getTitle().equalsIgnoreCase(title)` (1 услов)
  4. Втор дел од сложениот услов во циклусот: `!book.isBorrowed()` (1 услов - поради short-circuit карактеристиката на `&&` операторот во Java, двата дела се сметаат за посебни атомски предикати)
  5. Проверката на финалниот резултат: `results.isEmpty()` (1 услов)

### Функција: `borrowBook`
* **Пресметка:** V(G) = 6 + 1 = **7**
* **Објаснување:** Во кодот постојат вкупно 6 атомски предикатни услови:
  1. Прв дел од почетната валидација: `title.isEmpty()` (1 услов)
  2. Втор дел од почетната валидација: `author.isEmpty()` (1 услов - поради `||` операторот со short-circuit евалуација)
  3. Проверката и итерацијата на циклусот `for (Book book : books)` (1 услов)
  4. Проверка на насловот на книгата: `book.getTitle().equalsIgnoreCase(title)` (1 услов)
  5. Проверка на авторот на книгата: `book.getAuthor().equalsIgnoreCase(author)` (1 услов)
  6. Проверка на моменталниот статус на книгата: `!book.isBorrowed()` (1 услов)

---

## 3. Тест случаи според Every Statement критериумот (`searchBookByTitle`)

За да се исполни **Every Statement** критериумот, потребно е секоја линија и наредба од функцијата да биде извршена барем еднаш низ тест случаите.

* **Минимален број на тест случаи:** Потребни се минимум **3 тест случаи** за целосно покривање на сите наредби и исклучоци.

### Табела на тест случаи и покриеност:

| Тест случај | Влезни параметри | Состојба на библиотека (Предуслов) | Покриени јазли од графот | Очекуван исход |
| :--- | :--- | :--- | :--- | :--- |
| **TC1** | `title = ""` | Празна или пополнета библиотека | Јазол 1 $\rightarrow$ Јазол 2 | Се фрла `IllegalArgumentException("Invalid title")` |
| **TC2** | `title = "Clean Code"` | Пополнета со книга "Clean Code" (`borrowed = false`) | Јазли 1, 3, 4, 5, 6, 7, 8, 10 | Успешно пронаоѓање и враќање на листата со пронајдени книги |
| **TC3** | `title = "Dune"` | Празна библиотека | Јазли 1, 3, 4, 8, 9 | Враќа вредност `null` бидејќи резултатот е празен |

---

## 4. Тест случаи според Every Branch критериумот (`borrowBook`)

За да се исполни **Every Branch** критериумот, потребно е да се извршат сите можни гранки (True и False насоки) од предикатните јазли во контролниот граф.

* **Минимален број на тест случаи:** Потребни се минимум **4 тест случаи**.

### Табела на тест случаи и покриеност:

| Тест случај | Влезни параметри | Состојба на библиотека (Предуслов) | Опис на покриени гранки / рабови во графот | Очекуван исход |
| :--- | :--- | :--- | :--- | :--- |
| **TC1** | `title = ""`, `author = "Martin"` | Ирелевантно | Патека True на почетната валидација ($1 \rightarrow 2$) | Се фрла `IllegalArgumentException` |
| **TC2** | `title = "Dune"`, `author = "Herbert"` | Празна библиотека | Патека False на валидација, Патека False на циклусот ($3 \rightarrow 10$) | Се фрла `RuntimeException("Book not found")` |
| **TC3** | `title = "Clean Code"`, `author = "Robert C. Martin"` | Пополнета со книга "Clean Code" (`borrowed = false`) | Патека True за пронаоѓање во циклус, Патека True за статус слободна ($5 \rightarrow 6 \rightarrow 8$) | Книгата успешно се означува како изнајмена (`borrowed = true`) |
| **TC4** | `title = "Clean Code"`, `author = "Robert C. Martin"` | Пополнета со книга "Clean Code" (`borrowed = true`) | Патека True за пронаоѓање во циклус, Патека False за статус слободна ($5 \rightarrow 7 \rightarrow 8$) | Се фрла `RuntimeException("Book is already borrowed.")` |

---

## 5. Тест случаи според Multiple Condition критериумот

Овој критериум налага евалуација на сите можни комбинации на вистинитосни вредности (True/False) за секој од поединечните атомски подуслови кои се дел од сложените логички изрази во кодот.

### Сложен услов 1: `if (title.isEmpty() || author.isEmpty())` во `borrowBook`
Поради логичкиот оператор `||` и неговата карактеристика за short-circuit евалуација, потребни се **3 тест случаи**:
1. **True || X** $\rightarrow$ Влез: `title = ""`, `author = "Joshua Bloch"`  
   *(Првиот услов е True, со што веднаш се крати изразот и се влегува во True гранката без да се проверува авторот).*
2. **False || True** $\rightarrow$ Влез: `title = "Effective Java"`, `author = ""`  
   *(Првиот услов е False, па се евалуира вториот кој е True, со што крајниот исход е True).*
3. **False || False** $\rightarrow$ Влез: `title = "Effective Java"`, `author = "Joshua Bloch"`  
   *(Двата услови се евалуираат како False, со што крајниот исход е False и кодот продолжува во извршување на циклусот).*

### Сложен услов 2: `if (book.getTitle().equalsIgnoreCase(title) && !book.isBorrowed())` во `searchBookByTitle`
Поради логичкиот оператор `&&` и неговата карактеристика за short-circuit евалуација, потребни се **3 тест случаи**:
1. **False && X** $\rightarrow$ Влез: Бараме наслов на книга што не постои во системот.  
   *(Името на книгата не се совпаѓа, првиот под-услов е False, па статусот на изнајмување воопшто не се проверува).*
2. **True && False** $\rightarrow$ Влез: Бараме книга која постои во системот, но истата е веќе изнајмена.  
   *(Името се совпаѓа [True], но статусот `!book.isBorrowed()` дава `!true = False`, па крајниот исход е False).*
3. **True && True** $\rightarrow$ Влез: Бараме книга која постои во системот и не е изнајмена.  
   *(Името се совпаѓа [True] и статусот `!book.isBorrowed()` дава `!false = True`, па крајниот исход е True и книгата се додава во листата со резултати).*