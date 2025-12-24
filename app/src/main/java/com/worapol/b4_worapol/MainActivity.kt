package com.worapol.b4_worapol

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var productAdapter: ProductAdapter
    private lateinit var productList: ArrayList<Product>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // สร้างข้อมูลสินค้าตัวอย่าง
        productList = ArrayList()
        productList.add(Product(1, "ส้มสายน้ำผึ้ง", 40.00, R.drawable.som))
        productList.add(Product(2, "แอปเปิ้ลฟูจิ", 20.00, R.drawable.apple))
        productList.add(Product(3, "กล้วยหอมทอง", 60.00, R.drawable._142))
        productList.add(Product(4, "องุ่นไร้เมล็ด", 20.00, R.drawable.rajin))
        productList.add(Product(5, "มังคุดคัด ", 90.00, R.drawable.mukun))

        // ตั้งค่า RecyclerView
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)

        productAdapter = ProductAdapter(productList)
        recyclerView.adapter = productAdapter
    }
}