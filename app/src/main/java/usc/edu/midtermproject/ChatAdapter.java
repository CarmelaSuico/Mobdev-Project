package usc.edu.midtermproject;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatViewHolder> {
    private List<ChatModel> chatModelList;

    public ChatAdapter(List<ChatModel> chatModelList) {
        this.chatModelList = chatModelList;
    }

    // Method to update the list during search
    public void filterList(List<ChatModel> filteredList) {
        this.chatModelList = filteredList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Ensure this matches your XML filename exactly
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.chat_messenger, parent, false);
        return new ChatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
        ChatModel chatModel = chatModelList.get(position);

        // Setting the data to the UI
        holder.txtUsername.setText(chatModel.getUsername());
        holder.txtMessage.setText(chatModel.getMessage());
        holder.profileImg.setImageResource(chatModel.getProfileImg());
        holder.btnRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent chatIntent = new Intent(view.getContext(), ChattingBox.class);
                chatIntent.putExtra("username", chatModel.getUsername());
                view.getContext().startActivity(chatIntent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return chatModelList.size();
    }

    public static class ChatViewHolder extends RecyclerView.ViewHolder {
        Button btnRead;
        TextView txtUsername, txtMessage;
        ImageView profileImg;

        public ChatViewHolder(@NonNull View itemView) {
            super(itemView);
            txtUsername = itemView.findViewById(R.id.txtusername);
            txtMessage = itemView.findViewById(R.id.txtmessage);
            profileImg = itemView.findViewById(R.id.profileimg);
            btnRead = itemView.findViewById(R.id.btnread);
        }
    }
}

class ChatModel{
    private String username;
    private String message;
    private int profileImg;

    public ChatModel(String username, String message, int profileImg){
        this.username = username;
        this.message = message;
        this.profileImg = profileImg;
    }

    public String getUsername(){
        return username;
    }

    public String getMessage(){
        return message;
    }

    public int getProfileImg(){
        return profileImg;
    }

}