package com.example.remedialucp2.view.route

interface DestinasiNavigasi {
    val route: String
    val titleRes: Int
}

object DestinasiHome : DestinasiNavigasi {
    override val route = "home"
    override val titleRes = 0 // Sesuaikan ID string jika ada
}

object DestinasiEntry : DestinasiNavigasi {
    override val route = "entry"
    override val titleRes = 0
}