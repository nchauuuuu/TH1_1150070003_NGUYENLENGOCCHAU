package com.example.a1150070003_nguyenlengocchau_thuchanh1;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.example.a1150070003_nguyenlengocchau_thuchanh1.Utils.RandomColor;
import java.util.Random;

public class M001_ActSplash extends AppCompatActivity {

    int[] icons = {
            R.drawable.ic_cat,
            R.drawable.ic_dog,
            R.drawable.ic_penguin,
            R.drawable.ic_rabbit
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.m001_act_splash);

        LinearLayout layout = findViewById(R.id.rootLayout);
        ImageView imgAnimal = findViewById(R.id.imgAnimal);

        // Random màu nền
        layout.setBackgroundColor(RandomColor.getRandomColor());

        // Random icon
        int index = new Random().nextInt(icons.length);
        imgAnimal.setImageResource(icons[index]);
    }
}
