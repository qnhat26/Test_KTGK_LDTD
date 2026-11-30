package com.example.ktgk_2415053122332_hoangvanquocnhat

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ktgk_2415053122332_hoangvanquocnhat.databinding.ActivityChinhSuaChiTieuBinding

class ChinhSuaChiTieuActivity : AppCompatActivity() {
    private lateinit var binding: ActivityChinhSuaChiTieuBinding

    private fun hienThiDuLieuCu_332() {
        val ten_332 = intent.getStringExtra("TEN_KHOAN_CHI") ?: ""
        val tien_332 = intent.getDoubleExtra("SO_TIEN", 0.0)
        val ghiChu_332 = intent.getStringExtra("GHI_CHU") ?: ""
        binding.edtSuaTen332.setText(ten_332)
        binding.edtSuaSoTien332.setText(tien_332.toString())
        binding.edtSuaGhiChu332.setText(ghiChu_332)
    }
    private fun xuLyLuu_332() {
        binding.btnLuu332.setOnClickListener {
            val ten_332 = binding.edtSuaTen332.text.toString().trim()
            val tien_332 = binding.edtSuaSoTien332.text.toString().toDoubleOrNull()
            val ghiChu_332 = binding.edtSuaGhiChu332.text.toString().trim()
            if (ten_332.isBlank()) {
                binding.edtSuaTen332.error = "Tên không được trống"
                return@setOnClickListener
            }
            if (tien_332 == null || !tien_332.isFinite() || tien_332 <= 0) {
                binding.edtSuaSoTien332.error = "Số tiền không hợp lệ"
                return@setOnClickListener
            }
            val ketQua_332 = Intent()
            ketQua_332.putExtra("TEN_KHOAN_CHI", ten_332)
            ketQua_332.putExtra("SO_TIEN", tien_332)
            ketQua_332.putExtra("GHI_CHU", ghiChu_332)
            setResult(RESULT_OK, ketQua_332)
            finish()
        }
    }
    private fun xuLyHuy_332() {
        binding.btnHuy332.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChinhSuaChiTieuBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title =
            "Hoàng Văn Quốc Nhật - 2415053122332 - Quản lý chi tiêu cá nhân"

        hienThiDuLieuCu_332()
        xuLyLuu_332()
        xuLyHuy_332()
    }
}