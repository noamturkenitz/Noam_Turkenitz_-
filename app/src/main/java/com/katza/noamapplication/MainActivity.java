package com.katza.noamapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private static final String TAG = "NoamGuessGame";
    private static final int MAX_ATTEMPTS = 10;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;


    TextView tvUserName;
    Button btnFollow;
    Button btnSendMessage;

    private Button btnPlus;
    private Button btnMinus;
    private Button btnPlus10;
    private Button btnMinus10;
    private Button btnCheck;
    private Button btnNewGame;
    private TextView tvNumber;
    private TextView tvCounter;
    private TextView tvMessage;
    private ImageView ivTrophy;

    private int counter;
    private int randomNumber;
    private int defaultMessageColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvUserName = findViewById(R.id.tvUserName);
        tvUserName.setOnClickListener(this);

        btnFollow = findViewById(R.id.btnFollow);
        btnFollow.setOnClickListener(this);

        btnSendMessage = findViewById(R.id.btnSendMessage);
        btnSendMessage.setOnClickListener(this);

        initGameViews();
        initGameListeners();
        newGame();
    }

    private void initGameViews() {
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnPlus10 = findViewById(R.id.btnPlus10);
        btnMinus10 = findViewById(R.id.btnMinus10);
        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);

        tvNumber = findViewById(R.id.tvNumber);
        tvCounter = findViewById(R.id.tvCounter);
        tvMessage = findViewById(R.id.tvMessage);
        ivTrophy = findViewById(R.id.ivTrophy);

        defaultMessageColor = tvMessage.getCurrentTextColor();
    }

    private void initGameListeners() {
        btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                changeSelectedNumber(1);
            }
        });
        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                changeSelectedNumber(-1);

            }
        });
        btnPlus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                changeSelectedNumber(10);
            }
        });
        btnMinus10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                changeSelectedNumber(-10);
            }
        });
        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkGuess();
            }
        });
        btnNewGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                newGame();
            }
        });
    }

    private void newGame() {
        counter = 0;
        randomNumber = (int) (Math.random() * 100) + 1; // 1 עד 100
        Log.d(TAG, "Secret number: " + randomNumber);

       /**/ tvNumber.setText(String.format("%d", 50));
        tvCounter.setText("מספר ניסיונות: " + counter + " / " + MAX_ATTEMPTS);
        tvMessage.setText("האם תצליח לנחש?");
        tvMessage.setTextColor(defaultMessageColor);

        ivTrophy.setVisibility(View.GONE);
        setGameControlsEnabled(true);
    }

    private void setGameControlsEnabled(boolean enabled) {
        btnPlus.setEnabled(enabled);
        btnMinus.setEnabled(enabled);
        btnPlus10.setEnabled(enabled);
        btnMinus10.setEnabled(enabled);
        btnCheck.setEnabled(enabled);
    }

    private void changeSelectedNumber(int delta) {
        int currentNumber = Integer.parseInt(tvNumber.getText().toString());
        int updatedNumber = currentNumber + delta;

        if (updatedNumber > MAX_NUMBER) {
            updatedNumber = MAX_NUMBER;
        } else if (updatedNumber < MIN_NUMBER) {
            updatedNumber = MIN_NUMBER;
        }

        tvNumber.setText(String.format("%d", updatedNumber));
    }

    private String getProximityFeedback(int distance) {
        if (distance <= 5) {
            return "🔥 רותח";
        } else if (distance <= 10) {
            return "☀️ חם";
        } else if (distance <= 20) {
            return "💧 קר";
        } else {
            return "❄️ קפוא";
        }
    }

    private void checkGuess() {
        int currentGuess = Integer.parseInt(tvNumber.getText().toString());
        counter++;
        tvCounter.setText("מספר ניסיונות: " + counter + " / " + MAX_ATTEMPTS);

        if (currentGuess == randomNumber) {
            tvMessage.setText("🏆 כל הכבוד! הצלחת!");
            tvMessage.setTextColor(Color.parseColor("#16A34A"));
            ivTrophy.setVisibility(View.VISIBLE);
            setGameControlsEnabled(false);
            return;
        }

        String directionText = currentGuess < randomNumber ? "המספר קטן מדי!" : "המספר גדול מדי!";
        int distance = Math.abs(randomNumber - currentGuess);
        String proximityText = getProximityFeedback(distance);

        if (counter >= MAX_ATTEMPTS) {
            tvMessage.setText("נגמרו הניסיונות! המספר שהוגרל היה " + randomNumber + " (" + proximityText + ")");
            tvMessage.setTextColor(Color.parseColor("#DC2626"));
            ivTrophy.setVisibility(View.GONE);
            setGameControlsEnabled(false);
        } else {
            tvMessage.setText(directionText + " " + proximityText);
            tvMessage.setTextColor(Color.parseColor("#DC2626"));
        }
    }

    @Override
    public void onClick(View view) {
        int viewId = view.getId();

        if (viewId == R.id.btnSendMessage) {
            btnSendMessage.setText(R.string.sentMessage);
            Toast.makeText(this, R.string.opening_chat, Toast.LENGTH_SHORT).show();
        } else if (viewId == R.id.btnFollow) {
            Toast.makeText(this, R.string.started_following, Toast.LENGTH_SHORT).show();
            btnFollow.setText(R.string.following);
        }

    }
}