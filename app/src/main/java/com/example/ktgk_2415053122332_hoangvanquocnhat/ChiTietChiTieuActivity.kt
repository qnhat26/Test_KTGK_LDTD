package com.example.ktgk_2415053122332_hoangvanquocnhat

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ktgk_2415053122332_hoangvanquocnhat.databinding.ActivityChiTietChiTieuBinding

class ChiTietChiTieuActivity : AppCompatActivity() {
    private lateinit var binding: ActivityChiTietChiTieuBinding

    private fun hienThiChiTiet_332() {
        val tenKhoanChi_332 = intent.getStringExtra("TEN_KHOAN_CHI")
        val soTien_332 = intent.getDoubleExtra("SO_TIEN", -1.0)
        val ghiChu_332 = intent.getStringExtra("GHI_CHU") ?: ""
        if (tenKhoanChi_332.isNullOrBlank() ||
            !soTien_332.isFinite() || soTien_332 <= 0) {
            Toast.makeText(this, "Dữ liệu không hợp lệ", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        binding.tvTenKhoanChi332.text = "Tên: $tenKhoanChi_332"
        binding.tvSoTien332.text = "Số tiền: $soTien_332 VNĐ"
        binding.tvGhiChu332.text = "Ghi chú: $ghiChu_332"
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityChiTietChiTieuBinding.inflate(layoutInflater)
        setContentView(binding.root)
        hienThiChiTiet_332()

        binding.btnQuayLai332.setOnClickListener {
            finish()
        }
    }
}