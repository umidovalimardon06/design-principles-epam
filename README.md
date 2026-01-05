# Encapsulate What Varies - Factory Pattern Demonstratsiyasi

## 📚 Umumiy Ma'lumot

Bu loyiha **"Encapsulate What Varies"** (O'zgaruvchan qismni inkapsulyatsiya qilish) dizayn printsipini ko'rsatadi. Bu printsip kod yozishda eng muhim qoidalardan biri hisoblanadi.

## 🎯 Muammo

Restaurant dasturida turli xil pancake'lar tayyorlanadi. Har safar yangi pancake turi qo'shilganda yoki mavjud turi o'zgartirilganda, butun kod o'zgarishi kerak bo'ladi. Bu katta muammoga olib keladi:

### ❌ Yomon Yechim (Factory'siz):
```java
public class Restaurant {
    public static void orderPancake(String type) {
        Pancake pancake;
        
        // O'ZGARUVCHAN QISM - har doim o'zgaradi!
        if (type.equals("banana")) {
            pancake = new BananaPancake();
        } else if (type.equals("blueberry")) {
            pancake = new BlueberryPancake();
        } else if (type.equals("chocolate")) {
            pancake = new Chocolate();
        } else {
            throw new IllegalArgumentException("Unknown type");
        }
        
        // DOIMIY QISM - hech qachon o'zgarmaydi
        pancake.cook();
        pancake.takeToPlate();
        pancake.serve();
    }
}
```

**Muammolar:**
- ❌ Har safar yangi pancake qo'shganda Restaurant klassi o'zgaradi
- ❌ Bir xil kod turli joylarda takrorlanishi mumkin
- ❌ Test qilish qiyin
- ❌ O'zgaruvchan va doimiy qismlar aralashib ketgan

## ✅ Yechim: Encapsulate What Varies

O'zgaruvchan qismni (pancake yaratish) alohida klassga ajratamiz - **PancakeFactory**

### Printsip:
```
┌─────────────────────────────────────────┐
│  O'ZGARUVCHAN QISM                      │
│  (Pancake yaratish logikasi)            │
│  → PancakeFactory ga ajratildi          │
└─────────────────────────────────────────┘

┌─────────────────────────────────────────┐
│  DOIMIY QISM                             │
│  (cook, takeToPlate, serve)              │
│  → Restaurant da qoldi                   │
└─────────────────────────────────────────┘
```

## 🏗️ Arxitektura
```
┌──────────────────┐
│   Restaurant     │  ← Client (foydalanuvchi)
└────────┬─────────┘
         │ foydalanadi
         ▼
┌──────────────────┐
│ PancakeFactory   │  ← O'zgaruvchan qism bu yerda
└────────┬─────────┘
         │ yaratadi
         ▼
┌──────────────────┐
│    <<interface>> │
│     Pancake      │  ← Umumiy interfeys
└────────┬─────────┘
         │ implements
    ┌────┴────┬──────────┐
    ▼         ▼          ▼
┌────────┐ ┌──────┐ ┌──────────┐
│ Banana │ │ Blue │ │Chocolate │
│Pancake │ │berry │ │          │
└────────┘ └──────┘ └──────────┘
```

## 📁 Loyiha Strukturasi
```
java/
├── factory/
│   └── PancakeFactory.java     ← O'ZGARUVCHAN QISM
├── pancake/
│   ├── Pancake.java            ← Interface
│   ├── BananaPancake.java
│   ├── BlueberryPancake.java
│   └── Chocolate.java
└── Restaurant.java              ← DOIMIY QISM
```

## 💻 Kod Tushuntirish

### 1️⃣ Pancake Interface (Umumiy Shartnoma)
```java
package pancake;

public interface Pancake {
    void cook();           // pishirish
    void takeToPlate();    // likopchaga solish
    void serve();          // xizmat qilish
}
```

**Maqsad:** Barcha pancake'lar uchun umumiy qoidalar belgilash.

### 2️⃣ PancakeFactory (O'zgaruvchan Qism)
```java
package factory;

public class PancakeFactory {
    // BU YERDA BARCHA O'ZGARISHLAR BO'LADI
    public static Pancake createPancake(String type) {
        return switch (type.toLowerCase()) {
            case "blueberry" -> new BlueberryPancake();
            case "chocolate" -> new Chocolate();
            case "banana" -> new BananaPancake();
            default -> throw new IllegalArgumentException("Unknown: " + type);
        };
    }
}
```

**Maqsad:**
- Pancake yaratish logikasini bir joyga jamlash
- Yangi tur qo'shish faqat shu klassda amalga oshiriladi
- Boshqa qismlar bu o'zgarishlardan ta'sirlanmaydi

### 3️⃣ Restaurant (Doimiy Qism)
```java
import factory.PancakeFactory;
import pancake.Pancake;

public class Restaurant {
    public static void orderPancake(String[] args) {
        // O'ZGARUVCHAN QISM - Factory ga delegatsiya qilindi
        Pancake bananaPancake = PancakeFactory.createPancake("banana");

        // DOIMIY QISM - hech qachon o'zgarmaydi
        bananaPancake.cook();
        bananaPancake.takeToPlate();
        bananaPancake.serve();
    }
}
```

**Maqsad:**
- Pancake'ni ishlatish (doimiy operatsiyalar)
- Pancake qanday yaratilishini bilmaslik (abstraktsiya)

## 🎓 "Encapsulate What Varies" Printsipi

### Printsip Ta'rifi:

> **"Kodingizda o'zgarishi mumkin bo'lgan qismlarni topib, ularni o'zgarmaydigan qismlardan ajrating"**

### Nima Uchun Muhim?

1. **O'zgarishlar lokalizatsiya qilinadi**
    - Yangi pancake qo'shish → faqat PancakeFactory o'zgaradi
    - Restaurant, Pancake interface o'zgarmaydi

2. **Kodni Boshqarish Osonlashadi**
    - Har bir klass bitta vazifaga javobgar
    - Xato topish va tuzatish oson

3. **Kengaytirish Oson**
```java
   // Yangi StrawberryPancake qo'shish:
   // 1. StrawberryPancake klassini yarat
   // 2. Factory ga faqat bitta case qo'sh:
   case "strawberry" -> new StrawberryPancake();
   // Tayyor! Boshqa hech narsa o'zgarmaydi
```

4. **Testing Osonlashadi**
    - Har bir qismni alohida test qilish mumkin
    - Mock obyektlar yaratish oson

## 🔄 Amaliy Misol

### Yangi Pancake Qo'shish:

**1-qadam:** Yangi klass yarating:
```java
package pancake;

public class StrawberryPancake implements Pancake {
    @Override
    public void cook() {
        System.out.println("Qulupnay pancake pishiryapman...");
    }
    
    @Override
    public void takeToPlate() {
        System.out.println("Likopchaga qo'yyapman...");
    }
    
    @Override
    public void serve() {
        System.out.println("Xizmat qilyapman!");
    }
}
```

**2-qadam:** Factory ga qo'shing:
```java
case "strawberry" -> new StrawberryPancake();
```

**3-qadam:** Ishlatish:
```java
Pancake strawberry = PancakeFactory.createPancake("strawberry");
strawberry.cook();
strawberry.takeToPlate();
strawberry.serve();
```

✅ **Restaurant klassi o'zgarmadi!**  
✅ **Pancake interface o'zgarmadi!**  
✅ **Faqat Factory o'zgardi!**

## 🎯 Afzalliklar

| Printsip | Natija |
|----------|--------|
| ✅ **Separation of Concerns** | Har bir klass bitta vazifa |
| ✅ **Open/Closed Principle** | Yangi funksiya qo'shish uchun mavjud kodni o'zgartirmaslik kerak emas |
| ✅ **Single Responsibility** | PancakeFactory faqat yaratish bilan shug'ullanadi |
| ✅ **Loose Coupling** | Restaurant konkret pancake klasslarini bilmaydi |
| ✅ **Easy Testing** | Har qismni alohida test qilish mumkin |
| ✅ **Maintainability** | Kodni saqlash va yangilash oson |

## 🚀 Ishlatish
```bash
# Kompilyatsiya
javac Restaurant.java

# Ishga tushirish
java Restaurant
```

## 📖 O'rganish Uchun Savollar

1. **Nima uchun Restaurant klassida `new BananaPancake()` deb yozmaslik kerak?**
    - Javob: Chunki bu o'zgaruvchan qism, kelajakda o'zgarishi mumkin

2. **Factory patternning asosiy maqsadi nima?**
    - Javob: Obyekt yaratish logikasini client koddan ajratish

3. **Yangi pancake qo'shganda nima o'zgaradi?**
    - Javob: Faqat PancakeFactory va yangi pancake klassi

4. **Interface nima uchun kerak?**
    - Javob: Barcha pancake'lar uchun umumiy shartnoma yaratish

## 📚 Qo'shimcha O'qish

- Design Patterns: Factory Pattern
- SOLID Principles: Open/Closed Principle
- Encapsulation in OOP

---

**Xulosa:** Bu loyiha "Encapsulate What Varies" printsipini amalda ko'rsatadi. O'zgaruvchan qismni (Factory) doimiy qismdan (Restaurant) ajratib, biz kodni yanada moslashuvchan, tushunarli va kengaytirilishi oson qildik.