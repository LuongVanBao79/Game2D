package com.example.game2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.util.Random;

public class OurSpaceship {
    Context context;
    Bitmap ourSpaceship;
    int ox, oy;
    boolean isAlive = true;
    int ourVelocity;
    Random random;

    public OurSpaceship(Context context){
        this.context = context;
        int desiredWidth = 100; // chiều rộng mong muốn
        int desiredHeight = 100; // chiều cao mong muốn
        Bitmap original = BitmapFactory.decodeResource(context.getResources(), R.drawable.rocket1);
        ourSpaceship = Bitmap.createScaledBitmap(original, desiredWidth, desiredHeight, true);
        random = new Random();
        resetOurSpaceship();
    }

    public Bitmap getOurSpaceship(){
        return ourSpaceship;
    }

    int getOurSpaceshipWidth(){
        return ourSpaceship.getWidth();
    }
    int getOurSpaceshipHeight() {
        return ourSpaceship.getHeight();
    }
    private void resetOurSpaceship() {
        ox = random.nextInt(SpaceShooter.screenWidth);
        oy = SpaceShooter.screenHeight - ourSpaceship.getHeight();
        ourVelocity = 10 + random.nextInt(6);
    }
}
