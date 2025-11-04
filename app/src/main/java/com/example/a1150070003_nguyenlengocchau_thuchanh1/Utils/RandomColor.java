package com.example.a1150070003_nguyenlengocchau_thuchanh1.Utils;

import android.graphics.Color;
import java.util.Random;

public class RandomColor {
    public static int getRandomColor() {
        int[] colors = {
                Color.parseColor("#FFCDD2"), // hồng nhạt
                Color.parseColor("#C5E1A5"), // xanh lá
                Color.parseColor("#B3E5FC"), // xanh dương nhạt
                Color.parseColor("#FFE082"), // vàng
                Color.parseColor("#CE93D8"), // tím
                Color.parseColor("#80CBC4")  // xanh ngọc
        };
        return colors[new Random().nextInt(colors.length)];
    }
}
