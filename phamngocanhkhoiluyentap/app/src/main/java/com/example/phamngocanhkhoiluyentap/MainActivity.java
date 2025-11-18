package com.example.phamngocanhkhoiluyentap;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Dữ liệu cho ListView
    String[] titles = new String[]{"Android", "iOS", "Window Phone"};
    String[] contents = new String[]{
            "Đây là hệ điều hành Android",
            "Đây là hệ điều hành iOS",
            "Đây là hệ điều hành Window Phone"
    };
    // Tạm dùng chung 1 icon có sẵn trong project để tránh lỗi thiếu drawable.
    // Nếu bạn thêm ảnh android.png, ios.png, windows_mobile.png vào res/drawable
    // thì đổi lại thành R.drawable.android, R.drawable.ios, R.drawable.windows_mobile.
    int[] imgs = new int[]{
            R.drawable.ic_launcher_foreground,
            R.drawable.ic_launcher_foreground,
            R.drawable.ic_launcher_foreground
    };

    ListView lvMain;
    TextView txtDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvMain = findViewById(R.id.lvMain);
        txtDisplay = findViewById(R.id.txtDisplay);

        // Tạo danh sách Product
        ArrayList<Product> list = new ArrayList<>();
        for (int i = 0; i < titles.length; i++) {
            list.add(new Product(imgs[i], titles[i], contents[i]));
        }

        // Khởi tạo Adapter custom và gán cho ListView
        MyListViewAdapter adapter = new MyListViewAdapter(list);
        lvMain.setAdapter(adapter);

        // Xử lý sự kiện click hiển thị nội dung lên TextView
        lvMain.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Product p = (Product) parent.getItemAtPosition(position);
                // Ví dụ: "Bạn đã chọn Android"
                txtDisplay.setText("Bạn đã chọn " + p.title);
            }
        });
    }
}
