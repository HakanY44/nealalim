package com.hakany44.nealalim;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ShoppingListAdapter extends RecyclerView.Adapter<ShoppingListAdapter.ViewHolder> {

    private List<ShoppingItem> itemList;
    private DatabaseHelper dbHelper;
    private OnItemActionListener actionListener;

    public ShoppingListAdapter(List<ShoppingItem> itemList, DatabaseHelper dbHelper, OnItemActionListener actionListener) {
        this.itemList = itemList;
        this.dbHelper = dbHelper;
        this.actionListener = actionListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_shopping, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ShoppingItem item = itemList.get(position);
        holder.tvItemName.setText(item.getName());
        
        holder.cbItem.setOnCheckedChangeListener(null);
        holder.cbItem.setChecked(item.isChecked());
        
        applyStrikethrough(holder.tvItemName, item.isChecked());

        holder.cbItem.setOnCheckedChangeListener((buttonView, isChecked) -> {
            item.setChecked(isChecked);
            dbHelper.updateItemStatus(item.getId(), isChecked);
            applyStrikethrough(holder.tvItemName, isChecked);
            if (actionListener != null) {
                actionListener.onItemChanged();
            }
        });

        holder.btnDeleteItem.setOnClickListener(v -> {
            if (actionListener != null) {
                actionListener.onDeleteItem(item);
            }
        });
    }

    private void applyStrikethrough(TextView textView, boolean isChecked) {
        if (isChecked) {
            textView.setPaintFlags(textView.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            textView.setAlpha(0.5f);
        } else {
            textView.setPaintFlags(textView.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            textView.setAlpha(1.0f);
        }
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }
    
    public void updateList(List<ShoppingItem> newList) {
        this.itemList = newList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CheckBox cbItem;
        TextView tvItemName;
        ImageButton btnDeleteItem;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            cbItem = itemView.findViewById(R.id.cbItem);
            tvItemName = itemView.findViewById(R.id.tvItemName);
            btnDeleteItem = itemView.findViewById(R.id.btnDeleteItem);
        }
    }

    public interface OnItemActionListener {
        void onDeleteItem(ShoppingItem item);
        void onItemChanged();
    }
}
