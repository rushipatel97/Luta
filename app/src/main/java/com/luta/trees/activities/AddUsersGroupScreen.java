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

import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterGroups;
import com.luta.trees.adapters.AddUsersListAdapter;
import com.luta.trees.adapters.UsersListAdapter;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.GroupModel;
import com.luta.trees.models.UserModel;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class AddUsersGroupScreen extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;
    public ArrayList<Integer> userids = new ArrayList<>();
    private boolean isEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_groups_list);

        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView addImageView = findViewById(R.id.addImageView);
        TextView textView = findViewById(R.id.textView);
        recyclerView = findViewById(R.id.recyclerView);
        EditText searchEditText = findViewById(R.id.searchEditText);
        AppCompatButton createGroupButton = findViewById(R.id.createGroupButton);

        textView.setText(getString(R.string.str_add_members2));
        backIcon.setOnClickListener(v -> finish());
        addImageView.setVisibility(View.GONE);

        isEdit = getIntent().getBooleanExtra("isEdit", false);
        String groupName = getIntent().getStringExtra("groupName");

        if (isEdit) {
            createGroupButton.setText(R.string.str_update_group);
        }

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                if (s.length() > 2) {
                    searchuserfollow(AddUsersGroupScreen.this, s.toString().trim(), "2", "getFollowingSearch");
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        createGroupButton.setOnClickListener(v -> {
            if (userids.size() == 0) {
                showMessage(getString(R.string.str_please_add_at_least_one_member_to_group));
                return;
            }

            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < userids.size(); i++) {
                if ((i + 1) == userids.size()) {
                    stringBuilder.append(userids.get(i));
                } else {
                    stringBuilder.append(userids.get(i)).append(",");
                }
            }

            if (isEdit) {
                GroupModel intentGroupModel = getIntent().getParcelableExtra("groupModel");

                GroupModel groupModel = new GroupModel(groupName, stringBuilder.toString());
                groupModel.id = intentGroupModel.id;
                updategroup(this, groupModel, "createGroup");
            } else {
                GroupModel groupModel = new GroupModel(groupName, stringBuilder.toString());
                creategroup(this, groupModel, "createGroup");
            }
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getFollowingSearch")) {
            ArrayList<UserModel> usersListModels = UserModel.getUserModelList(jsonElement);

            if (isEdit) {
                GroupModel groupModel = getIntent().getParcelableExtra("groupModel");
                userids = new ArrayList<>();

                String[] numbers = groupModel.fkUsersIds.toString().split(",");//if spaces are uneven, use \\s+ instead of " "
                for (String number : numbers) {
                    if (!userids.contains(Integer.valueOf(number))) {
                        userids.add(Integer.valueOf(number));
                    }
                }
            }

            AddUsersListAdapter usersListAdapter = new AddUsersListAdapter(usersListModels, this);
            usersListAdapter.userids = userids;
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(usersListAdapter);
        } else if (apiTag.equalsIgnoreCase("createGroup")) {
            setResult(RESULT_OK);
            finish();
        }
    }

    public void addUserIds(int userid) {
        userids.add(userid);
    }
}