package com.example.b24dtcn193_hoangcuongcat

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private lateinit var spinnerLoai: Spinner
    private lateinit var lvSanPham: ListView
    private lateinit var tvStudentInfoMain: TextView

    private val dsDoDung = mutableListOf<Product>()
    private val dsLinhKien = mutableListOf<Product>()
    private val dsHienTai = mutableListOf<Product>()
    private val tenHienTai = mutableListOf<String>()

    private lateinit var listAdapter: ArrayAdapter<String>

    private val loaiDuLieu = arrayOf("Đồ dùng", "Linh kiện")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        anhXaView()
        hienThiThongTinSinhVien()
        khoiTaoDuLieu()

        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            loaiDuLieu
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerLoai.adapter = spinnerAdapter

        listAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            tenHienTai
        )
        lvSanPham.adapter = listAdapter

        capNhatListView(dsDoDung)

        spinnerLoai.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                if (position == 0) {
                    capNhatListView(dsDoDung)
                } else {
                    capNhatListView(dsLinhKien)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }
        }

        lvSanPham.setOnItemClickListener { _, _, position, _ ->
            val product = dsHienTai[position]

            val intent = Intent(this@MainActivity, DetailActivity::class.java)
            intent.putExtra("name", product.name)
            intent.putExtra("desc", product.description)
            intent.putExtra("imageResId", product.imageResId)
            intent.putExtra("category", product.category)
            startActivity(intent)
        }
    }

    private fun anhXaView() {
        spinnerLoai = findViewById(R.id.spinnerLoai)
        lvSanPham = findViewById(R.id.lvSanPham)
        tvStudentInfoMain = findViewById(R.id.tvStudentInfoMain)
    }

    private fun hienThiThongTinSinhVien() {
        tvStudentInfoMain.text =
            "MSSV: ${StudentInfo.MSSV} - Họ tên: ${StudentInfo.FULL_NAME}"
    }

    private fun capNhatListView(data: List<Product>) {
        dsHienTai.clear()
        dsHienTai.addAll(data)

        tenHienTai.clear()
        data.forEach { tenHienTai.add(it.name) }

        listAdapter.notifyDataSetChanged()
    }

    private fun khoiTaoDuLieu() {
        dsDoDung.clear()
        dsLinhKien.clear()

        dsDoDung.add(
            Product(
                "Sách",
                "Sách là đồ dùng học tập dùng để đọc, học bài và ghi nhớ kiến thức.",
                R.drawable.book,
                "Đồ dùng học tập"
            )
        )

        dsDoDung.add(
            Product(
                "Thước kẻ",
                "Thước kẻ dùng để đo độ dài và kẻ đường thẳng trong học tập.",
                R.drawable.ruler_figure,
                "Đồ dùng học tập"
            )
        )

        dsDoDung.add(
            Product(
                "Bút chì",
                "Bút chì dùng để viết, vẽ và dễ dàng tẩy xóa khi cần.",
                R.drawable.pencil,
                "Đồ dùng học tập"
            )
        )

        dsDoDung.add(
            Product(
                "Tẩy",
                "Tẩy dùng để xóa nét bút chì trên giấy.",
                R.drawable.eraser,
                "Đồ dùng học tập"
            )
        )

        dsLinhKien.add(
            Product(
                "Tai nghe",
                "Tai nghe là thiết bị âm thanh cá nhân dùng để nghe nhạc, học online hoặc gọi điện.",
                R.drawable.headphones_256,
                "Linh kiện điện tử"
            )
        )

        dsLinhKien.add(
            Product(
                "Ốp lưng",
                "Ốp lưng giúp bảo vệ điện thoại khỏi trầy xước và va đập.",
                R.drawable.phone_case,
                "Linh kiện điện tử"
            )
        )

        dsLinhKien.add(
            Product(
                "Chuột",
                "Chuột là thiết bị ngoại vi giúp điều khiển con trỏ trên máy tính.",
                R.drawable.computer_mouse_4,
                "Linh kiện điện tử"
            )
        )

        dsLinhKien.add(
            Product(
                "USB",
                "USB dùng để lưu trữ và sao chép dữ liệu giữa các thiết bị.",
                R.drawable.usb_flash_drive,
                "Linh kiện điện tử"
            )
        )

        dsLinhKien.add(
            Product(
                "Bàn phím không dây",
                "Bàn phím không dây giúp nhập liệu thuận tiện mà không cần dây kết nối.",
                R.drawable.computer_keyboard,
                "Linh kiện điện tử"
            )
        )
    }
}