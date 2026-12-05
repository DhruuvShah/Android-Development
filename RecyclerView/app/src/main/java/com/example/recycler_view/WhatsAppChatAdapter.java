package com.example.recycler_view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

/**
 * WhatsAppChatAdapter: Binds ChatItemData dataset to individual item views (raw_whatsapp_chat_cell_design.xml).
 * Adapter Key Components:
 *   - onCreateViewHolder: Inflates XML layout for item row and returns ViewHolder.
 *   - onBindViewHolder: Binds data item fields (Name, Time, Msg, Image) to corresponding ViewHolder UI elements.
 *   - getItemCount: Returns total item count in dataset.
 */
public class WhatsAppChatAdapter extends RecyclerView.Adapter<WhatsAppChatAdapter.ChatViewHolder> {

    private final ArrayList<ChatItemData> chatData;

    public WhatsAppChatAdapter(ArrayList<ChatItemData> data) {
        this.chatData = data;
    }

    // 1. Inflates the item layout XML and creates the ViewHolder
    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.raw_whatsapp_chat_cell_design, parent, false);
        return new ChatViewHolder(view);
    }

    // 2. Binds data from chatData list to the UI widgets inside ViewHolder based on list position
    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
        ChatItemData data = chatData.get(position);

        holder.txtUsername.setText(data.getName());
        holder.txtTime.setText(data.getTime());
        holder.txtMsg.setText(data.getMsg());
        holder.imgProfile.setImageResource(data.getImg());

        // Set status icon based on message status value
        if (data.getStatus() == 2) {
            holder.imgStatus.setImageResource(R.drawable.double_tick);
        } else {
            holder.imgStatus.setImageResource(R.drawable.tick);
        }
    }

    // 3. Returns dataset size
    @Override
    public int getItemCount() {
        return chatData != null ? chatData.size() : 0;
    }

    // 4. ViewHolder class holds references to UI elements inside item layout XML
    public static class ChatViewHolder extends RecyclerView.ViewHolder {
        final TextView txtUsername;
        final TextView txtMsg;
        final TextView txtTime;
        final ImageView imgProfile;
        final ImageView imgStatus;

        public ChatViewHolder(@NonNull View itemView) {
            super(itemView);
            txtUsername = itemView.findViewById(R.id.txtUsername);
            txtTime = itemView.findViewById(R.id.txtTime);
            txtMsg = itemView.findViewById(R.id.txtMsg);
            imgProfile = itemView.findViewById(R.id.imgProfile);
            imgStatus = itemView.findViewById(R.id.imgStatus);
        }
    }
}
