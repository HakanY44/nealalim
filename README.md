# Ne Alalım

Ne Alalım, günlük market ve pazar alışverişlerini sade bir şekilde takip etmek için geliştirilmiş Android alışveriş listesi uygulamasıdır. Uygulama, alınacak ürünleri kategoriye göre ayırır, tamamlanan ürünleri işaretlemeyi kolaylaştırır ve ertesi gün tamamlananları otomatik temizleyerek listeyi düzenli tutar.

## Özellikler

- Market ve Pazar kategorileri arasında hızlı geçiş
- Ürün ekleme, işaretleme ve tek tek silme
- Tamamlanan ürünleri kategori bazlı temizleme
- Tüm listeyi silmeden önce onay penceresi
- Boş liste durumunda kullanıcı dostu bilgilendirme
- Kalan/toplam ürün sayacı
- Klavyeden enter/done ile hızlı ürün ekleme
- Modern koyu tema ve özel uygulama arka planı
- Özel uygulama launcher icon desteği
- SQLite ile cihaz içinde yerel veri saklama

## Ekranlar

- Karşılama ekranı
- Market/Pazar sekmeli alışveriş listesi ekranı

> Ekran görüntüleri eklendiğinde bu bölüme yerleştirilebilir.

## Teknolojiler

- Java
- Android XML Layout
- SQLite
- Material Components
- AppCompat
- ConstraintLayout

## Proje Yapısı

```text
app/src/main/java/com/example/nealalim/
├── MainActivity.java
├── WelcomeActivity.java
├── DatabaseHelper.java
├── ShoppingListAdapter.java
└── ShoppingItem.java

app/src/main/res/
├── layout/
├── drawable/
├── drawable-nodpi/
├── mipmap-*/
└── values/
```

## Kurulum

1. Bu repoyu klonlayın:

```bash
git clone https://github.com/kullanici-adiniz/nealalim.git
```

2. Projeyi Android Studio ile açın.

3. Gradle senkronizasyonunun tamamlanmasını bekleyin.

4. Uygulamayı bir emülatörde veya fiziksel Android cihazda çalıştırın.

## Derleme

Android Studio üzerinden:

```text
Build > Make Project
```

Komut satırından Gradle kullanılabiliyorsa:

```bash
gradle assembleDebug
```

Oluşan debug APK:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Kullanım

1. Karşılama ekranında **Liste Yap** butonuna dokunun.
2. Ürünü yazın ve **Ekle** butonuna dokunun.
3. Ürünü Market veya Pazar kategorisine ekleyin.
4. Aldığınız ürünleri işaretleyin.
5. İsterseniz tamamlananları temizleyin veya tüm listeyi onaylı şekilde silin.

## Veri Saklama

Uygulama verileri cihaz üzerinde SQLite veritabanında saklanır. Tamamlanan ürünler yeni gün kontrolünde otomatik olarak temizlenir; tamamlanmamış ürünler listede kalır.

## Lisans

Bu proje kişisel/öğrenme amaçlı geliştirilmiştir. Lisans bilgisi eklemek isterseniz bu bölümü MIT, Apache 2.0 veya tercih ettiğiniz lisansa göre güncelleyebilirsiniz.
