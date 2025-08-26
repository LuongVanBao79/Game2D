package com.example.game2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

public class Shot {

    Bitmap shot;
    Context context;
    int shx, shy;

    public Shot(Context context, int shx, int shy){
        this.context = context;
        int desiredWidth = 50; // chiều rộng mong muốn
        int desiredHeight = 50; // chiều cao mong muốn
        Bitmap original = BitmapFactory.decodeResource(context.getResources(), R.drawable.shot);
        shot = Bitmap.createScaledBitmap(original, desiredWidth, desiredHeight, true);
        this.shx = shx;
        this.shy = shy;
    }

    public Bitmap getShot(){
        return shot;
    }
}
