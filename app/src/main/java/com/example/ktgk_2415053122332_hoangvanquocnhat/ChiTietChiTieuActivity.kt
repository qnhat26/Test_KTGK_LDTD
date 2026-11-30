package com.example.ktgk_2415053122332_hoangvanquocnhat

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ktgk_2415053122332_hoangvanquocnhat.databinding.ActivityChiTietChiTieuBinding

class ChiTietChiTieuActivity : AppCompatActivity() {
    private lateinit var binding: ActivityChiTietChiTieuBinding
    private var tenKhoanChi_332 = ""
    private var soTien_332 = 0.0
    private var ghiChu_332 = ""
    private val chinhSuaLauncher_332 = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { ketQua_332 ->
        if (ketQua_332.resultCode == RESULT_OK) {
            val duLieu_332 = ketQua_332.data ?: return@registerForActivityResult
            val tenMoi_332 = duLieu_332.getStringExtra("TEN_KHOAN_CHI")
            val tienMoi_332 = duLieu_332.getDoubleExtra("SO_TIEN", -1.0)
            if (tenMoi_332.isNullOrBlank() || !tienMoi_332.isFinite() || tienMoi_332 <= 0) {
                Toast.makeText(this, "Dữ liệu chỉnh sửa không hợp lệ", Toast.LENGTH_SHORT).show()
                return@registerForActivityResult
            }
            tenKhoanChi_332 = duLieu_332.getStringExtra("TEN_KHOAN_CHI") ?: tenKhoanChi_332
            soTien_332 = duLieu_332.getDoubleExtra("SO_TIEN", soTien_332)
            ghiChu_332 = duLieu_332.getStringExtra("GHI_CHU") ?: ghiChu_332

            binding.tvTenKhoanChi332.text = "Tên: $tenKhoanChi_332"
            binding.tvSoTien332.text = "Số tiền: $soTien_332 VNĐ"
            binding.tvGhiChu332.text = "Ghi chú: $ghiChu_332"
        }

    }

    private fun moChinhSua_332() {
        val intent_332 = Intent(this, ChinhSuaChiTieuActivity::class.java)
        intent_332.putExtra("TEN_KHOAN_CHI", tenKhoanChi_332)
        intent_332.putExtra("SO_TIEN", soTien_332)
        intent_332.putExtra("GHI_CHU", ghiChu_332)
        chinhSuaLauncher_332.launch(intent_332)

    }
    private fun hienThiChiTiet_332() {
        tenKhoanChi_332 = intent.getStringExtra("TEN_KHOAN_CHI") ?: ""
        soTien_332 = intent.getDoubleExtra("SO_TIEN", -1.0)
        ghiChu_332 = intent.getStringExtra("GHI_CHU") ?: ""
        if (tenKhoanChi_332.isNullOrBlank() ||
            !soTien_332.isFinite() || soTien_332 <= 0) {
            Toast.makeText(this, "Dữ liệu không hợp lệ", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        binding.tvTenKhoanChi332.text = "Tên: $tenKhoanChi_332"
        binding.tvSoTien332.text = "Số tiền: $soTien_332 VNĐ"
        binding.tvGhiChu332.text = "Ghi chú: $ghiChu_332"
        val daThanhToan_332 = intent.getBooleanExtra("DA_THANH_TOAN", false)
        binding.tvTrangThai332.text =
            if (daThanhToan_332) "Đã thanh toán" else "Chưa thanh toán"
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityChiTietChiTieuBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title =
            "Hoàng Văn Quốc Nhật - 2415053122332 - Quản lý chi tiêu cá nhân"

        hienThiChiTiet_332()


        binding.btnQuayLai332.setOnClickListener {
            val ketQua_332 = Intent()
            ketQua_332.putExtra("TEN_KHOAN_CHI", tenKhoanChi_332)
            ketQua_332.putExtra("SO_TIEN", soTien_332)
            ketQua_332.putExtra("GHI_CHU", ghiChu_332)
            setResult(RESULT_OK, ketQua_332)
            finish()
        }

        binding.btnChinhSua332.setOnClickListener {
            moChinhSua_332()
        }
    }
}