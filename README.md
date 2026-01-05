# ✅ Yechim: Composition va Strategy Pattern

## 📚 Umumiy Ma'lumot

Bu loyiha **LSP (Liskov Substitution Principle)** muammosini **Composition** va **Strategy Pattern** yordamida qanday hal qilishni ko'rsatadi. Bu yondashuv **"Composition over Inheritance"** printsipiga asoslangan.

## 🎯 Asosiy Fikr
```
❌ Meros (Inheritance): "Bird IS-A Flyable"
✅ Kompozitsiya (Composition): "Bird HAS-A FlyBehavior"
```

Biz qushga xatti-harakatlarni **meros orqali emas**, balki **tashqaridan beramiz** (inject qilamiz).

## 📁 Loyiha Strukturasi
```
Yechim/
├── Behaviors/
│   ├── FlyBehavior.java        ← Uchish interfeysi
│   ├── EatBehavior.java        ← Yeyish interfeysi
│   ├── SwimBehavior.java       ← Suzish interfeysi
│   ├── CanFly.java             ← Ucha oladi
│   ├── CannotFly.java          ← Ucha olmaydi
│   ├── CanEat.java             ← Yey oladi
│   ├── CanSwim.java            ← Suza oladi
│   └── CannotSwim.java         ← Suza olmaydi
├── BetterBird.java             ← Yangi qush klassi
└── Main.java                   ← Demo
```

## 💻 Yechim Kodi

### 1️⃣ Xatti-Harakat Interfeyslari
```java
// Uchish xatti-harakati
interface FlyBehavior {
    String fly(String name);
}

// Yeyish xatti-harakati
interface EatBehavior {
    String eat(String name);
}

// Suzish xatti-harakati
interface SwimBehavior {
    String swim(String name);
}
```

**Maqsad:** Har bir xatti-harakatni alohida interfeys qilish.

### 2️⃣ Konkret Xatti-Harakatlar (Strategy'lar)

#### Uchish Strategiyalari:
```java
// Ucha oladigan qushlar uchun
class CanFly implements FlyBehavior {
    @Override
    public String fly(String name) {
        return name + " is flying";
    }
}

// Ucha olmaydigan qushlar uchun
class CannotFly implements FlyBehavior {
    @Override
    public String fly(String name) {
        return name + " cannot fly";
    }
}
```

#### Yeyish Strategiyasi:
```java
// Barcha qushlar yeydi
class CanEat implements EatBehavior {
    @Override
    public String eat(String name) {
        return name + " is eating";
    }
}
```

#### Suzish Strategiyalari:
```java
// Suza oladigan qushlar uchun
class CanSwim implements SwimBehavior {
    @Override
    public String swim(String name) {
        return name + " is swimming";
    }
}

// Suza olmaydigan qushlar uchun
class CannotSwim implements SwimBehavior {
    @Override
    public String swim(String name) {
        return name + " cannot swim";
    }
}
```

### 3️⃣ BetterBird Klassi (Kompozitsiya)
```java
class BetterBird {
    private String name;
    
    // ✅ Xatti-harakatlar tashqaridan beriladi (composition)
    private FlyBehavior flyBehavior;
    private EatBehavior eatBehavior;
    private SwimBehavior swimBehavior;
    
    // Constructor - xatti-harakatlarni qabul qiladi
    public BetterBird(String name, 
                      FlyBehavior flyBehavior,
                      EatBehavior eatBehavior, 
                      SwimBehavior swimBehavior) {
        this.name = name;
        this.flyBehavior = flyBehavior;
        this.eatBehavior = eatBehavior;
        this.swimBehavior = swimBehavior;
    }
    
    // Xatti-harakatlarni bajarish (delegation)
    public String fly() {
        return flyBehavior.fly(name);
    }
    
    public String eat() {
        return eatBehavior.eat(name);
    }
    
    public String swim() {
        return swimBehavior.swim(name);
    }
    
    // ✅ Runtime'da xatti-harakatni o'zgartirish!
    public void setFlyBehavior(FlyBehavior flyBehavior) {
        this.flyBehavior = flyBehavior;
    }
}
```

