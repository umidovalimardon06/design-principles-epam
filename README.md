# Loose Coupling (Bo'sh Bog'lanish) - Hujjatlashtirish

## Loyiha Strukturasi

```
java/
├── databases/
│   ├── Database.java (Interface)
│   ├── Oracle.java
│   └── Postgresql.java
├── service/
│   └── UserService.java
└── Application.java
```

---

## 1. Database Interface

**Fayl:** `databases/Database.java`

**Maqsad:** Barcha database implementatsiyalari uchun umumiy shartnoma (contract) yaratish.

```java
package databases;

public interface Database {
    void connect();
    void saveData(String data);
}
```

**Tushuntirish:**
- `Database` - bu interface, ya'ni faqat metodlar imzosi (signature)
- Barcha database classlari bu interfaceni implement qilishi kerak
- Bu abstraction layer yaratadi va loose coupling ta'minlaydi

---

## 2. Oracle Database Implementation

**Fayl:** `databases/Oracle.java`

```java
package databases;

public class Oracle implements Database {
    
    @Override
    public void connect() {
        System.out.println("Connected to Oracle");
    }
    
    @Override
    public void saveData(String data) {
        System.out.println(data + " saved to Oracle");
    }
}
```

**Tushuntirish:**
- `Oracle` classi `Database` interfaceni implement qiladi
- `@Override` - interface metodlarini amalga oshirish
- Oracle ga xos bo'lgan connection va save logikasi

---

## 3. PostgreSQL Database Implementation

**Fayl:** `databases/Postgresql.java`

```java
package databases;

public class Postgresql implements Database {
    
    @Override
    public void connect() {
        System.out.println("Connected to Postgresql");
    }
    
    @Override
    public void saveData(String data) {
        System.out.println(data + " saved to Postgresql");
    }
}
```

**Tushuntirish:**
- `Postgresql` ham `Database` interfaceni implement qiladi
- Bir xil metodlar, lekin har xil implementation
- PostgreSQL ga xos logika

---

## 4. UserService Class

**Fayl:** `service/UserService.java`

```java
package service;

import databases.Database;

public class UserService {
    private Database database;
    
    // Dependency Injection orqali
    public UserService(Database database) {
        this.database = database;
    }
    
    public void saveUser(String name) {
        database.connect();
        database.saveData(name);
        System.out.println(name + " saved");
    }
}
```

**Muhim Nuqtalar:**

1. **Loose Coupling:**
    - `UserService` konkret `Oracle` yoki `Postgresql` ga bog'lanmagan
    - Faqat `Database` interface ga bog'langan
    - Har qanday `Database` implementation qabul qiladi

2. **Dependency Injection:**
    - Constructor orqali database obyekti qabul qilinadi
    - `UserService` o'zi database yaratmaydi
    - Tashqaridan beriladi - bu flexibility beradi

3. **Afzalliklari:**
    - Kodni o'zgartirmasdan turli databaselar ishlatish mumkin
    - Test qilish oson (mock database yaratish mumkin)
    - Kodni qayta ishlatish oson

---

## 5. Application Class (Asosiy Dastur)

**Fayl:** `Application.java`

```java
import databases.Database;
import databases.Oracle;
import databases.Postgresql;
import service.UserService;

public class Application {
    public static void main(String[] args) {
        
        // Oracle database bilan
        Database database = new Oracle();
        UserService userService = new UserService(database);
        userService.saveUser("Sam Altman");
        
        // Postgresql database bilan
        Database database2 = new Postgresql();
        UserService userService2 = new UserService(database2);
        userService2.saveUser("Alex Frid");
    }
}
```

**DIQQAT:** Kodingizda kichik xatolik bor:

```java
// NOTO'G'RI:
UserService userService2 = new UserService(database);  // database o'rniga

// TO'G'RI:
UserService userService2 = new UserService(database2); // database2 bo'lishi kerak
```

---

## Qanday Ishlaydi?

### 1-qator: Oracle bilan ishlash
```
Database database = new Oracle();           // Oracle obyekti yaratildi
UserService userService = new UserService(database); // Inject qilindi
userService.saveUser("Sam Altman");         // Ishlatildi
```

**Chiqish:**
```
Connected to Oracle
Sam Altman saved to Oracle
Sam Altman saved
```

### 2-qator: Postgresql bilan ishlash
```
Database database2 = new Postgresql();      // Postgresql obyekti
UserService userService2 = new UserService(database2); // Inject qilindi
userService2.saveUser("Alex Frid");         // Ishlatildi
```

**Chiqish:**
```
Connected to Postgresql
Alex Frid saved to Postgresql
Alex Frid saved
```

---

## Loose Coupling Afzalliklari

### ✅ 1. Flexibility (Moslashuvchanlik)
```java
// Osongina database almashtiramiz
Database db = new Oracle();    // Bugun Oracle
// Database db = new Postgresql(); // Ertaga Postgresql
// Database db = new MongoDB();    // Keyinroq MongoDB

UserService service = new UserService(db);
```

### ✅ 2. Test Qilish Oson
```java
// Test uchun fake database
class FakeDatabase implements Database {
    public void connect() { }
    public void saveData(String data) {
        System.out.println("Test: " + data);
    }
}

Database testDb = new FakeDatabase();
UserService service = new UserService(testDb);
service.saveUser("Test User"); // Haqiqiy database kerak emas
```

### ✅ 3. Kodni O'zgartirish Kerak Emas
- `UserService` kodi o'zgarmaydi
- Yangi database qo'shsak ham `UserService` ishlay beradi
- Faqat yangi implementation yaratamiz

### ✅ 4. SOLID Printsiplar
- **D** - Dependency Inversion Principle ✓
- **O** - Open/Closed Principle ✓
- **L** - Liskov Substitution Principle ✓

---

## Kengaytirish (Yangi Database Qo'shish)

Agar MongoDB qo'shmoqchi bo'lsak:

```java
package databases;

public class MongoDB implements Database {
    
    @Override
    public void connect() {
        System.out.println("Connected to MongoDB");
    }
    
    @Override
    public void saveData(String data) {
        System.out.println(data + " saved to MongoDB");
    }
}
```

Va ishlatamiz:
```java
Database db = new MongoDB();
UserService service = new UserService(db);
service.saveUser("New User");
```

**Muhim:** `UserService` kodini o'zgartirmasdan yangi database qo'shdik!

---

## Design Pattern

Bu loyihada qo'llangan patternlar:

1. **Dependency Injection (DI)** - Constructor Injection
2. **Strategy Pattern** - Turli database strategiyalari
3. **Interface Segregation** - Database interface orqali ajratish

---

## Xulosa

**Tight Coupling (Yomon):**
```java
class UserService {
    private Oracle oracle = new Oracle(); // Qattiq bog'langan
}
```

**Loose Coupling (Yaxshi):**
```java
class UserService {
    private Database database; // Interface ga bog'langan
    
    public UserService(Database database) {
        this.database = database; // Inject qilinadi
    }
}
```

**Natija:** Kod flexible, test qilinadigan va kengaytiriladigan bo'ladi!