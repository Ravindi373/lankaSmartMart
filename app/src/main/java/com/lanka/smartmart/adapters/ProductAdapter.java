package com.lanka.smartmart.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.lanka.smartmart.R;
import com.lanka.smartmart.database.DatabaseHelper;
import com.lanka.smartmart.models.Product;
import com.lanka.smartmart.utils.SessionManager;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private Context context;
    private List<Product> productList;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    public ProductAdapter(Context context, List<Product> productList) {
        this.context = context;
        this.productList = productList;
        this.databaseHelper = new DatabaseHelper(context);
        this.sessionManager = new SessionManager(context);
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);

        holder.tvProductName.setText(product.getName());
        holder.tvProductPrice.setText("Rs. " + String.format("%.2f", product.getPrice()));
        holder.tvProductRating.setText("⭐ " + product.getRating());

        // Quantity controls
        holder.btnMinus.setOnClickListener(v -> {
            int qty = Integer.parseInt(holder.tvQuantity.getText().toString());
            if (qty > 1) {
                holder.tvQuantity.setText(String.valueOf(qty - 1));
            }
        });

        holder.btnPlus.setOnClickListener(v -> {
            int qty = Integer.parseInt(holder.tvQuantity.getText().toString());
            if (qty < 99) {
                holder.tvQuantity.setText(String.valueOf(qty + 1));
            }
        });

        // Add to cart
        holder.btnAddToCart.setOnClickListener(v -> {
            int quantity = Integer.parseInt(holder.tvQuantity.getText().toString());
            String userEmail = sessionManager.getUserEmail();

            if (userEmail != null && !userEmail.isEmpty()) {
                boolean success = databaseHelper.addToCart(userEmail, product.getId(), quantity);

                if (success) {
                    Toast.makeText(context, product.getName() + " added to cart",
                            Toast.LENGTH_SHORT).show();
                    // Reset quantity to 1
                    holder.tvQuantity.setText("1");
                } else {
                    Toast.makeText(context, "Failed to add to cart",
                            Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(context, "Please login first", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName, tvProductPrice, tvProductRating, tvQuantity;
        Button btnMinus, btnPlus, btnAddToCart;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);

            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
            tvProductRating = itemView.findViewById(R.id.tvProductRating);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            btnMinus = itemView.findViewById(R.id.btnMinus);
            btnPlus = itemView.findViewById(R.id.btnPlus);
            btnAddToCart = itemView.findViewById(R.id.btnAddToCart);
        }
    }
}
