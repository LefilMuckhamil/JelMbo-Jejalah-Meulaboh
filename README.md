# JelMbo (Jelajah Meulaboh)

Aplikasi panduan wisata digital berbasis Android untuk mengeksplorasi destinasi alam, situs sejarah, dan kuliner lokal di Meulaboh, Kabupaten Aceh Barat.

## Tentang Proyek

**JelMbo** dikembangkan sebagai Proyek Tugas Akhir Ujian Akhir Semester (UAS) pada mata kuliah **Pemrograman Berbasis Mobile**, Program Studi Teknologi Informasi, Fakultas Teknik, Universitas Teuku Umar (2026).

Aplikasi ini dirancang dengan arsitektur *Offline-First* menggunakan **Jetpack Compose** dan **Material Design 3**, memastikan seluruh katalog destinasi serta fitur manajemen perjalanan dapat diakses dengan responsif tanpa bergantung pada koneksi internet.

## Fitur Utama

* **Layar Pembuka (Splash Screen)**
  Transisi pembuka dengan animasi *fade-in* dan *scale* yang halus menuju halaman utama.
* **Navigasi Lima Menu Utama (`AppBottomBar`)**
  * **Beranda (`HomeScreen`)**: Pencarian cepat destinasi, sorotan tempat pilihan (*Featured Highlight*), pintasan kategori, dan rekomendasi populer.
  * **Jelajahi (`ExploreScreen`)**: Katalog destinasi dalam tata letak *grid* dua kolom (`LazyVerticalGrid`) yang dilengkapi filter kategori (*Semua*, *Wisata Alam*, *Situs Sejarah*, dan *Kuliner Khas*).
  * **Favorit (`FavoriteScreen`)**: Penyimpanan daftar destinasi pilihan pengguna secara lokal dengan validasi pencegahan duplikasi data.
  * **Rencana Kunjungan (`PlanScreen`)**: Manajemen agenda perjalanan dengan operasi CRUD lengkap (*Create, Read, Update, Delete*) untuk mengatur tanggal kunjungan dan catatan pribadi.
  * **Pengaturan (`SettingsScreen`)**: Pengaturan tema *Light / Dark Mode* yang tersimpan secara persisten, beserta informasi aplikasi dan tim pengembang.
* **Halaman Detail Destinasi (`DetailScreen`)**
  * Tampilan visual penuh (*full-bleed*) dengan tombol navigasi mengambang (Kembali, Favorit, dan Bagikan).
  * Informasi ringkas mengenai jam operasional serta titik koordinat lokasi.
  * Integrasi navigasi langsung ke **Google Maps** melalui *Implicit Intent*.
  * Fitur berbagi informasi destinasi ke aplikasi eksternal melalui *Share Intent*.
  * Aksi cepat untuk menambahkan destinasi langsung ke dalam daftar Rencana Kunjungan.

## Teknologi dan Arsitektur

* **Bahasa Pemrograman**: Kotlin
* **Antarmuka (UI)**: Jetpack Compose, Material Design 3, dan tipografi kustom (Plus Jakarta Sans)
* **Pola Arsitektur**: MVVM (*Model-View-ViewModel*) dengan *Repository Pattern* dan *Manual Dependency Injection* (`AppContainer`)
* **Manajemen State & Asinkron**: Kotlin Coroutines dan `StateFlow` (`collectAsStateWithLifecycle`)
* **Penyimpanan Lokal**:
  * **Room Database** (dengan KSP) untuk pengelolaan tabel `favorites` dan `visit_plans`.
  * **Preferences DataStore** untuk menyimpan preferensi tema aplikasi secara permanen.
* **Navigasi**: Jetpack Navigation Compose dengan *type-safe* argumen dinamis (`destinationId`).

## Struktur Direktori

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


Dari Kelompok 4

