package com.example.game2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.util.Random;

public class EnemySpaceship {
    Context context;
    Bitmap enemySpaceship;
    int ex, ey;
    int enemyVelocity;
    Random random;

    public EnemySpaceship(Context context){
        this.context = context;
        int desiredWidth = 100; // chiều rộng mong muốn
        int desiredHeight = 100; // chiều cao mong muốn
        Bitmap original = BitmapFactory.decodeResource(context.getResources(), R.drawable.rocket2);
        enemySpaceship = Bitmap.createScaledBitmap(original, desiredWidth, desiredHeight, true);
        random = new Random();
        resetEnemySpaceship();
    }

    public Bitmap getEnemySpaceship(){
        return enemySpaceship;
    }

    int getEnemySpaceshipWidth(){
        return enemySpaceship.getWidth();
    }
    int getEnemySpaceshipHeight(){
        return enemySpaceship.getHeight();
    }

    private void resetEnemySpaceship() {
        ex = 200 + random.nextInt(400);
        ey = 0;
        enemyVelocity = 14 + random.nextInt(10);
    }
}
