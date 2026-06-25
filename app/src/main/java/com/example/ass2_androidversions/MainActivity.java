package com.example.ass2_androidversions;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.ass2_androidversions.databinding.ActivityMainBinding;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        // تحضير البيانات بناءً على أسماء ملفات الصور التي حددتها
        ArrayList<AndroidVersion> osDataList = new ArrayList<>();

        // استخدام الموارد (Drawables) المطابقة للأسماء
        osDataList.add(new AndroidVersion(R.drawable.img_donut, "Donut", "1.6"));
        osDataList.add(new AndroidVersion(R.drawable.img_eclair, "Eclair", "2.0 - 2.1"));
        osDataList.add(new AndroidVersion(R.drawable.img_froyo, "Froyo", "2.2 - 2.2.3"));
        osDataList.add(new AndroidVersion(R.drawable.img_gingerbread, "Gingerbread", "2.3 - 2.3.7"));
        osDataList.add(new AndroidVersion(R.drawable.img_honeycomb, "Honeycomb", "3.0 - 3.2.6"));
        osDataList.add(new AndroidVersion(R.drawable.img_ice_cream_sandwich, "Ice Cream Sandwich", "4.0 - 4.0.4"));
        osDataList.add(new AndroidVersion(R.drawable.img_jelly_bean, "Jelly Bean", "4.1 - 4.3.1"));
        osDataList.add(new AndroidVersion(R.drawable.img_kitkat, "KitKat", "4.4 - 4.4.4"));
        osDataList.add(new AndroidVersion(R.drawable.img_lollipop, "Lollipop", "5.0 - 5.1.1"));
        osDataList.add(new AndroidVersion(R.drawable.img_marshmallow, "Marshmallow", "6.0 - 6.0.1"));
        osDataList.add(new AndroidVersion(R.drawable.img_nougat, "Nougat", "7.0 - 7.1.2"));
        osDataList.add(new AndroidVersion(R.drawable.img_oreo, "Oreo", "8.0 - 8.1"));
        // إعداد الـ RecyclerView
        mainBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // إعداد الـ Adapter وتمرير البيانات إليه
        AndroidAdapter adapter = new AndroidAdapter(this, osDataList);
        mainBinding.recyclerView.setAdapter(adapter);
    }
}