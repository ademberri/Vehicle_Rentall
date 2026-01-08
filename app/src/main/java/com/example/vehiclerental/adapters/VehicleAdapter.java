package com.example.vehiclerental.adapters;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vehiclerental.R;
import com.example.vehiclerental.models.Vehicle;
import java.util.ArrayList;

public class VehicleAdapter extends RecyclerView.Adapter<VehicleAdapter.VehicleViewHolder> {

    private Context context;
    private ArrayList<Vehicle> vehicleList;
    private OnVehicleClickListener listener;

    public interface OnVehicleClickListener {
        void onVehicleClick(Vehicle vehicle);
    }

    // Constructor
    public VehicleAdapter(Context context, ArrayList<Vehicle> vehicleList, OnVehicleClickListener listener) {
        this.context = context;
        this.vehicleList = vehicleList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VehicleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_vehicle, parent, false);
        return new VehicleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VehicleViewHolder holder, int position) {
        Vehicle vehicle = vehicleList.get(position);
        holder.bind(vehicle, listener);
    }

    @Override
    public int getItemCount() {
        return vehicleList.size();
    }

    // ViewHolder Class
    public static class VehicleViewHolder extends RecyclerView.ViewHolder {

        TextView tvName, tvPrice;
        ImageView ivImage;

        public VehicleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvVehicleName);
            tvPrice = itemView.findViewById(R.id.tvVehiclePrice);
            ivImage = itemView.findViewById(R.id.ivRowImage);
        }

        // The bind method definition
        public void bind(final Vehicle vehicle, final OnVehicleClickListener listener) {
            tvName.setText(vehicle.getName());
            tvPrice.setText("$" + vehicle.getPrice() + "/day");

            // Load Image
            if (vehicle.getImagePath() != null && !vehicle.getImagePath().equals("no_image")) {
                try {
                    ivImage.setImageURI(Uri.parse(vehicle.getImagePath()));
                } catch (Exception e) {
                    ivImage.setImageResource(android.R.drawable.ic_menu_camera);
                }
            } else {
                ivImage.setImageResource(android.R.drawable.ic_menu_camera);
            }

            // Click Listener
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onVehicleClick(vehicle);
                }
            });
        }
    }
}