# ⚠️ Muammo: Encapsulate What Varies Printsipini Qo'llamaslik

## 📚 Umumiy Ma'lumot

Bu loyiha **"Encapsulate What Varies"** printsipini qo'llamagan holda kod yozilganda qanday muammolar paydo bo'lishini ko'rsatadi. Bu **ANTI-PATTERN** (yomon amaliyot) namunasi.

## 🎯 Vaziyat

Restaurant dasturida turli xil pancake'lar tayyorlanadi. Ammo pancake yaratish logikasi to'g'ridan-to'g'ri Restaurant klassida yozilgan.

## 📁 Loyiha Strukturasi
```
java/
├── pancake/
│   ├── Pancake.java            ← Interface
│   ├── BananaPancake.java
│   ├── BlueberryPancake.java
│   └── Chocolate.java
└── Restaurant.java              ← BARCHA LOGIKA BU YERDA (MUAMMO!)
```

## 💻 Muammoli Kod
```java
import pancake.BananaPancake;
import pancake.BlueberryPancake;
import pancake.Chocolate;
import pancake.Pancake;

public class Restaurant {
    public static void orderPancake(String type) throws IllegalAccessException {
        
        Pancake pancake;

        // ❌ O'ZGARUVCHAN QISM - delegatsiya yo'q (bu muammo!)
        if (type.equals("blueberry")) {
            pancake = new BlueberryPancake();
        } else if (type.equals("chocolate")) {
            pancake = new Chocolate();
        } else if (type.equals("banana")) {
            pancake = new BananaPancake();
        } else {
            throw new IllegalAccessException("Unknown type: " + type);
        }

        // ✅ DOIMIY QISM - barcha pancake'lar uchun bir xil
        pancake.cook();
        pancake.takeToPlate();
        pancake.serve();
    }
}
```

## 🔴 Muammolar Tahlili

### 1️⃣ **O'zgaruvchan va Doimiy Qismlar Aralashgan**
```
┌─────────────────────────────────────────┐
│         Restaurant Klassi                │
├─────────────────────────────────────────┤
│  ❌ O'ZGARUVCHAN QISM (if-else)         │
│     - Har doim yangi pancake qo'shiladi  │
│     - Tez-tez o'zgaradi                  │
├─────────────────────────────────────────┤
│  ✅ DOIMIY QISM (cook, serve, etc)      │
│     - Hech qachon o'zgarmaydi            │
└─────────────────────────────────────────┘

MUAMMO: Ikkalasi bitta klassda!
```

### 2️⃣ **Yangi Pancake Qo'shish Qiyin**

Masalan, `StrawberryPancake` qo'shmoqchisiz:
```java
// ❌ Restaurant klassini o'zgartirish kerak:
public static void orderPancake(String type) throws IllegalAccessException {
    Pancake pancake;

    if (type.equals("blueberry")) {
        pancake = new BlueberryPancake();
    } else if (type.equals("chocolate")) {
        pancake = new Chocolate();
    } else if (type.equals("banana")) {
        pancake = new BananaPancake();
    } else if (type.equals("strawberry")) {  // ← YANGI QATOR
        pancake = new StrawberryPancake();   // ← YANGI QATOR
    } else {
        throw new IllegalAccessException("Unknown type: " + type);
    }
    
    // ... qolgan kod
}
```

**Muammolar:**
- ❌ Har safar Restaurant klassini ochish va o'zgartirish kerak
- ❌ Boshqa dasturchilar ham shu klassni o'zgartirishi mumkin → konfliktlar
- ❌ Xatolar ehtimoli yuqori
- ❌ Kod uzayib boradi, murakkablashadi

### 3️⃣ **Tight Coupling (Qattiq Bog'lanish)**

Restaurant klassi **barcha konkret pancake klasslari**ni biladi:
```java
import pancake.BananaPancake;     // ← Restaurant BananaPancake'ni biladi
import pancake.BlueberryPancake;  // ← Restaurant BlueberryPancake'ni biladi
import pancake.Chocolate;         // ← Restaurant Chocolate'ni biladi
```

**Nima uchun yomon?**
- Restaurant har bir pancake haqida ma'lumotga ega
- Bitta pancake o'zgarsa, Restaurant ham o'zgarishi kerak
- Qismlarni alohida test qilish qiyin

### 4️⃣ **Open/Closed Printsipini Buzadi**

> **Open/Closed Principle:** "Klass kengaytirish uchun ochiq, o'zgartirish uchun yopiq bo'lishi kerak"
```
❌ Hozirgi holat:
Yangi pancake qo'shish = Restaurant klassini o'zgartirish

✅ Bo'lishi kerak:
Yangi pancake qo'shish = faqat yangi klass qo'shish
```

### 5️⃣ **Kod Takrorlanishi (Code Duplication)**

Agar boshqa joyda ham pancake yaratish kerak bo'lsa:
```java
// Kitchen.java da
if (type.equals("blueberry")) {
    pancake = new BlueberryPancake();
} else if (type.equals("chocolate")) {
    pancake = new Chocolate();
} // ...

// Menu.java da
if (type.equals("blueberry")) {
    pancake = new BlueberryPancake();
} else if (type.equals("chocolate")) {
    pancake = new Chocolate();
} // ...

// ❌ BIR XIL KOD TURLI JOYLARDA TAKRORLANADI!
```

### 6️⃣ **Testing Murakkablashadi**
```java
// Restaurant ni test qilish uchun:
@Test
public void testOrderPancake() {
    // ❌ Haqiqiy BananaPancake obyekti yaratiladi
    // ❌ Mock obyekt ishlatish qiyin
    // ❌ Restaurant va Pancake yaratish bir vaqtda test qilinadi
    Restaurant.orderPancake("banana");
}
```

