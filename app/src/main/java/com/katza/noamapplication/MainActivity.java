package com.katza.noamapplication;

import static android.view.View.INVISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {


    //Switch swButton;
    TextView tvUserName;

    Button btnFollow;
    Button btnSendMessage;

    private EditText etMinRange;
    private EditText etMaxRange;
    private EditText etGuessInput;
    private Button btnCheckGuess;
    private Button btnNewGame;
    private TextView tvRangeLabel;
    private TextView tvAttempts;
    private TextView tvFeedback;
    private TextView tvHistory;

    private int minRange = 1;
    private int maxRange = 100;
    private int secretNumber;
    private int attemptsCount;
    private boolean isGameOver;
    private StringBuilder guessHistory;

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
        int num = (int) (Math.random() * 100);
        tvUserName = findViewById(R.id.tvUserName);
        tvUserName.setOnClickListener(this);

        btnFollow = findViewById(R.id.btnFollow);
        btnFollow.setOnClickListener(this);

        btnSendMessage = findViewById(R.id.btnSendMessage);
        btnSendMessage.setOnClickListener(this);

        //swButton = findViewById(R.id.swButton);
        //swButton.setOnCheckedChangeListener(this);

        etMinRange = findViewById(R.id.etMinRange);
        etMaxRange = findViewById(R.id.etMaxRange);
        etGuessInput = findViewById(R.id.etGuessInput);
        btnCheckGuess = findViewById(R.id.btnCheckGuess);
        btnNewGame = findViewById(R.id.btnNewGame);
        tvRangeLabel = findViewById(R.id.tvRangeLabel);
        tvAttempts = findViewById(R.id.tvAttempts);
        tvFeedback = findViewById(R.id.tvFeedback);
        tvHistory = findViewById(R.id.tvHistory);

        btnCheckGuess.setOnClickListener(this);
        btnNewGame.setOnClickListener(this);

        startNewGame();
    }

    private void updateRangeFromInputs() {
        int newMin = 1;
        int newMax = 100;

        String minText = etMinRange.getText().toString().trim();
        String maxText = etMaxRange.getText().toString().trim();

        if (!minText.isEmpty()) {
            newMin = Integer.parseInt(minText);
        }
        if (!maxText.isEmpty()) {
            newMax = Integer.parseInt(maxText);
        }

        if (newMin >= newMax) {
            Toast.makeText(this, "המינימום חייב להיות קטן מהמקסימום. חוזר ל-1 עד 100", Toast.LENGTH_SHORT).show();
            minRange = 1;
            maxRange = 100;
        } else {
            minRange = newMin;
            maxRange = newMax;
        }
    }

    private void startNewGame() {
        updateRangeFromInputs();

        secretNumber = (int) (Math.random() * (maxRange - minRange + 1)) + minRange;
        attemptsCount = 0;
        isGameOver = false;
        guessHistory = new StringBuilder();

        etGuessInput.setText("");
        etGuessInput.setEnabled(true);
        btnCheckGuess.setEnabled(true);

        tvRangeLabel.setText("טווח נוכחי: " + minRange + " עד " + maxRange);
        etGuessInput.setHint("הכנס מספר בין " + minRange + " ל-" + maxRange);
        tvAttempts.setText("ניסיונות: 0");
        tvFeedback.setText("");
        tvHistory.setText("ניחושים קודמים: -");
    }

    private void checkGuess() {
        if (isGameOver) {
            return;
        }

        String guessText = etGuessInput.getText().toString().trim();
        if (guessText.isEmpty()) {
            tvFeedback.setText("נא להזין מספר קודם.");
            return;
        }

        int guess = Integer.parseInt(guessText);

        if (guess < minRange || guess > maxRange) {
            tvFeedback.setText("המספר חייב להיות בין " + minRange + " ל-" + maxRange + ".");
            return;
        }

        attemptsCount++;
        tvAttempts.setText("ניסיונות: " + attemptsCount);

        if (guessHistory.length() > 0) {
            guessHistory.append(", ");
        }
        guessHistory.append(guess);
        tvHistory.setText("ניחושים קודמים: " + guessHistory.toString());

        if (guess > secretNumber) {
            tvFeedback.setText("המספר גדול מדי, נסה מספר קטן יותר ⬇️");
        } else if (guess < secretNumber) {
            tvFeedback.setText("המספר קטן מדי, נסה מספר גדול יותר ⬆️");
        } else {
            tvFeedback.setText("כל הכבוד! גילית את המספר הנכון ב-" + attemptsCount + " ניסיונות!");
            isGameOver = true;
            btnCheckGuess.setEnabled(false);
            etGuessInput.setEnabled(false);
        }

        etGuessInput.setText("");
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
        } else if (viewId == R.id.btnCheckGuess) {
            checkGuess();
        } else if (viewId == R.id.btnNewGame) {
            startNewGame();
        }
        /*else if (swButton == viewId) {
            btnAnthem.setVisibility(INVISIBLE);
            Toast.makeText(this, "true", Toast.LENGTH_SHORT).show();
            btnHistory.setVisibility(INVISIBLE);
            Toast.makeText(this, "true", Toast.LENGTH_SHORT).show();
        }*/
    }
}