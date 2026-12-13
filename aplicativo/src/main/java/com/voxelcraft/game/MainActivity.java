package com.voxelcraft.game;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Color;
import android.view.View;
import android.view.MotionEvent;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );

        setContentView(new GameView());
    }

    class GameView extends View {
        Paint p = new Paint(3);
        boolean started = false;

        GameView() {
            super(MainActivity.this);
        }

        void rect(Canvas c, int color, float x, float y,
                  float w, float h) {
            p.setColor(color);
            c.drawRect(x, y, x+w, y+h, p);
        }

        void text(Canvas c, String s, int size,
                  int color, float x, float y) {
            p.setColor(color);
            p.setTextSize(size);
            p.setFakeBoldText(true);
            c.drawText(s, x, y, p);
        }

        @Override
        protected void onDraw(Canvas c) {
            super.onDraw(c);

            float w = getWidth();
            float h = getHeight();

            rect(c, Color.rgb(100,180,235), 0,0,w,h);

            if (!started) {
                text(c,"VOXEL CRAFT",55,Color.WHITE,w/2-190,h/3);
                rect(c,Color.rgb(65,145,65),w/2-110,h/2,220,65);
                text(c,"JOGAR",30,Color.WHITE,w/2-52,h/2+43);
                text(c,"MUNDO DE BLOCOS",18,Color.WHITE,w/2-105,h/2+110);
                return;
            }

            rect(c,Color.rgb(75,155,65),0,h*0.62f,w,h);

            for(int i=0;i<14;i++) {
                float x=i*90-w*0.1f;
                rect(c,Color.rgb(110,75,45),x,h*0.62f,90,90);
                rect(c,Color.rgb(75,155,65),x,h*0.62f,90,16);
            }

            // Árvore
            rect(c,Color.rgb(110,70,35),w*0.72f,h*0.35f,35,115);
            rect(c,Color.rgb(35,125,45),w*0.66f,h*0.25f,110,90);

            // Mira
            p.setColor(Color.WHITE);
            p.setStrokeWidth(3);
            c.drawLine(w/2-12,h/2,w/2+12,h/2,p);
            c.drawLine(w/2,h/2-12,w/2,h/2+12,p);

            // Barra de itens
            for(int i=0;i<9;i++) {
                rect(c,Color.rgb(45,45,45),w/2-225+i*50,h-65,46,46);
                rect(c,Color.rgb(120,120,120),w/2-222+i*50,h-62,40,40);
            }

            text(c,"VOXEL CRAFT",18,Color.WHITE,20,30);
            text(c,"MINERAR",18,Color.WHITE,w-130,h-95);
        }

        @Override
        public boolean onTouchEvent(MotionEvent e) {
            if(e.getAction()==MotionEvent.ACTION_DOWN) {
                if(!started) {
                    started=true;
                }
                invalidate();
                return true;
            }
            return true;
        }
    }
}
