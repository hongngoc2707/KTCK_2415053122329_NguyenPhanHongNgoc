package com.ute.btck_2415053122329_nguyenphanhongngoc

import androidx.core.R

fun String.chuanHoaTen_2329(): String {
    return this.trim()
}
fun String.vietTatTen_2329(): String {
    val daTrim = this.trim()
    if (daTrim.isEmpty()) return ""
    return daTrim.split(Regex("\\s+")).filter {it.isNotEmpty()}
        .joinToString ("") {it[0].uppercase()}
}
object QuyTacDon_2329 {
    fun taoMaDon_2329(soThuTu: Int): String {
        return "D$soThuTu"
    }

    fun phanLoai_2329(soLuong: Int): String {
        return when (soLuong) {
            in 1..3 -> "Đơn nhỏ"
            in 4..6 -> "Đơn vừa"
            in 7..9 -> "Đơn lớn"
            else -> "Không hợp lệ"
        }
    }
}