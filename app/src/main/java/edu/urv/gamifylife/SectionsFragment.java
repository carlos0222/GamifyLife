package edu.urv.gamifylife;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import edu.urv.gamifylife.model.DataSource;
import edu.urv.gamifylife.model.DataSourceFactory;

public class SectionsFragment extends Fragment {

    private static final String ARG_COLUMN_COUNT = "column-count";

    private int mColumnCount = 1;

    private DataSource dataSource;

    public SectionsFragment() {
    }

    @SuppressWarnings("unused")
    public static SectionsFragment newInstance(int columnCount) {
        SectionsFragment fragment = new SectionsFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_COLUMN_COUNT, columnCount);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {
            mColumnCount = getArguments().getInt(ARG_COLUMN_COUNT);
        }

        // Obtain the data source using the Factory
        dataSource = DataSourceFactory.getDataSource(
                DataSource.DataSourceType.HARDCODED);

        // Load the model
        dataSource.loadModel();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.sections_item_list, container, false);

        if (view instanceof RecyclerView) {

            Context context = view.getContext();
            RecyclerView recyclerView = (RecyclerView) view;

            if (mColumnCount <= 1) {
                recyclerView.setLayoutManager(
                        new LinearLayoutManager(context));
            } else {
                recyclerView.setLayoutManager(
                        new GridLayoutManager(context, mColumnCount));
            }

            // Display the sections from the model
            recyclerView.setAdapter(
                    new MySectionsRecyclerViewAdapter(
                            dataSource.getSections()));
        }

        return view;
    }
}