### 4️⃣ Main Klassi - Muammo va Yechim Taqqoslash
```java
public class Main {
    public static void main(String[] args) {
        System.out.println("=== MEROS MUAMMOSI (INHERITANCE PROBLEM) ===");
        
        // ❌ Eski yondashuv - meros
        Bird sparrow = new Sparrow("Sparrow");
        Bird penguin = new Penguin("Penguin");
        
        System.out.println(sparrow.fly());  // ✅ Ishlaydi
        System.out.println(sparrow.eat());  // ✅ Ishlaydi
        
        System.out.println(penguin.eat());  // ✅ Ishlaydi
        try {
            System.out.println(penguin.fly());  // ❌ EXCEPTION!
        } catch (UnsupportedOperationException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ❌ LSP Buzilishi - Penguin ni Bird o'rnida ishlatib bo'lmaydi
        // processBird(penguin);  // Crash qiladi!
        
        System.out.println("\n=== KOMPOZITSIYA YECHIMI (COMPOSITION SOLUTION) ===");
        
        // ✅ Yangi yondashuv - kompozitsiya
        BetterBird sparrow2 = new BetterBird("Sparrow", 
            new CanFly(),       // Ucha oladi
            new CanEat(),       // Yey oladi
            new CannotSwim()    // Suza olmaydi
        );
        
        BetterBird penguin2 = new BetterBird("Penguin", 
            new CannotFly(),    // Ucha olmaydi
            new CanEat(),       // Yey oladi
            new CanSwim()       // Suza oladi
        );
        
        BetterBird duck = new BetterBird("Duck", 
            new CanFly(),       // Ucha oladi
            new CanEat(),       // Yey oladi
            new CanSwim()       // Suza oladi
        );
        
        System.out.println(sparrow2.fly());    // ✅ Can fly
        System.out.println(penguin2.fly());    // ✅ Cannot fly (graceful, no exception)
        System.out.println(penguin2.swim());   // ✅ Can swim
        System.out.println(duck.fly());        // ✅ Can fly
        System.out.println(duck.swim());       // ✅ Can swim
        
        System.out.println("\n=== AFZALLIKLAR (BENEFITS) ===");
        System.out.println("1. Moslashuvchan - xatti-harakatlarni aralashtirish mumkin");
        System.out.println("2. Runtime exception yo'q");
        System.out.println("3. LSP ga mos - barcha qushlar bashorat qilinadigan");
        System.out.println("4. Yangi xatti-harakat qo'shish oson");
        System.out.println("5. Runtime'da xatti-harakatni o'zgartirish mumkin");
        
        // ✅ Runtime'da xatti-harakatni o'zgartirish
        System.out.println("\n=== RUNTIME O'ZGARTIRISH ===");
        System.out.println("Chumchuq qanotini sindirdi:");
        sparrow2.setFlyBehavior(new CannotFly());
        System.out.println(sparrow2.fly());  // Endi ucha olmaydi
    }
    
    // ❌ Bu metod barcha qushlar ucha oladi deb taxmin qiladi
    // Penguin bilan crash qiladi!
    static void processBird(Bird bird) {
        System.out.println(bird.fly());  // Barcha qushlar ucha oladi deb o'ylaydi
    }
}
```

## 🎨 Vizual Taqqoslash

### ❌ Meros Yondashuvi (Muammo):
```
            ┌─────────┐
            │  Bird   │
            │ fly()   │
            │ eat()   │
            └────┬────┘
                 │
        ┌────────┴────────┐
        │                 │
   ┌────▼────┐      ┌────▼────┐
   │ Sparrow │      │ Penguin │
   │ fly()✅ │      │ fly()❌ │ ← Exception!
   └─────────┘      │ swim()  │
                    └─────────┘

MUAMMO:
- Penguin Bird'dan meros oladi
- Lekin fly() ishlamaydi
- LSP buzilgan!
```

