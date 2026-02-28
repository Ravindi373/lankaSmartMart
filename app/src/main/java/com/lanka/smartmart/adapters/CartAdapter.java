package com.lanka.smartmart.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.lanka.smartmart.R;
import com.lanka.smartmart.database.DatabaseHelper;
import com.lanka.smartmart.models.CartItem;
import com.lanka.smartmart.utils.SessionManager;
import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private Context context;
    private List<CartItem> cartItemList;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private OnCartUpdateListener listener;

    // Interface for cart updates
    public interface OnCartUpdateListener {
        void onCartUpdated();
    }

    public CartAdapter(Context context, List<CartItem> cartItemList, OnCartUpdateListener listener) {
        this.context = context;
        this.cartItemList = cartItemList;
        this.listener = listener;
        this.databaseHelper = new DatabaseHelper(context);
        this.sessionManager = new SessionManager(context);
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem item = cartItemList.get(position);

        // Set product details
        holder.tvProductName.setText(item.getProductName());
        holder.tvProductPrice.setText("Rs. " + String.format("%.2f", item.getPrice()));
        holder.tvQuantity.setText(String.valueOf(item.getQuantity()));

        // Calculate and display item total
        double itemTotal = item.getPrice() * item.getQuantity();
        holder.tvItemTotal.setText("Rs. " + String.format("%.2f", itemTotal));

        // Quantity controls
        holder.btnMinus.setOnClickListener(v -> {
            int currentQty = item.getQuantity();
            if (currentQty > 1) {
                int newQty = currentQty - 1;
                updateQuantity(item, newQty, holder);
            }
        });

        holder.btnPlus.setOnClickListener(v -> {
            int currentQty = item.getQuantity();
            if (currentQty < 99) {
                int newQty = currentQty + 1;
                updateQuantity(item, newQty, holder);
            }
        });

        // Delete button
        holder.btnDelete.setOnClickListener(v -> {
            String userEmail = sessionManager.getUserEmail();
            boolean deleted = databaseHelper.removeFromCart(userEmail, item.getProductId());

            if (deleted) {
                cartItemList.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, cartItemList.size());
                Toast.makeText(context, "Item removed from cart", Toast.LENGTH_SHORT).show();

                if (listener != null) {
                    listener.onCartUpdated();
                }
            }
        });
    }

    private void updateQuantity(CartItem item, int newQuantity, CartViewHolder holder) {
        String userEmail = sessionManager.getUserEmail();
        boolean updated = databaseHelper.updateCartQuantity(userEmail, item.getProductId(), newQuantity);

        if (updated) {
            item.setQuantity(newQuantity);
            holder.tvQuantity.setText(String.valueOf(newQuantity));

            // Update item total
            double itemTotal = item.getPrice() * newQuantity;
            holder.tvItemTotal.setText("Rs. " + String.format("%.2f", itemTotal));

            if (listener != null) {
                listener.onCartUpdated();
            }
        }
    }

    @Override
    public int getItemCount() {
        return cartItemList.size();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView ivProductImage;
        TextView tvProductName, tvProductPrice, tvQuantity, tvItemTotal;
        Button btnMinus, btnPlus, btnDelete;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);

            ivProductImage = itemView.findViewById(R.id.ivProductImage);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            tvItemTotal = itemView.findViewById(R.id.tvItemTotal);
            btnMinus = itemView.findViewById(R.id.btnMinus);
            btnPlus = itemView.findViewById(R.id.btnPlus);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}