### 7️⃣ **Single Responsibility Printsipini Buzadi**

Restaurant klassining **ikkita vazifasi** bor:
```
1. Pancake yaratish (obyekt yaratish logikasi)
2. Pancake xizmat ko'rsatish (biznes logikasi)

❌ Bitta klass ikkita vazifa bajarmasligi kerak!
```

## 📊 Muammolar Jadvali

| # | Muammo | Ta'siri | Og'irligi |
|---|--------|---------|-----------|
| 1 | O'zgaruvchan va doimiy qismlar aralash | Kodni tushunish qiyin | 🔴 Yuqori |
| 2 | Har safar Restaurant o'zgarishi kerak | Xato ehtimoli yuqori | 🔴 Yuqori |
| 3 | Tight Coupling | Komponentlarni ajratib test qilish qiyin | 🟠 O'rta |
| 4 | Open/Closed buzilgan | Kengaytirish qiyin | 🟠 O'rta |
| 5 | Kod takrorlanishi | Bir xatoni ko'p joyda tuzatish kerak | 🟠 O'rta |
| 6 | Testing murakkab | Test yozish vaqt talab etadi | 🟡 Past |
| 7 | SRP buzilgan | Klass maqsadi noaniq | 🟡 Past |

## 🔥 Real Hayot Misoli

Tasavvur qiling, sizning restaurantingizda **50 xil pancake** bor:
```java
public static void orderPancake(String type) throws IllegalAccessException {
    Pancake pancake;

    if (type.equals("blueberry")) {
        pancake = new BlueberryPancake();
    } else if (type.equals("chocolate")) {
        pancake = new Chocolate();
    } else if (type.equals("banana")) {
        pancake = new BananaPancake();
    } else if (type.equals("strawberry")) {
        pancake = new StrawberryPancake();
    } else if (type.equals("vanilla")) {
        pancake = new VanillaPancake();
    } else if (type.equals("mango")) {
        pancake = new MangoPancake();
    } // ... 44 ta else if yana!
    
    // ❌ Bu kod 100+ qator bo'ladi!
    // ❌ O'qish va tushunish juda qiyin!
    // ❌ Xato topish deyarli imkonsiz!
}
```

## 💡 Qanday Tuzatish Kerak?

### ✅ Yechim: Factory Pattern (Encapsulate What Varies)

O'zgaruvchan qismni alohida klassga ajratish:
```java
// PancakeFactory.java - O'ZGARUVCHAN QISM
public class PancakeFactory {
    public static Pancake createPancake(String type) {
        return switch (type.toLowerCase()) {
            case "blueberry" -> new BlueberryPancake();
            case "chocolate" -> new Chocolate();
            case "banana" -> new BananaPancake();
            default -> throw new IllegalArgumentException("Unknown: " + type);
        };
    }
}

// Restaurant.java - DOIMIY QISM
public class Restaurant {
    public static void orderPancake(String type) {
        // O'zgaruvchan qism Factory ga delegatsiya qilindi
        Pancake pancake = PancakeFactory.createPancake(type);

        // Doimiy qism o'zgarmagan
        pancake.cook();
        pancake.takeToPlate();
        pancake.serve();
    }
}
```

### Afzalliklar:
```
✅ Restaurant soddalashdi
✅ Yangi pancake qo'shish faqat Factory da
✅ Loose coupling
✅ Open/Closed printsipiga mos
✅ Test qilish oson
✅ Kod takrorlanmaydi
```

## 📈 Taqqoslash

| Xususiyat | Factory'siz (Muammo) | Factory bilan (Yechim) |
|-----------|----------------------|------------------------|
| Restaurant o'zgarishi | Har safar | Hech qachon |
| Yangi pancake qo'shish | Restaurant + import | Faqat Factory |
| Kod o'lchami | 30-50 qator | 10-15 qator |
| Tushunish qiyinligi | Yuqori | Past |
| Testing | Qiyin | Oson |
| Coupling | Tight | Loose |
| Kengaytirish | Qiyin | Oson |

## 🎓 O'rganish Uchun Savollar

1. **Nima uchun if-else bloki "o'zgaruvchan qism" deyiladi?**
    - Javob: Chunki har safar yangi pancake qo'shganda bu blok o'zgaradi

2. **Restaurant klassining asosiy vazifasi nima bo'lishi kerak?**
    - Javob: Pancake'ni xizmat ko'rsatish, yaratish emas

3. **Agar 100 ta pancake turi bo'lsa, if-else bloki qanday ko'rinadi?**
    - Javob: 100 ta if-else, bu o'qib bo'lmaydigan kod

4. **Kod takrorlanishi nima uchun yomon?**
    - Javob: Bir xatoni ko'p joyda tuzatish kerak, xato ehtimoli yuqori

## 🚨 Xulosa

Bu loyiha **ANTI-PATTERN** (yomon amaliyot) namunasi. U quyidagi muammolarni ko'rsatadi:
```
❌ O'zgaruvchan va doimiy qismlar aralashgan
❌ Kodni kengaytirish qiyin
❌ Test qilish murakkab
❌ Kod takrorlanishi
❌ Tight coupling
❌ SOLID printsiplari buzilgan
```

**Keyingi qadam:** Factory Pattern yordamida bu muammolarni hal qilish!

---

**Eslatma:** Bu kod ataylab muammoli qilib yozilgan. Haqiqiy loyihalarda bunday kod yozish TAVSIYA ETILMAYDI! Bu faqat o'rganish uchun "yomon misol" sifatida ko'rsatilgan.