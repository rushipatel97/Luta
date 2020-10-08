package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.luta.R;
import com.luta.utils.Commons;

public class UpdateProfile extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_profile);
        setIds();
    }

    private void setIds(){
        ImageView backIcon = findViewById(R.id.backIcon);
        EditText userNameEditText = findViewById(R.id.userNameEditText);
        EditText postalCodeEditText = findViewById(R.id.postalCodeEditText);
        TextView updateButton = findViewById(R.id.updateButton);

        updateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String userNameString = userNameEditText.getText().toString().trim();
                String postalCodeString = postalCodeEditText.getText().toString().trim();

                if (userNameString.equalsIgnoreCase("")){
                    Commons.showSnackbar(UpdateProfile.this,"Please Enter User Name",false);
                    return;
                }
                if (postalCodeString.equalsIgnoreCase("")){
                    Commons.showSnackbar(UpdateProfile.this,"Please Enter Postal Code",false);
                    return;
                }
                finish();
            }
        });

        backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}