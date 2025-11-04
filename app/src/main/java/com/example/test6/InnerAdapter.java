package com.example.test6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class InnerAdapter extends RecyclerView.Adapter<InnerAdapter.InnerViewHolder> {

    private List<user> users;
    private OnUserClickListenerr listener;
    private int groupPosition;

    public InnerAdapter(List<user> users, OnUserClickListenerr listener, int groupPosition) {
        this.users = users;
        this.listener = listener;
        this.groupPosition = groupPosition;
    }

    @NonNull
    @Override
    public InnerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_inner, parent, false);
        return new InnerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InnerViewHolder holder, int position) {
        user user = users.get(position);
        holder.tvUserName.setText(user.getName());
        holder.tvUserAge.setText("سن: " + user.getAge());

        // کلیک روی کاربر
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onUserClick(groupPosition, holder.getAdapterPosition(), user);
            }
        });
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    static class InnerViewHolder extends RecyclerView.ViewHolder {
        TextView tvUserName;
        TextView tvUserAge;

        InnerViewHolder(View itemView) {
            super(itemView);
            tvUserName = itemView.findViewById(R.id.tv_user_name);
            tvUserAge = itemView.findViewById(R.id.tv_user_age);
        }
    }
}