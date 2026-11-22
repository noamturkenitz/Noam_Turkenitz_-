package com.katza.noamapplication;

import static android.view.View.INVISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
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
int num= (int) (Math.random()*100);
        tvUserName = findViewById(R.id.tvUserName);
        tvUserName.setOnClickListener(this);

        btnFollow = findViewById(R.id.btnFollow);
        btnFollow.setOnClickListener(this);

        btnSendMessage = findViewById(R.id.btnSendMessage);
        btnSendMessage.setOnClickListener(this);

        //swButton = findViewById(R.id.swButton);
         //swButton.setOnCheckedChangeListener(this);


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

        } /*else if (swButton == viewId) {
            btnAnthem.setVisibility(INVISIBLE);
            Toast.makeText(this, "true", Toast.LENGTH_SHORT).show();
            btnHistory.setVisibility(INVISIBLE);
            Toast.makeText(this, "true", Toast.LENGTH_SHORT).show();
            */
        }
    }
//}