### ✅ Kompozitsiya Yondashuvi (Yechim):
```
┌──────────────┐
│  BetterBird  │
├──────────────┤
│ - name       │
│ - flyBehavior│ ───────► interface FlyBehavior
│ - eatBehavior│ ───────► interface EatBehavior
│ - swimBehavior│ ──────► interface SwimBehavior
└──────────────┘
                              │
                    ┌─────────┴─────────┐
                    │                   │
              ┌─────▼─────┐      ┌─────▼──────┐
              │  CanFly   │      │ CannotFly  │
              └───────────┘      └────────────┘

Sparrow = BetterBird(CanFly, CanEat, CannotSwim)
Penguin = BetterBird(CannotFly, CanEat, CanSwim)
Duck    = BetterBird(CanFly, CanEat, CanSwim)

YECHIM:
- Qush xatti-harakatlarni "egalaydi"
- Istalgan kombinatsiya mumkin
- LSP bajariladi!
```

## 🔑 Strategy Pattern Nima?

### Ta'rif:

> **Strategy Pattern** - bu xatti-harakatlarni alohida interfeys qilib, runtime'da almashtirib turish imkonini beruvchi dizayn pattern.

### Komponentlar:
```
1. Strategy Interface (FlyBehavior) - xatti-harakat interfeysi
2. Concrete Strategies (CanFly, CannotFly) - konkret implementatsiyalar
3. Context (BetterBird) - strategiyalardan foydalanadigan klass
```

### Ishlash Printsipi:
```java
// 1. Strategiya yaratish
FlyBehavior canFly = new CanFly();

// 2. Context'ga berish
BetterBird bird = new BetterBird("Chumchuq", canFly, ...);

// 3. Strategiyani bajarish
bird.fly(); // canFly.fly("Chumchuq") chaqiriladi

// 4. Runtime'da o'zgartirish
bird.setFlyBehavior(new CannotFly());
bird.fly(); // Endi boshqacha ishlaydi!
```

## 📊 Afzalliklar Taqqoslash

| Xususiyat | Meros (Muammo) | Kompozitsiya (Yechim) |
|-----------|----------------|----------------------|
| **LSP** | ❌ Buzilgan | ✅ Bajariladi |
| **Exception** | ❌ Har doim kerak | ✅ Kerak emas |
| **Moslashuvchanlik** | ❌ Qattiq | ✅ Juda yuqori |
| **Runtime o'zgartirish** | ❌ Mumkin emas | ✅ Mumkin |
| **Yangi xatti-harakat** | ❌ Qiyin qo'shish | ✅ Oson qo'shish |
| **Kod qayta ishlatish** | 🟠 O'rtacha | ✅ Yuqori |
| **Test qilish** | ❌ Qiyin | ✅ Oson |
| **Tushunarlilik** | 🟠 O'rtacha | ✅ Aniq |

## 🎯 Kompozitsiyaning Afzalliklari

### 1️⃣ **Moslashuvchanlik**
```java
// Istalgan kombinatsiya!
BetterBird mysterBird = new BetterBird("Mystery",
    new CanFly(),        // Ucha oladi
    new CanEat(),        // Yey oladi
    new CanSwim()        // Suza ham oladi
);

// Yoki:
BetterBird weirdBird = new BetterBird("Weird",
    new CannotFly(),     // Ucha olmaydi
    new CanEat(),        // Yey oladi
    new CanSwim()        // Lekin suza oladi
);

// ✅ Har qanday kombinatsiya mumkin!
```

### 2️⃣ **Runtime O'zgartirish**
```java
BetterBird sparrow = new BetterBird("Sparrow", 
    new CanFly(), new CanEat(), new CannotSwim());

System.out.println(sparrow.fly()); // "Sparrow is flying"

// Qanotini sindirdi!
sparrow.setFlyBehavior(new CannotFly());

System.out.println(sparrow.fly()); // "Sparrow cannot fly"

// ✅ Dastur davomida o'zgarishi mumkin!
```

