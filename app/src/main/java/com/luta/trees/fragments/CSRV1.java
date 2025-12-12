package com.luta.trees.fragments;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static com.luta.trees.utils.Commons.isLutaDemoEnable;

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
import com.luta.trees.utils.Commons;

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

    @Override
    public void onResume() {
        super.onResume();

        if (Commons.isLikeUpdated || Commons.isCommentUpdated) {
            if (Commons.isRogersEnable() || isLutaDemoEnable()) {
                if (csrAdapter != null && csrModelList != null) {
                    for (int i = 0; i < csrModelList.size(); i++) {
                        if (csrModelList.get(i).id == Commons.postId) {
                            if (Commons.isLikeUpdated) {
                                csrModelList.get(i).likeCount = Commons.likeCount;
                                csrModelList.get(i).isLikeByYou = Commons.isLiked;
                                csrAdapter.notifyItemChanged(i);
                            }
                            break;

                        }
                    }

                    Commons.likeCount = 0;
                    Commons.commentCount = 0;
                    Commons.postId = 0;
                    Commons.isLikeUpdated = false;
                    Commons.isCommentUpdated = false;
                    Commons.isLiked = 0;
                }
            }
        }
    }

}
