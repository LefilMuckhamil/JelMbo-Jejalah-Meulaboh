package com.kelompok4.jelmbo_jelajahmeulaboh.data.local

import com.kelompok4.jelmbo_jelajahmeulaboh.R
import com.kelompok4.jelmbo_jelajahmeulaboh.domain.model.Destination

object DestinationCatalog {
    val destinations = listOf(
        Destination(
            id = "lhok_bubon",
            name = "Pantai Lhok Bubon",
            category = "Wisata Alam",
            location = "Samatiga, Aceh Barat",
            address = "Desa Lhok Bubon, Kecamatan Samatiga, Kabupaten Aceh Barat, Aceh",
            description = "Pantai pesisir indah yang terkenal dengan pemandangan matahari terbenam, perkampungan nelayan, dan hidangan laut segar khas Aceh Barat.",
            openingHours = "24 Jam",
            latitude = 4.1953,
            longitude = 96.0658,
            imageResId = R.drawable.ic_launcher_background
        ),
        Destination(
            id = "makam_teuku_umar",
            name = "Makam Pahlawan Nasional Teuku Umar",
            category = "Situs Sejarah",
            location = "Mugoe, Aceh Barat",
            address = "Mugoe Rayeuk, Kecamatan Panton Reu, Kabupaten Aceh Barat, Aceh",
            description = "Situs sejarah bersejarah tempat persemayaman Pahlawan Nasional Teuku Umar yang gugur dalam perang melawan penjajah Belanda di Meulaboh pada tahun 1899.",
            openingHours = "08:00 - 18:00 WIB",
            latitude = 4.2531,
            longitude = 96.2145,
            imageResId = R.drawable.ic_launcher_background
        ),
        Destination(
            id = "masjid_agung",
            name = "Masjid Agung Baitul Makmur",
            category = "Situs Sejarah",
            location = "Johan Pahlawan, Meulaboh",
            address = "Jl. Imam Bonjol, Seuneubok, Kecamatan Johan Pahlawan, Kabupaten Aceh Barat, Aceh",
            description = "Masjid megah terbesar di pesisir barat Aceh dengan arsitektur perpaduan Timur Tengah, Asia, dan Aceh. Masuk dalam jajaran 100 masjid terindah di Indonesia.",
            openingHours = "04:30 - 22:00 WIB",
            latitude = 4.1481,
            longitude = 96.1287,
            imageResId = R.drawable.ic_launcher_background
        ),
        Destination(
            id = "mie_kepiting",
            name = "Mie Kepiting Khas Meulaboh",
            category = "Kuliner Khas",
            location = "Johan Pahlawan, Meulaboh",
            address = "Pusat Kuliner Meulaboh, Kecamatan Johan Pahlawan, Kabupaten Aceh Barat, Aceh",
            description = "Kuliner mie Aceh legendaris dengan kuah bumbu rempah khas Aceh yang kaya rasa, disajikan bersama kepiting segar laut Meulaboh.",
            openingHours = "10:00 - 23:00 WIB",
            latitude = 4.1378,
            longitude = 96.1289,
            imageResId = R.drawable.ic_launcher_background
        ),
        Destination(
            id = "kopi_khop",
            name = "Kopi Khop (Kopi Terbalik)",
            category = "Kuliner Khas",
            location = "Samatiga & Meulaboh",
            address = "Pesisir Suak Ribee & Samatiga, Kabupaten Aceh Barat, Aceh",
            description = "Karakteristik kopi khas Meulaboh yang disajikan dalam gelas terbalik di atas piring kecil. Diminum menggunakan sedotan kecil secara perlahan, warisan budaya pesisir Aceh Barat.",
            openingHours = "09:00 - 00:00 WIB",
            latitude = 4.1524,
            longitude = 96.1152,
            imageResId = R.drawable.ic_launcher_background
        )
    )
}
