package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.InputFilter;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.AddressComponent;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.widget.Autocomplete;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.InHomeConsultationModel;
import com.luta.trees.utils.Commons;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static com.luta.trees.utils.Commons.inhomeConsultation;

public class BookFreeHomeConsultation extends BaseActivity implements ResponseInterface {

    private ImageView morningButton, afternoonButton, eveningButton, anytimeButton, phoneButton, emailButton;
    private int bestTime = 0;
    private int contactMethod = 0;
    public static final InputFilter filters = (source, start, end, dest, dstart, dend) -> source;
    private int AUTOCOMPLETE_REQUEST_CODE = 1;
    private EditText addressLineOneEditText;
    private EditText cityEditText;
    private EditText provinceEditText;
    private EditText postalCodeEditText;
    private RelativeLayout topOptions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_free_home_consultation);

        Places.initialize(getApplicationContext(), getResources().getString(R.string.google_maps_key));
        Places.createClient(this);

        setIds();
    }

    private void setIds() {
        morningButton = findViewById(R.id.morningButton);
        afternoonButton = findViewById(R.id.afternoonButton);
        eveningButton = findViewById(R.id.eveningButton);
        anytimeButton = findViewById(R.id.anytimeButton);
        phoneButton = findViewById(R.id.phoneButton);
        emailButton = findViewById(R.id.emailButton);
        topOptions = findViewById(R.id.topOptions);
        TextView submitButton = findViewById(R.id.submitButton);
        TextView addressLineOneText = findViewById(R.id.addressLineOneText);
        TextView addressLineTwoText = findViewById(R.id.addressLineTwoText);
        TextView messageText = findViewById(R.id.messageText);
        EditText nameEdtText = findViewById(R.id.nameEdtText);
        addressLineOneEditText = findViewById(R.id.addressLineOneEditText);
        EditText addressLineTwoEditText = findViewById(R.id.addressLineTwoEditText);
        cityEditText = findViewById(R.id.cityEditText);
        provinceEditText = findViewById(R.id.provinceEditText);
        postalCodeEditText = findViewById(R.id.postalCodeEditText);
        EditText phoneNumEditText = findViewById(R.id.phoneNumEditText);
        EditText emailEditText = findViewById(R.id.emailEditText);
        EditText messageEditText = findViewById(R.id.messageEditText);
        ImageView backIcon = findViewById(R.id.backIcon);

        addressLineOneEditText.setOnClickListener(view -> {
            List<Place.Field> fields = Arrays.asList(Place.Field.ID, Place.Field.NAME, Place.Field.ADDRESS,
                    Place.Field.LAT_LNG, Place.Field.ADDRESS_COMPONENTS);
            Intent intent = new Autocomplete.IntentBuilder(AutocompleteActivityMode.FULLSCREEN, fields)
                    .setCountries(Collections.singletonList("CA"))
                    .build(BookFreeHomeConsultation.this);
            startActivityForResult(intent, AUTOCOMPLETE_REQUEST_CODE);
        });

        if (Commons.isEcoShiftEnable()) {
            topOptions.setVisibility(View.GONE);
            addressLineTwoText.setVisibility(View.GONE);
            addressLineOneText.setVisibility(View.GONE);
            addressLineOneEditText.setVisibility(View.GONE);
            addressLineTwoEditText.setVisibility(View.GONE);
            messageText.setVisibility(View.VISIBLE);
            messageEditText.setVisibility(View.VISIBLE);
        }

        phoneNumEditText.addTextChangedListener(new PhoneNumberFormattingTextWatcher("CA"));
        phoneNumEditText.setFilters(new InputFilter[]{filters, new InputFilter.LengthFilter(14)});

        backIcon.setOnClickListener(view -> finish());

        /*nameEdtText.setText(LutaPreferences.getInstance().getPref().getString(Commons.fullName, ""));
        postalCodeEditText.setText(LutaPreferences.getInstance().getPref().getString(Commons.postalCode, ""));
        emailEditText.setText(LutaPreferences.getInstance().getPref().getString(Commons.email, ""));*/

        submitButton.setOnClickListener(view -> {
            if (Commons.isEcoShiftEnable()) {
                return;
            }

            String nameString = nameEdtText.getText().toString().trim();
            String addressLineOneString = addressLineOneEditText.getText().toString().trim();
            String addressLineTwoString = addressLineTwoEditText.getText().toString().trim();
            String cityString = cityEditText.getText().toString().trim();
            String provinceString = provinceEditText.getText().toString().trim();
            String postalCodeString = postalCodeEditText.getText().toString().trim();
            String phoneNumString = phoneNumEditText.getText().toString().trim();
            String emailString = emailEditText.getText().toString().trim();

            if (nameString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.enter_name_string), false);
                return;
            }
            if (addressLineOneString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.enter_add_text), false);
                return;
            }
            if (cityString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.enter_city_text), false);
                return;
            }
            if (provinceString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.enter_province_text), false);
                return;
            }
            if (postalCodeString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.enter_code_text), false);
                return;
            }
            if (phoneNumString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.enter_ph_num), false);
                return;
            }
            if (emailString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.enter_email), false);
                return;
            }

            InHomeConsultationModel inHomeConsultationModel = new InHomeConsultationModel();
            inHomeConsultationModel.best_time_to_contact = String.valueOf(bestTime);
            inHomeConsultationModel.like_to_be_contacted = String.valueOf(contactMethod);
            inHomeConsultationModel.city = cityString;
            inHomeConsultationModel.name = nameString;
            inHomeConsultationModel.email = emailString;
            inHomeConsultationModel.address_line_1 = addressLineOneString;
            inHomeConsultationModel.address_line_2 = addressLineTwoString;
            inHomeConsultationModel.province = provinceString;
            inHomeConsultationModel.postal_code = postalCodeString;
            inHomeConsultationModel.phone_number = phoneNumString;

            addInHomeConsultation(this, inHomeConsultationModel, inhomeConsultation);
        });

        morningButton.setOnClickListener(view -> setRadioButtons(0));

        afternoonButton.setOnClickListener(view -> setRadioButtons(1));

        eveningButton.setOnClickListener(view -> setRadioButtons(2));

        anytimeButton.setOnClickListener(view -> setRadioButtons(3));

        phoneButton.setOnClickListener(view -> setPhoneEmailButton(0));

        emailButton.setOnClickListener(view -> setPhoneEmailButton(1));
    }

    private void setRadioButtons(int i) {
        bestTime = i;
        morningButton.setImageResource(R.drawable.unselected_radio_button);
        afternoonButton.setImageResource(R.drawable.unselected_radio_button);
        eveningButton.setImageResource(R.drawable.unselected_radio_button);
        anytimeButton.setImageResource(R.drawable.unselected_radio_button);

        if (i == 0) {
            morningButton.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 1) {
            afternoonButton.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 2) {
            eveningButton.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 3) {
            anytimeButton.setImageResource(R.drawable.selected_radio_button);
        }

    }

    private void setPhoneEmailButton(int j) {

        contactMethod = j;
        phoneButton.setImageResource(R.drawable.unselected_radio_button);
        emailButton.setImageResource(R.drawable.unselected_radio_button);

        if (j == 0) {
            phoneButton.setImageResource(R.drawable.selected_radio_button);
        } else if (j == 1) {
            emailButton.setImageResource(R.drawable.selected_radio_button);
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(inhomeConsultation)) {
            Intent intent = new Intent(BookFreeHomeConsultation.this, ThankYouScreen.class);
            intent.putExtra("isFromBooking", true);
            startActivity(intent);
            finish();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == AUTOCOMPLETE_REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                Place place = Autocomplete.getPlaceFromIntent(data);
                LatLng latLng = place.getLatLng();
                if (place.getAddressComponents() != null) {
                    List<AddressComponent> addressComponents = place.getAddressComponents().asList();
                    for (int i = 0; i < addressComponents.size(); i++) {
                        if (addressComponents.get(i).getTypes().get(0).equalsIgnoreCase("postal_code")) {
                            postalCodeEditText.setText(addressComponents.get(i).getName());
                        } else if (addressComponents.get(i).getTypes().get(0).equalsIgnoreCase("locality")) {
                            cityEditText.setText(addressComponents.get(i).getName());
                        } else if (addressComponents.get(i).getTypes().get(0).equalsIgnoreCase("administrative_area_level_1")) {
                            provinceEditText.setText(addressComponents.get(i).getName());
                        }
                    }

                    /*String add = place.getAddress();
                    String[] adds = new String[0];
                    if (add != null) {
                        adds = add.split(",");
                        addressLineOneEditText.setText(adds[0]);
                    }*/

                    addressLineOneEditText.setText(place.getName());
                }
            }
        }
    }
}