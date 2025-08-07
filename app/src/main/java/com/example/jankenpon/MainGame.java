package com.example.jankenpon;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainGame extends AppCompatActivity
{
    private Button guButton, chokiButton, paButton, restartButton;
    private ImageView myImageView;
    private TextView winView, loseView, drawView;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle saveInstanceState)
    {
        super.onCreate(saveInstanceState);
        setContentView(R.layout.main_view);

        guButton = findViewById(R.id.mainViewGuButton);
        chokiButton = findViewById(R.id.mainViewChokiButton);
        paButton = findViewById(R.id.mainViewPaButton);
        restartButton = findViewById(R.id.restartButton);

        myImageView = findViewById(R.id.image1);
        winView = findViewById(R.id.winView);
        loseView = findViewById(R.id.loseView);
        drawView = findViewById(R.id.drawView);

        //音源再生
        mediaPlayer = MediaPlayer.create(MainGame.this,R.raw.janken);
        mediaPlayer.start();

        dafj();
        StartThread();
        guButton.setOnClickListener(view ->{
            StopThread();
            //他のボタンを非表示
            chokiButton.setVisibility(Button.INVISIBLE);
            paButton.setVisibility(Button.INVISIBLE);
            //ジャッジ処理
            selectButton = 0;
            Judge();
        });

        chokiButton.setOnClickListener(view ->{
            StopThread();
            //他のボタン非表示
            guButton.setVisibility(Button.INVISIBLE);
            paButton.setVisibility(Button.INVISIBLE);
            //ジャッジ処理
            selectButton = 1;
            Judge();
        });

        paButton.setOnClickListener(view ->{
            StopThread();
            //他のボタン非表示
            guButton.setVisibility(Button.INVISIBLE);
            chokiButton.setVisibility(Button.INVISIBLE);
            //ジャッジ処理
            selectButton = 2;
            Judge();
        });

        restartButton.setOnClickListener(view ->{
            //音源再生
            mediaPlayer = MediaPlayer.create(MainGame.this,R.raw.bye);
            mediaPlayer.start();
            //ゲームスタート画面に遷移
            delayTransition(2000);
        });
    }
    //じゃんけん処理
    int[] imageIds = {R.drawable.gu, R.drawable.choki, R.drawable.pa};
    int currentIndex = 0;
    int selectButton;
    boolean isRunning = true;

    public void dafj(){
        myImageView.setImageResource(imageIds[currentIndex]);
        myImageView.setVisibility(ImageView.VISIBLE);
        currentIndex = (currentIndex + 1) % imageIds.length;
    }

    public void StartThread(){
        new Thread(()-> {
            while (isRunning){
                try {
                    Thread.sleep(50);
                }
                catch (InterruptedException e){

                }
                myImageView.post(()->{
                    dafj();
                });

            }}).start();
    }

    public void StopThread(){
        isRunning = false;
    }

    public void Judge(){
        //音源再生
        mediaPlayer = MediaPlayer.create(MainGame.this,R.raw.pon);
        mediaPlayer.start();

        if (selectButton + 1 == currentIndex || (selectButton == 2 && currentIndex == 0) ){
            String DAFJ = "勝ち!";
            winView.setText(DAFJ);
        } else if (selectButton - 1 == currentIndex || (selectButton == 0 && currentIndex == 2) ) {
            String DAFJ = "負け～";
            loseView.setText(DAFJ);
        } else {
            String DAFJ = "あいこ!";
            drawView.setText(DAFJ);
        }
    };
    private void delayTransition(int milliseconds) {
        new Handler().postDelayed(() -> {
            startActivity(new Intent(MainGame.this, MainActivity.class));
            finish();
        }, milliseconds);
    }
}
