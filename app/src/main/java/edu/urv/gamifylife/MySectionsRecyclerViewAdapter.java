package edu.urv.gamifylife;

import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import edu.urv.gamifylife.databinding.SectionItemBinding;
import edu.urv.gamifylife.model.ModSection;

import java.util.List;

public class MySectionsRecyclerViewAdapter
        extends RecyclerView.Adapter<MySectionsRecyclerViewAdapter.ViewHolder> {

    private final List<ModSection> mValues;

    public MySectionsRecyclerViewAdapter(List<ModSection> items) {
        mValues = items;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        return new ViewHolder(
                SectionItemBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent, false));
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {

        holder.mItem = mValues.get(position);

        holder.mContentView.setText(holder.mItem.content);

        switch (holder.mItem.id) {

            case "1":
                holder.mIconSection.setImageResource(
                        R.drawable.sections_1);
                break;

            case "2":
                holder.mIconSection.setImageResource(
                        R.drawable.sections_2);
                break;

            case "3":
                holder.mIconSection.setImageResource(
                        R.drawable.sections_3);
                break;
        }

        if (holder.mItem.level == 100.0) {

            holder.mIconLevel.setImageResource(
                    R.drawable.happy_face);

        } else {

            holder.mIconLevel.setImageResource(
                    R.drawable.sad_face);
        }

        // Exercise 8.6 - Open ObjectivesActivity
        holder.itemView.setOnClickListener(v -> {

            SectionsActivity activity =
                    (SectionsActivity) v.getContext();

            activity.OpenObjectives(holder.mItem.id);
        });
    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        public final TextView mContentView;
        public final ImageView mIconSection;
        public final ImageView mIconLevel;

        public ModSection mItem;

        public ViewHolder(SectionItemBinding binding) {
            super(binding.getRoot());

            mContentView = binding.content;
            mIconSection = binding.iconSection;
            mIconLevel = binding.iconLevel;
        }

        @Override
        public String toString() {
            return super.toString() + " '" +
                    mContentView.getText() + "'";
        }
    }
}