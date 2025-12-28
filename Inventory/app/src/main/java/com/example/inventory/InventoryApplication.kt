package com.example.inventory

import android.app.Application
import com.example.inventory.data.ItemRoomDatabase

class InventoryApplication : Application() {
    // Sử dụng 'by lazy' để database chỉ được tạo khi thực sự cần truy cập lần đầu [cite: 1401, 1402, 1406]
    val database: ItemRoomDatabase by lazy {
        ItemRoomDatabase.getDatabase(this)
    }
}