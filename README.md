# ⚠️ Muammo: Liskov Substitution Principle (LSP) Buzilishi

## 📚 Umumiy Ma'lumot

Bu loyiha **Liskov Substitution Principle (LSP)** buzilganda qanday muammolar paydo bo'lishini ko'rsatadi. LSP - SOLID printsiplaridan biri bo'lib, **noto'g'ri merosxo'rlik (inheritance)** dan kelib chiqadigan muammolarni oldini oladi.

## 🎯 Vaziyat

Qushlar (Birds) dasturini yaratyapmiz. Barcha qushlar uchuvchi deb o'ylab, `Bird` klassiga `fly()` metodini qo'shamiz. Ammo **Penguin (pingvin) ucha olmaydi!**

## 📁 Loyiha Strukturasi
```
java/
├── bird/
│   ├── Bird.java                    ← Asosiy klass
│   ├── Sparrow.java                 ← Uchuvchi qush
│   ├── Penguin.java                 ← ❌ MUAMMO: Ucha olmaydi!
│   └── exception/
│       └── CannotFlyException.java  ← Exception
└── Application.java
```

## 💻 Muammoli Kod

### 1️⃣ Bird Klassi (Parent)
```java
package bird;

import bird.exception.CannotFlyException;

public class Bird {
    protected String name;

    public Bird(String name) {
        this.name = name;
    }

    // ✅ Barcha qushlar uchishi mumkin deb o'ylangan
    public String fly() throws IllegalAccessException, CannotFlyException {
        return this.name + " is flying";
    }

    public String eat() {
        return this.name + " is eating";
    }
}
```

### 2️⃣ Sparrow Klassi (Ishlaydi)
```java
package bird;

public class Sparrow extends Bird {
    public Sparrow(String name) {
        super(name);
    }
    
    // ✅ Chumchuq ucha oladi, muammo yo'q
}
```

### 3️⃣ Penguin Klassi (❌ MUAMMO!)
```java
package bird;

import bird.exception.CannotFlyException;

public class Penguin extends Bird {
    public Penguin(String name) {
        super(name);
    }

    @Override
    public String fly() throws CannotFlyException {
        // ❌ Exception tashlanadi - bu LSP buzilishi!
        throw new CannotFlyException(this.name + " cannot fly");
    }
}
```

### 4️⃣ Application (Muammo namoyon bo'ladi)
```java
import bird.Penguin;
import bird.Sparrow;
import bird.exception.CannotFlyException;

public class Application {
    public static void main(String[] args) throws CannotFlyException {
        Sparrow sparrow = new Sparrow("Sparrow-Rico");
        System.out.println(sparrow.fly()); // ✅ Ishlaydi

        Penguin penguin = new Penguin("Penguin-Alpha");
        System.out.println(penguin.fly()); // ❌ Exception!
    }
}
```

## 🔴 Liskov Substitution Principle (LSP) Nima?

### Ta'rif:

> **"Agar S klass T klassning subklassi bo'lsa, T klassining obyektlarini S klassining obyektlari bilan almashtirish mumkin bo'lishi kerak, dasturning to'g'riligi buzilmasdan."**

### Oddiy tilda:
```
Agar Penguin Bird'dan meros olgan bo'lsa,
Bird ishlatilgan har qanday joyda Penguin ishlatish mumkin bo'lishi kerak,
hech qanday muammo yuzaga kelmasdan!
```

### Bizning holatda:
```java
Bird bird1 = new Sparrow("Chumchuq");
bird1.fly(); // ✅ Ishlaydi

Bird bird2 = new Penguin("Pingvin");
bird2.fly(); // ❌ Exception! - LSP BUZILGAN!
```

## 🔴 Muammolar Tahlili

### 1️⃣ **LSP Buzilishi - Asosiy Muammo**
```
┌─────────────────────────────────────────┐
│           Bird Klassi                    │
│  fly() → "is flying"                     │
└────────────┬────────────┬────────────────┘
             │            │
       ┌─────▼────┐  ┌────▼──────┐
       │ Sparrow  │  │  Penguin  │
       │ fly() ✅ │  │  fly() ❌ │ ← Exception!
       └──────────┘  └───────────┘

MUAMMO: Child klass parent klassning kontraktini buzadi!
```

