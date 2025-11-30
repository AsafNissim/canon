package com.example.asafproject;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;

import java.util.ArrayList;

public class Gun extends Sprite{


    private float canvasWidth;
    private float canvasHeight;
    Bitmap bitmap;
    Bitmap bitmap2;
    int counter = 0;
    private boolean firstTime = true;

    ArrayList<Ball> arrBall = new ArrayList<>();


    public Gun(float x, float y, Bitmap bitmap,Bitmap bitmap2) {
        super(x,y,0,0);

        this.bitmap=bitmap;
        this.bitmap2=bitmap2;
    }
    public void move()
    {
        if(x>0 && x<canvasWidth-bitmap.getWidth() &&
                y>0 && y<canvasHeight-bitmap.getHeight()) {

            x = x + dx;
        }

    }

    public void moveBalls()
    {

        counter++;
        if(counter%25 == 0)
        {
            arrBall.add(new Ball(x,y,50,Color.RED));

        }

        for (int i=0; i<arrBall.size();i++) {

            arrBall.get(i).moveUp();


        }
        for (int i=0;i<arrBall.size();i++)
        {
            if (((Ball)arrBall.get(i)).isCollision(canvasWidth/2, 0))
                arrBall.remove(i);
        }
    }

    @SuppressLint("SuspiciousIndentation")
    @Override
    public void draw(Canvas canvas) {
         if(firstTime)
         {
             canvasWidth = canvas.getWidth();
             canvasHeight = canvas.getHeight();
             x = canvasWidth/2;
             y=canvasHeight- bitmap.getHeight();
             firstTime=false;

                arrBall.add(new Ball(x, y - 50, 50, Color.RED));

         }


        canvas.drawBitmap(bitmap,x,y,null);
        canvas.drawBitmap(bitmap2,canvasWidth/2,0,null);

        for (int i=0; i<arrBall.size();i++) {
            arrBall.get(i).draw(canvas);
        }
    }
    public void setNewLocation(float x, float y) {
        this.x = x - bitmap.getWidth()/2;
        //this.y = y - bitmap.getHeight()/2;
    }


}
