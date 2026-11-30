package com.example.ktgk_2415053122332_hoangvanquocnhat

data class KhoanChi(
    val maKhoanChi_332: String,
    var tenKhoanChi_332: String,
    var soTien_332: Double,
    var ghiChu_332: String,
    var daThanhToan_332: Boolean
){
    fun laSoTienHopLe_332(): Boolean {
        return soTien_332.isFinite() && soTien_332 > 0
    }
    fun layThongTin_332(): String {
        val trangThai_332 = if (daThanhToan_332) "Đã thanh toán" else "Chưa thanh toán"
        return "Mã: $maKhoanChi_332\nTên: $tenKhoanChi_332\n" +
                "Số tiền: $soTien_332 VNĐ\nGhi chú: $ghiChu_332\n" +
                "Trạng thái: $trangThai_332"
    }

}