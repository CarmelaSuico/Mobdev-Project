package usc.edu.midtermproject;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;

public class EpisodeAdapter extends RecyclerView.Adapter<EpisodeAdapter.EpisodeViewHolder>{
    private List<EpisodeModel> episodeList;
    public EpisodeAdapter(List<EpisodeModel> episodeList){
        this.episodeList = episodeList;
    }
    @NonNull
    @Override
    public EpisodeAdapter.EpisodeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.manga_episode_layout, parent, false);
        return new EpisodeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EpisodeAdapter.EpisodeViewHolder holder, int position) {
        EpisodeModel episode = episodeList.get(position);
        holder.episodeTitle.setText(episode.getEpisodeTitle());
        holder.episodeDate.setText(episode.getEpisodeDate());
        holder.episodeImage.setImageResource(episode.getEpisodeImage());
        holder.btnRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Handle button click event
                Intent episodeIntent = new Intent(view.getContext(), ReadEpisode.class);

                ArrayList<Integer> panels = new ArrayList<>();
                panels.add(R.drawable.panel1);
                panels.add(R.drawable.panel2);
                panels.add(R.drawable.panel3);
                panels.add(R.drawable.panel4);
                panels.add(R.drawable.panel5);

                episodeIntent.putExtra("episodeTitle", episode.getEpisodeTitle());
                episodeIntent.putIntegerArrayListExtra("panels", panels);
                view.getContext().startActivity(episodeIntent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return episodeList.size();
    }

    static class EpisodeViewHolder extends RecyclerView.ViewHolder {
        ImageView episodeImage;
        TextView episodeTitle, episodeDate;
        Button btnRead;

        public EpisodeViewHolder(@NonNull View itemView) {
            super(itemView);
            episodeImage = itemView.findViewById(R.id.episodeimg);
            episodeTitle = itemView.findViewById(R.id.episodetitle);
            episodeDate = itemView.findViewById(R.id.episodedate);
            btnRead = itemView.findViewById(R.id.btnread);
        }
    }
}
