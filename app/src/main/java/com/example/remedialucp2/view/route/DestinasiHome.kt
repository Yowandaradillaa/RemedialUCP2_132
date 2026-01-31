package com.example.remedialucp2.view.route

import com.example.remedialucp2.R

interface DestinasiNavigasi {
    val route: String
    val titleRes: Int
}
object DestinasiHome : DestinasiNavigasi {
    override val route = "home"
    override val titleRes = R.string.app_name // Judul di AppBar ambil dari strings.xml
}

object DestinasiEntry : DestinasiNavigasi {
    override val route = "entry_buku"
    override val titleRes = R.string.entry_siswa // Sesuaikan ID string di strings.xml kamu
}

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail_buku"
    override val titleRes = R.string.detail_siswa
    const val BUKU_ID_ARG = "itemId"
    val routeWithArgs = "$route/{$BUKU_ID_ARG}"
}