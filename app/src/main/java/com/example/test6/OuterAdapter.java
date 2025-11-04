package com.example.test6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OuterAdapter extends RecyclerView.Adapter<OuterAdapter.OuterViewHolder> {

    private List<group> groups;
    private OnUserClickListenerr listener;

    public OuterAdapter(List<group> groups, OnUserClickListenerr listener) {
        this.groups = groups;
        this.listener = listener;
    }

    @NonNull
    @Override
    public OuterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_other, parent, false);
        return new OuterViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OuterViewHolder holder, int position) {
        group group = groups.get(position);
        holder.tvGroupName.setText(group.getGroupName());

        // تنظیم RecyclerView افقی
        LinearLayoutManager layoutManager = new LinearLayoutManager(
                holder.rvInner.getContext(),
                LinearLayoutManager.HORIZONTAL,
                false
        );
        holder.rvInner.setLayoutManager(layoutManager);

        InnerAdapter innerAdapter = new InnerAdapter(group.getUsers(), listener, position);
        holder.rvInner.setAdapter(innerAdapter);

        // نکته: اینجا کلیک روی گروه نداریم، فقط روی کاربران.
    }

    @Override
    public int getItemCount() {
        return groups.size();
    }

    static class OuterViewHolder extends RecyclerView.ViewHolder {
        TextView tvGroupName;
        RecyclerView rvInner;

        OuterViewHolder(View itemView) {
            super(itemView);
            tvGroupName = itemView.findViewById(R.id.tv_group_name);
            rvInner = itemView.findViewById(R.id.rv_inner);
        }
    }
}