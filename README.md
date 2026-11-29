# JelMbo (Jelajah Meulaboh) 🌴🌊

> Aplikasi Pemandu Wisata Digital untuk Mengeksplorasi Keindahan Alam, Situs Sejarah, dan Kuliner Khas Meulaboh, Kabupaten Aceh Barat.

---

## 📌 Tentang Proyek
**JelMbo** adalah aplikasi Android multi-layar yang dibangun sebagai Proyek Tugas Akhir Ujian Akhir Semester (UAS) mata kuliah **Pemrograman Berbasis Mobile**, Program Studi Teknologi Informasi, Fakultas Teknik, Universitas Teuku Umar (2026).

Aplikasi ini dirancang dengan pendekatan *Offline-First* menggunakan **Jetpack Compose** dan **Material Design 3**, menyajikan informasi pariwisata lokal Meulaboh secara interaktif, cepat, dan nyaman diakses.

---

## ✨ Fitur Utama
1. **Splash Screen**: Layar pembuka dengan animasi *fade-in* dan *scale* yang elegan serta tagline informatif.
2. **5 Menu Navigasi Utama (`AppBottomBar`)**:
   - 🏠 **Beranda (`HomeScreen`)**: Sapaan hangat (*"Halo, Traveler! 👋"*), pencarian cepat, *Featured Highlight Banner* (Pantai Lhok Bubon), ikon kategori bulat interaktif, dan daftar destinasi populer.
   - 🧭 **Jelajahi (`ExploreScreen`)**: Katalog lengkap destinasi wisata dalam tata letak **Grid 2 Kolom (`LazyVerticalGrid`)** dengan filter kategori (*Semua*, *Wisata Alam*, *Situs Sejarah*, *Kuliner Khas*).
   - ❤️ **Favorit (`FavoriteScreen`)**: Menyimpan destinasi impian pengguna secara lokal dengan pencegahan duplikasi data.
   - 📅 **Rencana Kunjungan (`PlanScreen`)**: Fitur CRUD lengkap (*Create, Read, Update, Delete*) untuk mengatur jadwal perjalanan, tanggal kunjungan, dan catatan agenda wisata.
   - ⚙️ **Pengaturan (`SettingsScreen`)**: Toggle *Light / Dark Mode* yang tersimpan secara permanen melalui **Preferences DataStore**, serta informasi aplikasi dan pengembang.
3. **Detail Destinasi (`DetailScreen`)**:
   - Foto *full-bleed* dengan tombol melingkar mengambang (Kembali, Favorit, Bagikan).
   - Kartu info jam operasional & jarak/koordinat.
   - Tombol integrasi **Google Maps (Implicit Intent)**.
   - Tombol **Bagikan (Share Intent)**.
   - Tombol CTA *"Simpan ke Rencana"* untuk langsung membuat agenda kunjungan.

---

## 🛠️ Teknologi & Arsitektur
- **Bahasa Pemrograman**: Kotlin (100%)
- **UI Toolkit**: Jetpack Compose & Material Design 3
- **Arsitektur**: MVVM (*Model-View-ViewModel*) dengan *Repository Pattern*
- **State Management**: Kotlin Coroutines & `StateFlow` (`collectAsStateWithLifecycle`)
- **Penyimpanan Lokal**: 
  - **Room Database** (untuk tabel `favorites` & `visit_plans`) via KSP.
  - **Preferences DataStore** (untuk preferensi tema *Light/Dark Mode*).
- **Navigasi**: Navigation Compose dengan argumen dinamis (`destinationId`).

---

## 📂 Struktur Proyek
```text
com.kelompok4.jelmbo_jelajahmeulaboh/
├── MainActivity.kt
├── JelMboApplication.kt
├── core/
│   └── navigation/
│       └── AppNavigation.kt
├── data/
│   ├── local/
│   │   ├── AppDatabase.kt
│   │   ├── DestinationCatalog.kt
│   │   ├── FavoriteEntity.kt
│   │   ├── FavoriteDao.kt
│   │   ├── VisitPlanEntity.kt
│   │   └── VisitPlanDao.kt
│   ├── preferences/
│   │   └── ThemePreferences.kt
│   └── repository/
│       ├── DestinationRepository.kt
│       ├── FavoriteRepository.kt
│       └── PlanRepository.kt
├── domain/
│   └── model/
│       └── Destination.kt
├── di/
│   └── AppContainer.kt
└── ui/
    ├── AppViewModelProvider.kt
    ├── components/
    │   ├── AppBottomBar.kt
    │   ├── DestinationCard.kt
    │   ├── EmptyState.kt
    │   └── PlanDialog.kt
    ├── screens/
    │   ├── splash/
    │   ├── home/
    │   ├── explore/
    │   ├── favorite/
    │   ├── plan/
    │   ├── settings/
    │   └── detail/
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

---

## 👥 Tim Pengembang (Kelompok 04)
- **T. Tandi Pratama**
- **Lefil Muckhamil**
- **Mutia Wati**
- **Nazla Chairunisa**
- **Natijah Illiyin Nasution**

*Program Studi Teknologi Informasi, Fakultas Teknik, Universitas Teuku Umar*
