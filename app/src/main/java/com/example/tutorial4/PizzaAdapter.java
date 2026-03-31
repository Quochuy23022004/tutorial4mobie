package com.example.tutorial4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class PizzaAdapter extends RecyclerView.Adapter<PizzaAdapter.ViewHolder> {

    String[] pizzas;
    boolean[] special;

    public PizzaAdapter(String[] pizzas, boolean[] special) {
        this.pizzas = pizzas;
        this.special = special;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvPizzaName;
        ImageView imgStar;

        public ViewHolder(View itemView) {
            super(itemView);

            tvPizzaName = itemView.findViewById(R.id.tvPizzaName);
            imgStar = itemView.findViewById(R.id.imgStar);

            itemView.setOnClickListener(v -> {

                int position = getAdapterPosition();

                Toast.makeText(v.getContext(),
                        "You selected " + pizzas[position],
                        Toast.LENGTH_SHORT).show();
            });
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.pizza_product, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        holder.tvPizzaName.setText(pizzas[position]);

        if(special[position])
            holder.imgStar.setVisibility(View.VISIBLE);
        else
            holder.imgStar.setVisibility(View.INVISIBLE);
    }

    @Override
    public int getItemCount() {
        return pizzas.length;
    }
}