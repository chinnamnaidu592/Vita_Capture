package com.example.vitacapture.Adapters;

import static androidx.core.content.ContextCompat.createAttributionContext;
import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vitacapture.DisplayItemActivity;
import com.example.vitacapture.R;
import com.example.vitacapture.models.Item;

import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_ITEM = 0;
    private static final int TYPE_BUTTON = 1;

    private Context context;
    private List<Item> items;
    private OnViewAllClickListener onViewAllClickListener;

    public ItemAdapter(Context context, List<Item> items) {
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_ITEM) {
            View view = LayoutInflater.from(context).inflate(R.layout.item_card, parent, false);
            return new ItemViewHolder(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.item_view_all_button, parent, false);
            return new ButtonViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ItemViewHolder) {
            Item item = items.get(position);
            ((ItemViewHolder) holder).imageView.setImageResource(item.getImageResId());
            ((ItemViewHolder) holder).textView.setText(item.getName());
        } else if (holder instanceof ButtonViewHolder) {
            ((ButtonViewHolder) holder).viewAllButton.setOnClickListener(v -> {
                if (onViewAllClickListener != null) {
                    onViewAllClickListener.onViewAllClick();
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return items.size() > 3 ? 4 : items.size(); // Showing "View All" button as the 4th item if more than 3 items
    }

    @Override
    public int getItemViewType(int position) {
        if (items.size() > 3 && position == 3) {
            return TYPE_BUTTON;
        } else {
            return TYPE_ITEM;
        }
    }

    public void setItems(List<Item> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    public void setOnViewAllClickListener(OnViewAllClickListener listener) {
        this.onViewAllClickListener = listener;
    }

    public interface OnViewAllClickListener {
        void onViewAllClick();
    }

    public static class ItemViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageView imageView;
        TextView textView;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.itemImage);
            textView = itemView.findViewById(R.id.itemName);
            imageView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            Intent intentDisplay = new Intent(itemView.getContext(), DisplayItemActivity.class);
            //Item item = items.get(position);
            intentDisplay.putExtra("name", textView.getText());
            intentDisplay.putExtra("id", imageView.getId());
        }
    }

    public static class ButtonViewHolder extends RecyclerView.ViewHolder {
        Button viewAllButton;

        public ButtonViewHolder(@NonNull View itemView) {
            super(itemView);
            viewAllButton = itemView.findViewById(R.id.view_all_button);
        }
    }
}