**LSP talabi:**
- ✅ Child klass parent klassning barcha metodlarini to'liq bajarishi kerak
- ❌ Penguin `fly()` ni bajara olmaydi - Exception tashlanadi

### 2️⃣ **Substitution Imkonsiz (Almashtirish Mumkin Emas)**
```java
public void makeBirdsFly(Bird[] birds) {
    for (Bird bird : birds) {
        bird.fly(); // ❌ Agar Penguin bo'lsa, dastur buziladi!
    }
}

// Foydalanish:
Bird[] birds = {
    new Sparrow("Chumchuq"),
    new Penguin("Pingvin")  // ❌ Bu yerda dastur crash qiladi!
};

makeBirdsFly(birds);
```

**Muammo:** `Bird` kutilgan joyda `Penguin` ishlatib bo'lmaydi!

### 3️⃣ **Qattiq Ierarxiya (Rigid Hierarchy)**
```
Bird (fly, eat)
  ├── Sparrow ✅
  ├── Penguin ❌ (fly qila olmaydi)
  ├── Ostrich ❌ (fly qila olmaydi)
  ├── Emu ❌ (fly qila olmaydi)
  └── Chicken ❌ (fly qila olmaydi, lekin qisqa masofaga sakraydi)

MUAMMO: Ko'plab qushlar ucha olmaydi!
```

### 4️⃣ **Yangi Xatti-Harakatlar Qo'shish Muammosi**

Pingvinlar **suzadi**, lekin Bird klassida `swim()` yo'q:
```java
// ❌ Suzish xatti-harakatini qayerga qo'shish kerak?

// Variant 1: Bird ga qo'shish?
public class Bird {
    public String swim() { } // ❌ Barcha qushlar suzmaydi!
}

// Variant 2: Penguin ga qo'shish?
public class Penguin extends Bird {
    public String swim() { } // ✅ Lekin polymorphism ishlamaydi
}

// ❌ Bird tipidagi o'zgaruvchi orqali swim() chaqirib bo'lmaydi:
Bird penguin = new Penguin("Alpha");
penguin.swim(); // ❌ Compile error!
```

### 5️⃣ **Exception Handling Murakkablashadi**
```java
public void handleBirds(List<Bird> birds) {
    for (Bird bird : birds) {
        try {
            System.out.println(bird.fly());
        } catch (CannotFlyException e) {
            // ❌ Har safar exception tekshirish kerak
            // ❌ Bu parent klassning kontraktiga zid
            System.out.println(e.getMessage());
        }
    }
}
```

**Muammo:** Client kod har doim exception ni kutishi kerak!

### 6️⃣ **Mantiqiy Nomuvofiqlik**
```java
Penguin penguin = new Penguin("Pingvin");

// Pingvin Bird, lekin ucha olmaydi?
// Bu mantiqan noto'g'ri model!

if (penguin instanceof Bird) {
    // Bird bo'lsa, ucha oladi deb kutiladi
    penguin.fly(); // ❌ Lekin aslida exception!
}
```

## 📊 Muammolar Jadvali

| # | Muammo | Ta'siri | Og'irligi |
|---|--------|---------|-----------|
| 1 | LSP buzilishi | Parent o'rniga child ishlatib bo'lmaydi | 🔴 Juda yuqori |
| 2 | Substitution imkonsiz | Polymorphism ishlamaydi | 🔴 Juda yuqori |
| 3 | Qattiq ierarxiya | Yangi qush qo'shish qiyin | 🔴 Yuqori |
| 4 | Yangi xatti-harakatlar qo'shish muammosi | Kod murakkablashadi | 🟠 O'rta |
| 5 | Exception handling | Har doim try-catch kerak | 🟠 O'rta |
| 6 | Mantiqiy nomuvofiqlik | Model noto'g'ri | 🟡 Past |

