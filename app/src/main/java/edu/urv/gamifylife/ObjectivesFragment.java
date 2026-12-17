package edu.urv.gamifylife;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import edu.urv.gamifylife.model.DataSource;

public class ObjectivesFragment extends Fragment {

    private static final String ARG_COLUMN_COUNT = "column-count";
    private int mColumnCount = 1;

    public ObjectivesFragment() {
    }

    public static ObjectivesFragment newInstance(int columnCount) {

        ObjectivesFragment fragment = new ObjectivesFragment();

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
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.objectives_item_list, container, false);

        if (view instanceof RecyclerView) {

            RecyclerView recyclerView = (RecyclerView) view;

            if (mColumnCount <= 1) {

                recyclerView.setLayoutManager(
                        new LinearLayoutManager(view.getContext()));

            } else {

                recyclerView.setLayoutManager(
                        new GridLayoutManager(
                                view.getContext(), mColumnCount));
            }

            ObjectivesActivity act =
                    (ObjectivesActivity) getActivity();

            recyclerView.setAdapter(
                    new MyObjectivesRecyclerViewAdapter(
                            DataSource.getInstance()
                                    .getObjectives(act.section_id),
                            act));
        }

        return view;
    }
}