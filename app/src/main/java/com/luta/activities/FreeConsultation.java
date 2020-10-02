package com.luta.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;

public class FreeConsultation extends AppCompatActivity {

    private ImageView phoneButton, emailButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_free_home_consultation);

        setIds();
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        phoneButton = findViewById(R.id.phoneButton);
        emailButton = findViewById(R.id.emailButton);

        backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        phoneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtonClick(0);
            }
        });

        emailButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtonClick(1);
            }
        });
    }

    private void setRadioButtonClick(int i) {

        phoneButton.setImageResource(R.drawable.unselected_radio_button);
        emailButton.setImageResource(R.drawable.unselected_radio_button);

        if (i == 0) {
            phoneButton.setImageResource(R.drawable.selected_radio_button);
        } else {
            emailButton.setImageResource(R.drawable.selected_radio_button);
        }
    }
}