## 🔥 Real Hayot Misoli

### Muammo Kengayadi:
```java
// ❌ Ko'plab qushlar ucha olmaydi:

public class Ostrich extends Bird {
    @Override
    public String fly() throws CannotFlyException {
        throw new CannotFlyException("Ostrich cannot fly");
    }
}

public class Emu extends Bird {
    @Override
    public String fly() throws CannotFlyException {
        throw new CannotFlyException("Emu cannot fly");
    }
}

public class Kiwi extends Bird {
    @Override
    public String fly() throws CannotFlyException {
        throw new CannotFlyException("Kiwi cannot fly");
    }
}

// ❌ Har bir qush uchun bir xil exception!
// ❌ Bu noto'g'ri dizayn belgisi!
```

### Client Kod Muammosi:
```java
public class BirdSanctuary {
    public void releaseAllBirds(List<Bird> birds) {
        for (Bird bird : birds) {
            try {
                bird.fly(); // Ko'kka uchirish
            } catch (CannotFlyException e) {
                // ❌ Ba'zi qushlar ucha olmaydi
                // Ular bilan nima qilish kerak?
                // Yerda qoldirish? Boshqa joyga qo'yish?
                System.out.println(e.getMessage());
            }
        }
    }
}
```

## 💡 LSP Buzilishining Belgilari

### 🚨 Quyidagi holatlar LSP buzilishini ko'rsatadi:

1. **Exception Tashlash**
```java
   // ❌ Parent metod exception tashlamaydi, lekin child tashlaydi
   @Override
   public String fly() throws CannotFlyException { ... }
```

2. **Bo'sh Metod (Empty Method)**
```java
   // ❌ Child metod hech narsa qilmaydi
   @Override
   public String fly() {
       return ""; // Yoki null
   }
```

3. **Unsupported Operation**
```java
   // ❌ Qo'llab-quvvatlanmaydigan operatsiya
   @Override
   public String fly() {
       throw new UnsupportedOperationException();
   }
```

4. **Prekonditsiya Kuchaytirilgan**
```java
   // Parent: har qanday Bird ucha oladi
   // Child: faqat oziq-ovqat yegandan keyin ucha oladi ❌
```

5. **Postkonditsiya Zaiflashtirilgan**
```java
   // Parent: 100% uchadi
   // Child: 0% uchadi (exception) ❌
```

## 🎯 Noto'g'ri Dizayn Sabablari

### Nima uchun bu muammo paydo bo'ldi?
```
1. ❌ "IS-A" munosabatini noto'g'ri tushunish
   - "Penguin IS-A Bird" deb o'yladik
   - Lekin xatti-harakat jihatidan to'g'ri emas!

2. ❌ Umumiy xususiyatga haddan tashqari e'tibor
   - "Barcha qushlar uchadi" deb taxmin qildik
   - Haqiqatda ko'plab qushlar ucha olmaydi

3. ❌ Implementation Inheritance
   - Meros faqat kod qayta ishlatish uchun ishlatildi
   - Mantiqiy munosabat e'tiborga olinmadi

4. ❌ Kelajakni hisobga olmadik
   - Faqat uchuvchi qushlarni o'yladik
   - Uchmaydigan qushlarni unutdik
```

## 💡 Qanday Tuzatish Kerak?

### ✅ Yechim 1: Kompozitsiya (Composition over Inheritance)
```java
// Xatti-harakatlarni interfeys qilish
public interface Flyable {
    String fly();
}

public interface Swimmable {
    String swim();
}

public class Bird {
    protected String name;
    
    public Bird(String name) {
        this.name = name;
    }
    
    public String eat() {
        return this.name + " is eating";
    }
}

// Sparrow uchadi
public class Sparrow extends Bird implements Flyable {
    public Sparrow(String name) {
        super(name);
    }
    
    @Override
    public String fly() {
        return this.name + " is flying";
    }
}

// Penguin suzadi
public class Penguin extends Bird implements Swimmable {
    public Penguin(String name) {
        super(name);
    }
    
    @Override
    public String swim() {
        return this.name + " is swimming";
    }
}
```

