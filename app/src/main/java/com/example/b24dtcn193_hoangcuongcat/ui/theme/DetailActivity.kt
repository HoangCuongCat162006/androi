package com.example.b24dtcn193_hoangcuongcat

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.ComponentActivity

class DetailActivity : ComponentActivity() {

    private lateinit var tvStudentInfoDetail: TextView
    private lateinit var tvTenVatPham: TextView
    private lateinit var tvLoaiVatPham: TextView
    private lateinit var tvMoTa: TextView
    private lateinit var imgVatPham: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        anhXaView()
        hienThiThongTinSinhVien()
        hienThiChiTiet()
    }

    private fun anhXaView() {
        tvStudentInfoDetail = findViewById(R.id.tvStudentInfoDetail)
        tvTenVatPham = findViewById(R.id.tvTenVatPham)
        tvLoaiVatPham = findViewById(R.id.tvLoaiVatPham)
        tvMoTa = findViewById(R.id.tvMoTa)
        imgVatPham = findViewById(R.id.imgVatPham)
    }

    private fun hienThiThongTinSinhVien() {
        tvStudentInfoDetail.text =
            "MSSV: ${StudentInfo.MSSV} - Họ tên: ${StudentInfo.FULL_NAME}"
    }

    private fun hienThiChiTiet() {
        val name = intent.getStringExtra("name") ?: ""
        val desc = intent.getStringExtra("desc") ?: ""
        val category = intent.getStringExtra("category") ?: ""
        val imageResId = intent.getIntExtra("imageResId", android.R.drawable.ic_menu_gallery)

        tvTenVatPham.text = name
        tvLoaiVatPham.text = "Loại: $category"
        tvMoTa.text = desc
        imgVatPham.setImageResource(imageResId)
    }
}