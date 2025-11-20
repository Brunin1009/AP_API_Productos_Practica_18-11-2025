package com.example.ap_api;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class ProductoAdapter extends ArrayAdapter<Producto> {

    public ProductoAdapter(Context context, List<Producto> productos) {
        super(context, 0, productos);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_producto, parent, false);
        }

        Producto producto = getItem(position);

        TextView txtProducto = convertView.findViewById(R.id.tvNombreProductoItem);
        TextView txtCategoria = convertView.findViewById(R.id.tvCategoriaItem);
        TextView txtPrecio = convertView.findViewById(R.id.tvPrecioItem);

        txtProducto.setText(producto.getProducto1());
        txtCategoria.setText(producto.getCategoria());
        txtPrecio.setText("Precio:" + producto.getPrecio() + " Bs");
        return convertView;
    }
}