### 3️⃣ **Exception Yo'q**
```java
// ❌ Eski yondashuv:
try {
    penguin.fly(); // Exception!
} catch (Exception e) {
    // Handle...
}

// ✅ Yangi yondashuv:
penguin2.fly(); // "Penguin cannot fly" - graceful!
// Exception yo'q, oddiy string qaytadi
```

### 4️⃣ **Yangi Xatti-Harakat Qo'shish Oson**
```java
// Yangi xatti-harakat: Yugurishni qo'shamiz

interface RunBehavior {
    String run(String name);
}

class CanRun implements RunBehavior {
    @Override
    public String run(String name) {
        return name + " is running";
    }
}

class CannotRun implements RunBehavior {
    @Override
    public String run(String name) {
        return name + " cannot run";
    }
}

// BetterBird'ga qo'shish:
class BetterBird {
    // ...
    private RunBehavior runBehavior;
    
    public String run() {
        return runBehavior.run(name);
    }
}

// ✅ Faqat yangi interfeys va implementatsiya!
// ✅ Mavjud kod o'zgarmaydi!
```

### 5️⃣ **Test Qilish Oson**
```java
// Mock behavior yaratish oson:
class MockFlyBehavior implements FlyBehavior {
    @Override
    public String fly(String name) {
        return "MOCK: " + name + " flying";
    }
}

@Test
public void testBirdFlying() {
    FlyBehavior mockFly = new MockFlyBehavior();
    BetterBird bird = new BetterBird("Test", mockFly, ...);
    
    assertEquals("MOCK: Test flying", bird.fly());
    // ✅ Xatti-harakatni alohida test qildik!
}
```

## 🔥 Real Hayot Misollari

### Misol 1: O'rdak (Duck)
```java
// O'rdak: ucha oladi, suza oladi, yey oladi
BetterBird duck = new BetterBird("Duck",
    new CanFly(),
    new CanEat(),
    new CanSwim()
);

System.out.println(duck.fly());   // "Duck is flying"
System.out.println(duck.swim());  // "Duck is swimming"
System.out.println(duck.eat());   // "Duck is eating"

// ✅ Har bir xatti-harakat mustaqil ishlaydi!
```

### Misol 2: Tuyaqush (Ostrich)
```java
// Tuyaqush: ucha olmaydi, suza olmaydi, lekin yey oladi
BetterBird ostrich = new BetterBird("Ostrich",
    new CannotFly(),
    new CanEat(),
    new CannotSwim()
);

System.out.println(ostrich.fly());   // "Ostrich cannot fly"
System.out.println(ostrich.swim());  // "Ostrich cannot swim"
System.out.println(ostrich.eat());   // "Ostrich is eating"

// ✅ Exception yo'q, hammasi graceful!
```

### Misol 3: Jarohatlangan Qush
```java
// Sog' chumchuq
BetterBird sparrow = new BetterBird("Sparrow",
    new CanFly(), new CanEat(), new CannotSwim());

System.out.println(sparrow.fly()); // "Sparrow is flying"

// Jarohat oldi, ucha olmaydi
sparrow.setFlyBehavior(new CannotFly());
System.out.println(sparrow.fly()); // "Sparrow cannot fly"

// Sog'aydi, yana ucha oladi
sparrow.setFlyBehavior(new CanFly());
System.out.println(sparrow.fly()); // "Sparrow is flying"

// ✅ Runtime'da holat o'zgaradi!
```

## 📚 Design Printsiplari

### 1. **Encapsulate What Varies**
```java
// ✅ O'zgaruvchan qismlar (xatti-harakatlar) alohida
interface FlyBehavior { ... }
interface SwimBehavior { ... }

// ✅ Doimiy qismlar (qush) alohida
class BetterBird { ... }
```

### 2. **Composition Over Inheritance**
```java
// ❌ Meros: Bird IS-A Flyable
class Bird extends Flyable { }

// ✅ Kompozitsiya: Bird HAS-A FlyBehavior
class Bird {
    private FlyBehavior flyBehavior;
}
```

### 3. **Program to an Interface, Not an Implementation**
```java
// ❌ Konkret klassga bog'lanish
class Bird {
    private CanFly flyBehavior; // Konkret klass
}

// ✅ Interfeys'ga bog'lanish
class Bird {
    private FlyBehavior flyBehavior; // Interfeys
}
```

