package com.luta.trees.activities;

import static android.view.View.GONE;
import static com.luta.trees.utils.Commons.getCustomers;
import static com.luta.trees.utils.Commons.loginOTP;
import static com.luta.trees.utils.Commons.showSnackbar;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.luta.trees.R;
import com.luta.trees.adapters.SlidingImage_Adapter;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.CustomerModel;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import pl.pzienowicz.autoscrollviewpager.AutoScrollViewPager;

public class LutaDemoLoginActivity extends BaseActivity implements ResponseInterface {
    Spinner spinnerUserType1;
    EditText emailEditText1;
    TextView btnSendOtp,hintText;
    private List<CustomerModel> customerList;
    private CustomerModel selectedCustomer;
    private final ArrayList<Integer> ImagesArray = new ArrayList<>();
    private final Integer[] IMAGES = {R.drawable.icon_one, R.drawable.icon_two};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_luta_demo_login);

        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);

        intiUI();

    }
    private void intiUI(){
        spinnerUserType1 = findViewById(R.id.spinnerUserType1);
        emailEditText1 = findViewById(R.id.emailEditText1);
        btnSendOtp = findViewById(R.id.btnSendOtp);
        hintText = findViewById(R.id.hintText);
        ImageView backImageView = findViewById(R.id.backImageView1);
        AutoScrollViewPager viewPager = findViewById(R.id.topImageView1);
        DotsIndicator dotsIndicator = findViewById(R.id.dots_indicator1);
        ImagesArray.addAll(Arrays.asList(IMAGES));
        viewPager.setAdapter(new SlidingImage_Adapter(this, ImagesArray));
        dotsIndicator.setViewPager(viewPager);
        viewPager.startAutoScroll();
        viewPager.setInterval(4000);
        backImageView.setOnClickListener(view -> finish());
        btnSendOtp.setOnClickListener(v -> {
            String email = emailEditText1.getText().toString();
            Object selectedItem = spinnerUserType1.getSelectedItem();
            String companyType = selectedItem != null ? selectedItem.toString() : "";

            if (companyType.isEmpty() || companyType.equals("Select user type")) {
                showSnackbar(this,"Please select user", false);
                return;
            }
            if (email.equalsIgnoreCase("")) {
                showSnackbar(this, getString(R.string.ent_email_t), false);
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                showSnackbar(this, getString(R.string.valid_email_t), false);
                return;
            }

            lutaDemoLoginApiCall(this, email, String.valueOf(selectedCustomer.id), loginOTP);
        });
        lutaDemoCustomerApiCall(this,getCustomers);

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(getCustomers)) {
            if (jsonElement != null && jsonElement.isJsonArray()) {
                Gson gson = new Gson();
                Type listType = new TypeToken<List<CustomerModel>>() {}.getType();
                customerList = gson.fromJson(jsonElement, listType);

                CustomerModel hintItem = new CustomerModel();
                hintItem.setCustomer_name("Select user type");
                customerList.add(0, hintItem); // add it as the first item
                setSpinnerData();

            }
        }else if (apiTag.equalsIgnoreCase(loginOTP)) {
            String email = emailEditText1.getText().toString();
            Toast.makeText(this, "OTP sent to " + email, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(LutaDemoLoginActivity.this, LutaDemoLoginOtpVerificationActivity.class);
            intent.putExtra("email", email);
            intent.putExtra("selectedCustomer", selectedCustomer);
            startActivity(intent);
        }
    }
    private void setSpinnerData(){
        ArrayAdapter<CustomerModel> adapter = new ArrayAdapter<CustomerModel>(
                this,
                R.layout.item_companyname,
                customerList
        ) {
            @NonNull
            @Override
            public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                TextView view = (TextView) super.getView(position, convertView, parent);
                if (position == 0) {
                    hintText.setVisibility(GONE);
                    view.setTextColor(ContextCompat.getColor(getContext(), R.color.hint));
                } else {
                    view.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
                }
                return view;
            }

            @Override
            public View getDropDownView(int position, View convertView, @NonNull ViewGroup parent) {
                TextView view = (TextView) super.getDropDownView(position, convertView, parent);
                if (position == 0) {
                   view.setTextColor(ContextCompat.getColor(getContext(), R.color.hint));
                } else {
                    view.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
                }
                return view;
            }

            @Override
            public boolean isEnabled(int position) {
                return position != 0;
            }
        };
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerUserType1.setAdapter(adapter);

        spinnerUserType1.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position != 0) {
                    selectedCustomer = (CustomerModel) parent.getItemAtPosition(position);
                } else {
                    selectedCustomer = null;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedCustomer = null;
            }
        });
    }
}