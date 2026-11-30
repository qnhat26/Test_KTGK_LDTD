package com.example.ktgk_2415053122332_hoangvanquocnhat

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.ktgk_2415053122332_hoangvanquocnhat.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title =
            "Hoàng Văn Quốc Nhật - 2415053122332 - Quản lý chi tiêu cá nhân"

        xuLyThemKhoanChi_332()
        xuLyXemChiTiet_332()
    }

    private fun xuLyThemKhoanChi_332() {
        binding.btnThemKhoanChi332.setOnClickListener {

            val tenKhoanChi_332 =
                binding.edtTenKhoanChi332.text.toString().trim()

            val soTien_332 =
                binding.edtSoTien332.text.toString().toDoubleOrNull()

            val ghiChu_332 =
                binding.edtGhiChu332.text.toString().trim()

            if (tenKhoanChi_332.isBlank()) {
                binding.edtTenKhoanChi332.error =
                    "Tên khoản chi không được để trống"
                return@setOnClickListener
            }

            if (soTien_332 == null ||
                !soTien_332.isFinite() ||
                soTien_332 <= 0
            ) {
                binding.edtSoTien332.error =
                    "Số tiền phải lớn hơn 0"
                return@setOnClickListener
            }

            Toast.makeText(
                this,
                "Thêm khoản chi thành công: $tenKhoanChi_332",
                Toast.LENGTH_SHORT
            ).show()
        }
    }


    private fun xuLyXemChiTiet_332() {
        binding.btnXemChiTiet332.setOnClickListener {
            val tenKhoanChi_332 = binding.edtTenKhoanChi332.text.toString().trim()
            val soTien_332 = binding.edtSoTien332.text.toString().toDoubleOrNull()
            val ghiChu_332 = binding.edtGhiChu332.text.toString().trim()

            val intent_332 = Intent(this, ChiTietChiTieuActivity::class.java)
            intent_332.putExtra("TEN_KHOAN_CHI", tenKhoanChi_332)
            intent_332.putExtra("SO_TIEN", soTien_332)
            intent_332.putExtra("GHI_CHU", ghiChu_332)
            startActivity(intent_332)
        }
    }
}
