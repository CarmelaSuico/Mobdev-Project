package usc.edu.midtermproject;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MangaAdapter extends RecyclerView.Adapter<MangaAdapter.MangaViewHolder>{

    private List<mangaModel> mangaList;

    public MangaAdapter(List<mangaModel> mangaList){
        this.mangaList = mangaList;
    }

    @NonNull
    @Override
    public MangaAdapter.MangaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_manga_vertical, parent, false);
        return new MangaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MangaAdapter.MangaViewHolder holder, int position) {
        mangaModel manga = mangaList.get(position);
        holder.mangaName.setText(manga.getMangaName());
        holder.mangaDescription.setText(manga.getMangaDescription());
        holder.mangaAuthor.setText(manga.getMangaAuthor());
        holder.mangaGenre.setText(manga.getMangaGenre());
        holder.mangaImage.setImageResource(manga.getMangaImage());
        holder.Manga.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent mangaIntent = new Intent(view.getContext(), MangaDetails.class);
                mangaIntent.putExtra("mangaName", manga.getMangaName());
                mangaIntent.putExtra("mangaDescription", manga.getMangaDescription());
                mangaIntent.putExtra("mangaAuthor", manga.getMangaAuthor());
                mangaIntent.putExtra("mangaGenre", manga.getMangaGenre());
                mangaIntent.putExtra("mangaImage", manga.getMangaImage());
                view.getContext().startActivity(mangaIntent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mangaList.size();
    }

    static class MangaViewHolder extends RecyclerView.ViewHolder{
        ImageView mangaImage;
        TextView mangaName, mangaDescription, mangaAuthor, mangaGenre;
        LinearLayout Manga;

        public MangaViewHolder(@NonNull View itemView) {
            super(itemView);
            mangaImage = itemView.findViewById(R.id.mangaimg);
            mangaName = itemView.findViewById(R.id.mangatxt);
            mangaDescription = itemView.findViewById(R.id.mangades);
            mangaAuthor = itemView.findViewById(R.id.mangaauthor);
            mangaGenre = itemView.findViewById(R.id.mangagenre);
            Manga = itemView.findViewById(R.id.mangas);
        }
    }
}
