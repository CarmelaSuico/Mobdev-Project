package usc.edu.midtermproject;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PanelAdapter extends RecyclerView.Adapter<PanelAdapter.PanelViewHolder>{
    private List<PanelEpModel> panelList;
    public PanelAdapter(List<PanelEpModel> panelList) {
        this.panelList = panelList;
    }
    @NonNull
    @Override
    public PanelAdapter.PanelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.panels_episode, parent, false);
        return new PanelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PanelAdapter.PanelViewHolder holder, int position) {
        PanelEpModel panel = panelList.get(position);
        holder.panelImage.setImageResource(panel.getPanelImage());
    }

    @Override
    public int getItemCount() {
        return panelList.size();
    }

    static class PanelViewHolder extends RecyclerView.ViewHolder{
        ImageView panelImage;
        public PanelViewHolder(@NonNull View itemView) {
            super(itemView);
            panelImage = itemView.findViewById(R.id.panel1);
        }
    }

}

class PanelEpModel{
    private int panelImage;

    public PanelEpModel(int panelImage){
        this.panelImage = panelImage;
    }

    public int getPanelImage() {
        return panelImage;
    }

    public void setPanelImage(int panelImage) {
        this.panelImage = panelImage;
    }
}

