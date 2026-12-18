# Kitaplığım - Jetpack Compose (BPR251 Ödev 2)

Bu proje, **BPR 251 Mobil Uygulama Geliştirme** dersi **Ödev 2** kapsamında, eski XML/View tabanlı Kitaplığım uygulamasının modern **Jetpack Compose** mimarisine dönüştürülmüş versiyonudur.

## 📌 Kimlik Bilgileri
- **Ders Kodu:** BPR 251
- **Ödev Numarası:** Ödev 2
- **Uygulama Adı:** Kitaplığım
- **Proje Adı:** KitapligimCompose
- **Öğrenci Adı Soyadı:** Mehmetcan Sütsatan
- **Öğrenci Numarası:** 250053429
- **Program:** Bilgisayar Programcılığı
- **Dönem:** 2026-2027 Güz
- **Öğretim Elemanı:** Öğr. Gör. Hüseyin Umut Yüksel
- **GitHub Kullanıcı Adı:** mehmetap
- **Depo Adı:** bpr251-odev2-250053429
- **Paket Adı:** `com.mehmetcansutsatan.kitapligimcompose`

---

## 🚀 Teknik Özellikler ve Mimari
- **Arayüz:** Tamamen Jetpack Compose ve Material Design 3 (M3) ile tasarlandı. XML layout, Fragment veya ikinci bir Activity kullanılmadı.
- **Gezinme:** Navigation Compose ve `@Serializable` tip güvenli rotalar (`ListeRota`, `DetayRota`, `EkleRota`) kullanıldı.
- **Durum Yönetimi (State Management):** Ortak `KitapViewModel` kullanılarak liste `mutableStateListOf` ile reaktif olarak saklandı. Güncellemelerde `.copy()` metodu kullanılarak immutable veri prensiplerine uyuldu.
- **Dil Desteği:** Tüm metinler `strings.xml` ve `values-en/strings.xml` içinde tanımlandı, `stringResource` ile erişildi.
- **Test Edilebilirlik:** Ekran döndürme (Configuration Change) ve karanlık/aydınlık (Dark/Light) tema destekleri test edildi ve onaylandı.

---

## 📱 Ekranlar
1. **Liste Ekranı:** Başlangıç verileri (8 kitap, 3+ tür), tür filtreleri, dinamik istatistik özeti, `LazyColumn` ile listeleme ve alt kimlik bilgisi.
2. **Detay Ekranı:** Kitap detayları, sayfa güncelleme, dinamik okuma durumu mesajları, puanlama (`PuanSecici`), paylaşma (`ACTION_SEND`) ve silme.
3. **Ekle Ekranı:** Kitap adı, yazar, tür seçimi ve sayfa sayısı girişleri ile form doğrulama (`rememberSaveable`).

---

## 🖼️ Ekran Görüntüleri
*(Uygulamanın aydınlık ve karanlık tema ekran görüntülerini `ekran-goruntuleri/` klasörüne ekleyebilirsiniz.)*
