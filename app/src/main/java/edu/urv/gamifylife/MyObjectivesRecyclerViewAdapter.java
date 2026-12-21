package edu.urv.gamifylife;

import android.app.Activity;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import edu.urv.gamifylife.databinding.ObjectiveItemBinding;
import edu.urv.gamifylife.model.ModObjective;

import java.util.List;

public class MyObjectivesRecyclerViewAdapter
        extends RecyclerView.Adapter<MyObjectivesRecyclerViewAdapter.ViewHolder> {

    private final List<ModObjective> mValues;
    private final ObjectivesActivity activity;

    public MyObjectivesRecyclerViewAdapter(
            List<ModObjective> items, Activity activity) {

        mValues = items;
        this.activity = (ObjectivesActivity) activity;
    }

    @Override
    public ViewHolder onCreateViewHolder(
            ViewGroup parent, int viewType) {

        return new ViewHolder(
                ObjectiveItemBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent, false));
    }

    @Override
    public void onBindViewHolder(
            final ViewHolder holder, int position) {

        // Remove previous listeners
        if (holder.textWatcher != null) {
            holder.mText.removeTextChangedListener(
                    holder.textWatcher);
        }

        holder.mCheck.setOnCheckedChangeListener(null);

        // Get the objective
        holder.mItem = mValues.get(position);

        holder.mContentView.setText(holder.mItem.content);

        // Display the correct input type
        if (holder.mItem.type == ModObjective.ObjType.NUMBER) {

            holder.mText.setVisibility(View.VISIBLE);
            holder.mCheck.setVisibility(View.INVISIBLE);

            holder.mText.setText(
                    String.valueOf(holder.mItem.act_value));

        } else {

            holder.mText.setVisibility(View.INVISIBLE);
            holder.mCheck.setVisibility(View.VISIBLE);

            holder.mCheck.setChecked(holder.mItem.b_value);
        }

        // Update numeric objectives
        holder.textWatcher = new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start,
                    int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start,
                    int before, int count) {

                String value = s.toString();

                if (value.trim().isEmpty()) {

                    holder.mItem.act_value = 0;
                    holder.mText.setError(null);

                } else {

                    try {
                        holder.mItem.act_value =
                                Integer.parseInt(value);
                        holder.mText.setError(null);
                    } catch (NumberFormatException e) {
                        holder.mText.setError(
                                activity.getString(
                                        R.string.objective_value_invalid));
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        holder.mText.addTextChangedListener(
                holder.textWatcher);

        // Update checkbox objectives
        holder.checkWatcher =
                new CompoundButton.OnCheckedChangeListener() {

                    @Override
                    public void onCheckedChanged(
                            CompoundButton buttonView,
                            boolean isChecked) {

                        holder.mItem.b_value = isChecked;
                    }
                };

        holder.mCheck.setOnCheckedChangeListener(
                holder.checkWatcher);
    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        public final TextView mContentView;
        public final EditText mText;
        public final CheckBox mCheck;

        public TextWatcher textWatcher = null;

        public CompoundButton.OnCheckedChangeListener
                checkWatcher = null;

        public ModObjective mItem;

        public ViewHolder(ObjectiveItemBinding binding) {

            super(binding.getRoot());

            mContentView = binding.content;
            mText = binding.txtObjective;
            mCheck = binding.checkboxObjective;
        }

        @Override
        public String toString() {

            return super.toString() + " '" +
                    mContentView.getText() + "'";
        }
    }
}