package com.example.ktgk_2415053122332_hoangvanquocnhat

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.ktgk_2415053122332_hoangvanquocnhat.databinding.ActivityMainBinding
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var khoanChi_332: KhoanChi? = null
    private val chiTietLauncher_332 = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { ketQua_332 ->
        if (ketQua_332.resultCode == RESULT_OK) {
            val duLieu_332 = ketQua_332.data ?: return@registerForActivityResult
            val tenMoi_332 = duLieu_332.getStringExtra("TEN_KHOAN_CHI") ?: ""
            val tienMoi_332 = duLieu_332.getDoubleExtra("SO_TIEN", -1.0)
            val ghiChuMoi_332 = duLieu_332.getStringExtra("GHI_CHU") ?: ""

            if (tenMoi_332.isBlank() || !tienMoi_332.isFinite() || tienMoi_332 <= 0) {
                Toast.makeText(this, "Dữ liệu không hợp lệ", Toast.LENGTH_SHORT).show()
                return@registerForActivityResult
            }

            khoanChi_332?.apply {
                tenKhoanChi_332 = tenMoi_332
                soTien_332 = tienMoi_332
                ghiChu_332 = ghiChuMoi_332
            }
            binding.edtTenKhoanChi332.setText(tenMoi_332)
            binding.edtSoTien332.setText(tienMoi_332.toString())
            binding.edtGhiChu332.setText(ghiChuMoi_332)
        }
    }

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
            khoanChi_332 = KhoanChi(
                "KC332_01",
                tenKhoanChi_332,
                soTien_332,
                ghiChu_332,
                false
            )
            if (khoanChi_332?.laSoTienHopLe_332() != true) {
                Toast.makeText(this, "Số tiền không hợp lệ", Toast.LENGTH_SHORT).show()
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
            val chiTieu_332 = khoanChi_332
            if (chiTieu_332 == null) {
                Toast.makeText(this, "Hãy thêm khoản chi trước", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent_332 = Intent(this, ChiTietChiTieuActivity::class.java)
            intent_332.putExtra("TEN_KHOAN_CHI", chiTieu_332.tenKhoanChi_332)
            intent_332.putExtra("SO_TIEN", chiTieu_332.soTien_332)
            intent_332.putExtra("GHI_CHU", chiTieu_332.ghiChu_332)
            intent_332.putExtra("DA_THANH_TOAN", chiTieu_332.daThanhToan_332)
            chiTietLauncher_332.launch(intent_332)
        }
    }
}
