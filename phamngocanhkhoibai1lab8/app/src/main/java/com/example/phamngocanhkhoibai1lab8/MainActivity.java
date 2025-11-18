package com.example.phamngocanhkhoibai1lab8;

import android.os.Bundle;
import android.view.Menu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView lvMonAn;
    private ArrayList<MonAn> arrMonAn;
    private MonAnAdapter adapter;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        addControls();
        addData();
        addEvents();
    }

    private void addControls() {
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        lvMonAn = findViewById(R.id.lvMonAn);
        arrMonAn = new ArrayList<>();
    }

    private void addData() {
        // Dữ liệu mẫu, bạn có thể thay hình bằng các hình khác trong thư mục drawable
        arrMonAn.add(new MonAn("Hamburger", "Bánh mì kẹp thịt",
                "Giá: 12.000đ", R.mipmap.ic_launcher));
        arrMonAn.add(new MonAn("Bánh mì", "Bánh mì kẹp thịt",
                "Giá: 10.000đ", R.mipmap.ic_launcher));
        arrMonAn.add(new MonAn("Bánh bao", "Bánh bao nhân thịt, trứng",
                "Giá: 12.000đ", R.mipmap.ic_launcher));
        arrMonAn.add(new MonAn("Bánh ú", "Bánh ú dùng cho tết, lễ",
                "Giá: 5.000đ", R.mipmap.ic_launcher));
        arrMonAn.add(new MonAn("Bánh gio chay", "Bánh gio chay bọc nếp hoặc té",
                "Giá: 6.000đ", R.mipmap.ic_launcher));
        arrMonAn.add(new MonAn("Bánh gio nhân thịt", "Bánh gio nếp, có nhân thịt",
                "Giá: 8.000đ", R.mipmap.ic_launcher));

        adapter = new MonAnAdapter(this, R.layout.item_monan, arrMonAn);
        lvMonAn.setAdapter(adapter);
    }

    private void addEvents() {
        // Đề bài chỉ yêu cầu hiển thị, chưa xử lý chức năng nút và menu
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
}