### 4. **Open/Closed Principle**
```java
// ✅ Yangi xatti-harakat qo'shish uchun mavjud kodni o'zgartirish kerak emas
class CanGlide implements FlyBehavior {
    @Override
    public String fly(String name) {
        return name + " is gliding";
    }
}

// Tayyor! BetterBird o'zgarmadi!
```

### 5. **Dependency Inversion Principle**
```java
// ✅ BetterBird konkret klassga emas, interfeys'ga bog'langan
class BetterBird {
    private FlyBehavior flyBehavior; // Abstraktsiya
    
    // Konkret implementatsiya tashqaridan beriladi (injection)
    public BetterBird(..., FlyBehavior flyBehavior, ...) {
        this.flyBehavior = flyBehavior;
    }
}
```

## 🎓 O'rganish Uchun Savollar

### Asosiy Tushunchalar:

1. **Strategy Pattern nima?**
    - Javob: Xatti-harakatlarni interfeys qilib, runtime'da almashtirish

2. **Kompozitsiya va meros orasidagi farq?**
    - Meros: IS-A (bu yerda extends)
    - Kompozitsiya: HAS-A (bu yerda private field)

3. **Nima uchun kompozitsiya yaxshiroq?**
    - Moslashuvchan, runtime o'zgartirish, LSP bajariladi

### Amaliy Savollar:

4. **Yangi RunBehavior qo'shish uchun nima qilish kerak?**
    - Interfeys yaratish
    - Implementatsiya qilish (CanRun, CannotRun)
    - BetterBird'ga qo'shish

5. **Runtime'da xatti-harakatni qanday o'zgartirish mumkin?**
    - Setter metod orqali: `bird.setFlyBehavior(new CanFly())`

6. **Bu yondashuv LSP ni qanday bajaradi?**
    - Barcha BetterBird'lar bir xil interfeys'ga ega
    - Exception tashlanmaydi
    - Har qanday BetterBird bir xil ishlatiladi

## 🚀 Keyingi Qadamlar

### Qo'shimcha Xatti-Harakatlar:
```java
// 1. Singing (qo'shiq aytish)
interface SingBehavior {
    String sing(String name);
}

// 2. Diving (suvga cho'mish)
interface DiveBehavior {
    String dive(String name);
}

// 3. Building nests (uya yasash)
interface NestBehavior {
    String buildNest(String name);
}
```

### Advanced Patterns:

- **Factory Pattern**: BetterBird yaratishni soddalashtirish
- **Decorator Pattern**: Qo'shimcha funksiyalar qo'shish
- **Observer Pattern**: Xatti-harakat o'zgarganda xabar berish

## 🏆 Xulosa

### Asosiy Yutuqlar:
```
✅ LSP bajariladi - barcha qushlar bir xil ishlaydi
✅ Exception yo'q - graceful handling
✅ Moslashuvchanlik yuqori - istalgan kombinatsiya
✅ Runtime o'zgartirish - dinamik xatti-harakat
✅ Yangi xatti-harakat qo'shish oson - Open/Closed
✅ Test qilish oson - Mock'lar
✅ Kod qayta ishlatish - Strategy'lar
```

### Design Printsiplari:
```
✅ Encapsulate What Varies
✅ Composition Over Inheritance
✅ Program to Interface
✅ Open/Closed Principle
✅ Dependency Inversion
```

### Strategy Pattern:
```
✅ Xatti-harakatlarni alohida interfeys qilish
✅ Konkret implementatsiyalar yaratish
✅ Context'da (BetterBird) ulardan foydalanish
✅ Runtime'da almashtirib turish
```

---

**Muhim:** Bu **BEST PRACTICE** namunasi! Haqiqiy loyihalarda kompozitsiya va strategy pattern'dan foydalaning!

**Taqqoslash:** [Muammo](muammo_readme.md) vs **Yechim** (bu hujjat) - farqni his qiling! 🚀