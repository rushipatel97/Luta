package com.luta.trees.activities;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterFeedQAndA;
import com.luta.trees.adapters.AdapterGroups;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.GroupModel;
import com.luta.trees.models.QuestionModel;
import com.luta.trees.models.UserModel;

import java.util.ArrayList;

public class GroupsListingScreen extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;
    private boolean isCommunity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_groups_list);

        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView addInfo = findViewById(R.id.addImageView);
        recyclerView = findViewById(R.id.recyclerView);
        AppCompatButton createGroupButton = findViewById(R.id.createGroupButton);
        EditText searchEditText = findViewById(R.id.searchEditText);
        ImageView searchIcon = findViewById(R.id.searchIcon);

        searchEditText.setVisibility(View.GONE);
        searchIcon.setVisibility(View.GONE);
        createGroupButton.setText(getResources().getString(R.string.str_create_group));

        backIcon.setOnClickListener(v -> finish());

        addInfo.setOnClickListener(v -> showFlightDialogForGroup());

        createGroupButton.setOnClickListener(v -> {
            final Dialog dialog = new Dialog(this);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.popup_group_name);

            EditText groupNameEditText = dialog.findViewById(R.id.groupNameEditText);
            TextView cancelTextView = dialog.findViewById(R.id.cancelTextView);
            TextView changeTextView = dialog.findViewById(R.id.changeTextView);

            cancelTextView.setOnClickListener(v1 -> {
                dialog.dismiss();
            });

            changeTextView.setOnClickListener(v1 -> {
                String groupName = groupNameEditText.getText().toString().trim();

                if (groupName.equalsIgnoreCase("")) {
                    showMessage(getString(R.string.str_please_enter_group_name));
                    return;
                }

                dialog.dismiss();

                Intent intent = new Intent(this, AddUsersGroupScreen.class);
                intent.putExtra("groupName", groupName);
                startActivityForResult(intent, 121);

            });

            dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
            dialog.show();
        });

        isCommunity = getIntent().getBooleanExtra("isCommunity", false);

        listgroup(this, "groups");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase("groups")) {
            ArrayList<GroupModel> groupModels = GroupModel.getGroupList(jsonElement);
            UserModel userModel = getIntent().getParcelableExtra("userModel");
            AdapterGroups adapterGroups = new AdapterGroups(this, groupModels, userModel, isCommunity);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterGroups);
        } else if (apiTag.equalsIgnoreCase("deleteGroup")) {
            showMessage(getString(R.string.str_group_deleted));
            listgroup(this, "groups");
        } else if (apiTag.equalsIgnoreCase("groupExited")) {
            showMessage(getString(R.string.str_group_deleted));
            listgroup(this, "groups");
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 121 && resultCode == RESULT_OK) {
            listgroup(this, "groups");
        }
    }

    public void showFlightDialogForGroup() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_groups, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> changePwBottomSheet.dismiss());

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void showDeleteGroup(int groupId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(R.string.str_are_you_sure_you_want_to_delete_this_group))
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();

                    deleteGroup(this, groupId, "deleteGroup");
                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> {
                    dialog.dismiss();
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    public void exitGroup(int groupId) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(R.string.str_are_you_sure_you_want_to_exit_from_this_group))
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();

                    exitGroup(this, groupId, "groupExited");
                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> {
                    dialog.dismiss();
                });
        AlertDialog alert = builder.create();
        alert.show();
    }
}