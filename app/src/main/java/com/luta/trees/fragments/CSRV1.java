package com.luta.trees.fragments;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.trees.R;
import com.luta.trees.adapters.CSRAdapter;
import com.luta.trees.models.CSRModel;

import java.util.ArrayList;


public class CSRV1 extends Fragment {

    public ArrayList<CSRModel> csrModelList = new ArrayList<>();
    private View view;
    private CSRAdapter csrAdapter;
    private TextView noDataTxt;
    private RecyclerView csrRecycler;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_csr_v1, container, false);

        setids();
        return view;
    }

    private void setids() {
        csrRecycler = view.findViewById(R.id.csrRecycler);
        noDataTxt = view.findViewById(R.id.noDataFound);
        csrAdapter = new CSRAdapter(requireActivity(), csrModelList);
        csrRecycler.setLayoutManager(new GridLayoutManager(requireActivity(), 2)); // 2 columns
        csrRecycler.setAdapter(csrAdapter);
    }

    public void setCSRAdapter(ArrayList<CSRModel> csrModelList) {
        this.csrModelList.addAll(csrModelList);
        csrAdapter.notifyDataSetChanged();
        if (csrModelList.size() != 0) {
            noDataTxt.setVisibility(GONE);
            csrRecycler.setVisibility(VISIBLE);
        } else {
            csrRecycler.setVisibility(GONE);
            noDataTxt.setVisibility(VISIBLE);
        }
    }
}