### ✅ Yechim 2: Ierarxiyani Qayta Tuzish
```java
public abstract class Bird {
    protected String name;
    
    public Bird(String name) {
        this.name = name;
    }
    
    public String eat() {
        return this.name + " is eating";
    }
}

// Uchuvchi qushlar
public abstract class FlyingBird extends Bird {
    public FlyingBird(String name) {
        super(name);
    }
    
    public String fly() {
        return this.name + " is flying";
    }
}

// Uchmaydigan qushlar
public abstract class FlightlessBird extends Bird {
    public FlightlessBird(String name) {
        super(name);
    }
}

// Implementatsiyalar
public class Sparrow extends FlyingBird {
    public Sparrow(String name) {
        super(name);
    }
}

public class Penguin extends FlightlessBird {
    public Penguin(String name) {
        super(name);
    }
    
    public String swim() {
        return this.name + " is swimming";
    }
}
```

## 📈 Taqqoslash

| Xususiyat | LSP buzilgan (Muammo) | LSP to'g'ri (Yechim) |
|-----------|----------------------|----------------------|
| Substitution | ❌ Mumkin emas | ✅ Mumkin |
| Exception | ❌ Har doim kerak | ✅ Kerak emas |
| Polymorphism | ❌ Ishlamaydi | ✅ To'liq ishlaydi |
| Mantiqiy model | ❌ Noto'g'ri | ✅ To'g'ri |
| Kengaytirish | ❌ Qiyin | ✅ Oson |
| Yangi xatti-harakatlar | ❌ Qo'shish muammoli | ✅ Oson qo'shiladi |

## 🎓 O'rganish Uchun Savollar

1. **LSP nimani ta'minlaydi?**
    - Javob: Parent o'rniga child ishlatish mumkinligini

2. **Nima uchun Penguin Bird'dan meros olmasligi kerak?**
    - Javob: Chunki u fly() metodini to'liq bajara olmaydi

3. **Exception tashlash nima uchun LSP buzilishi?**
    - Javob: Parent kontrakti exception tashlamaydi, child buzdi

4. **"IS-A" munosabati doim meros bildirishi kerakmi?**
    - Javob: Yo'q! Xatti-harakat ham muhim, faqat nom emas

5. **Composition over Inheritance nima?**
    - Javob: Meros o'rniga interfeys va kompozitsiya ishlatish

## 🚨 Xulosa

Bu loyiha **LSP buzilishi** muammosini ko'rsatadi:
```
❌ Penguin Bird'dan meros oladi, lekin ucha olmaydi
❌ Parent o'rniga child ishlatib bo'lmaydi (Substitution impossible)
❌ Polymorphism ishlamaydi
❌ Exception handling har doim kerak
❌ Qattiq ierarxiya - yangi qush qo'shish qiyin
❌ Mantiqiy model noto'g'ri
```

### Asosiy Saboqlar:

1. **Meros - bu faqat kod qayta ishlatish emas!**
    - Mantiqiy "IS-A" munosabati bo'lishi kerak
    - Xatti-harakat ham mos kelishi kerak

2. **LSP - SOLID ning muhim qismi**
    - Parent o'rniga child ishlashi SHART
    - Aks holda polymorphism buziladi

3. **"Composition over Inheritance"**
    - Interface va kompozitsiya ko'pincha yaxshiroq
    - Moslashuvchanlik yuqori

4. **Kelajakni o'ylang**
    - Har doim exception case'larni hisobga oling
    - Uchmaydigan qushlar, suzmaydigan baliqlar, ...

---

**Eslatma:** Bu kod **ANTI-PATTERN** namunasi. Haqiqiy loyihalarda LSP printsipiga amal qilish SHART!

**Keyingi qadam:** LSP ga mos dizayn yaratish (Interface Segregation va Composition)