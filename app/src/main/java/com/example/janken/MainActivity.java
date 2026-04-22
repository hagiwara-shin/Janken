package com.example.janken;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    TextView tvTitle;
    TextView tvResult;
    ImageView imageView;
    Button btGuu, btChoki, btPaa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvTitle   = findViewById(R.id.textView);
        tvResult  = findViewById(R.id.tvResult);
        imageView = findViewById(R.id.imageView);

        btGuu = findViewById(R.id.btGuu);
        btChoki = findViewById(R.id.btChoki);
        btPaa = findViewById(R.id.btPaa);

        MainListener listener = new MainListener();

        btGuu.setOnClickListener(listener);
        btChoki.setOnClickListener(listener);
        btPaa.setOnClickListener(listener);
        resetGame();
    }

    private void resetGame() {
        tvTitle.setText("最初はグー！");
        tvResult.setText("");
        imageView.setImageResource(R.drawable.guu); // グーに戻す
        btGuu.setEnabled(true);   // ✅ ボタンを再び有効化
        btChoki.setEnabled(true);
        btPaa.setEnabled(true);
    }


    private class MainListener implements View.OnClickListener {
        Random rand = new Random();
        TextView tvResult = findViewById(R.id.tvResult);


        @Override
        public void onClick(View v) {

            int randNum = rand.nextInt(3);
            tvTitle = findViewById(R.id.textView);
            // ① まず「ジャン！」
            tvTitle.setText("ジャン！");
            btGuu.setEnabled(false);
            btChoki.setEnabled(false);
            btPaa.setEnabled(false);

            // ② 0.7秒後に「ジャン！ケン！」
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                tvTitle.setText("ジャン！ケン！");
            }, 700);

            // ③ 1.4秒後に「ジャン！ケン！ポン！」＋画像と結果を表示
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                tvTitle.setText("ジャン！ケン！ポン！");
                ImageView imageView = findViewById(R.id.imageView);
                switch (randNum) {
                    case 0:
                        imageView.setImageResource(R.drawable.guu);
                        break;
                    case 1:
                        imageView.setImageResource(R.drawable.tyoki);
                        break;
                    default:
                        imageView.setImageResource(R.drawable.paa);
                        break;
                }

                int id = v.getId();
                if (id == R.id.btGuu) {
                    switch (randNum) {
                        case 0:
                            tvResult.setText("あいこ");
                            break;
                        case 1:
                            tvResult.setText("あなたの勝ちです");
                            break;
                        default:
                            tvResult.setText("あなたの負けです");
                            break;
                    }

                } else if (id == R.id.btChoki) {
                    switch (randNum) {
                        case 0:
                            tvResult.setText("あなたの負けです");
                            break;
                        case 1:
                            tvResult.setText("あいこ");
                            break;
                        default:
                            tvResult.setText("あなたの勝ちです");
                            break;
                    }
                } else {
                    switch (randNum) {
                        case 0:
                            tvResult.setText("あなたの勝ちです");
                            break;
                        case 1:
                            tvResult.setText("あなたの負けです");
                            break;
                        default:
                            tvResult.setText("あいこ");
                            break;
                    }
                }
            },1400);
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                resetGame();
            }, 3400);
        }

    }
}